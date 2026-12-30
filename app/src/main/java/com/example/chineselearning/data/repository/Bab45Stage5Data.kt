package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 45 - Stage 5: Terjadi, Menyadari & Khawatir
 * Kosakata: 发生 (fāshēng), 发现 (fāxiàn), 担心 (dānxīn)
 */

val bab45Stage5Part1Exercises = listOf(
    Exercise(
        id = "u45_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "刚才外面发生什么事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        dialogueSpeakerText = "别担心我已经平安到家了",
        dialogueSpeakerPinyin = "Biédānxīn wǒyǐjīng píngān dàojiā le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("发生:fāshēng", "刚才:Gāngcái", "事了:shìle", "外面:wàimiàn", "什么:shénme"),
        correctAnswer = "刚才,外面,发生,什么,事了",
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别担心我已经平安到家了",
        targetPinyin = "Biédānxīn wǒyǐjīng píngān dàojiā le",
        targetTranslation = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        dialogueSpeakerText = "刚才外面发生什么事了",
        dialogueSpeakerPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        dialogueBlankIsFirst = false,
        wordChips = listOf("到家:dàojiā", "我已经:wǒyǐjīng", "平安:píngān", "了:le", "别担心:Biédānxīn"),
        correctAnswer = "别担心,我已经,平安,到家,了",
        audioToSpeak = "别担心我已经平安到家了。"
    ),
    Exercise(
        id = "u45_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "刚才外面发生什么事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        sentenceWithBlank = "____ 外面 发生 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("刚才:Gāngcái", "事了:shìle", "发生:fāshēng", "外面:wàimiàn"),
        correctAnswer = "刚才,事了",
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别担心我已经平安到家了",
        targetPinyin = "Biédānxīn wǒyǐjīng píngān dàojiā le",
        targetTranslation = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        sentenceWithBlank = "____ 我已经 平安 到家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别担心:Biédānxīn", "了:le", "到家:dàojiā", "我已经:wǒyǐjīng"),
        correctAnswer = "别担心,了",
        audioToSpeak = "别担心我已经平安到家了。"
    ),
    Exercise(
        id = "u45_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        targetTranslation = "terjadi / berlangsung",
        correctAnswer = "terjadi / berlangsung",
        audioToSpeak = "发生",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u45_s5_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u45_s5_p1_p1_1", "terjadi / berlangsung", "", R.drawable.art_body_hair, true),
            PictureOption("u45_s5_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u45_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        targetTranslation = "menyadari / menemukan",
        correctAnswer = "menyadari / menemukan",
        audioToSpeak = "发现",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_p2_1", "menyadari / menemukan", "", R.drawable.art_action_search, true),
            PictureOption("u45_s5_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u45_s5_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u45_s5_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u45_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_q3_pc1_opt1", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s5_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u45_s5_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u45_s5_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u45_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_q3_pc2_opt3", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s5_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u45_s5_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u45_s5_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u45_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p1_q3_1", "发生", "fāshēng", "terjadi / berlangsung"),
            MatchPairItem("u45_s5_p1_q3_2", "发现", "fāxiàn", "menyadari / menemukan"),
            MatchPairItem("u45_s5_p1_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s5_p1_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terjadi / berlangsung",
        sentenceWithBlank = "发生 (________)",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        correctAnswer = "fasheng",
        keyboardKeys = listOf("f", "a", "s", "h", "e", "n", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "发生"
    ),
    Exercise(
        id = "u45_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyadari / menemukan",
        sentenceWithBlank = "发现 (________)",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        correctAnswer = "faxian",
        keyboardKeys = listOf("f", "a", "x", "i", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "发现"
    ),
    Exercise(
        id = "u45_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 外面 发生 什么 事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        options = listOf(
            "Barusan di luar terjadi hal apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barusan di luar terjadi hal apa?",
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别担心 我已经 平安 到家 了",
        targetPinyin = "Biédānxīn wǒyǐjīng píngān dàojiā le",
        targetTranslation = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        options = listOf(
            "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        audioToSpeak = "别担心我已经平安到家了。"
    ),
    Exercise(
        id = "u45_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚才 外面 发生 什么 事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        sentenceWithBlank = "Barusan di luar ________ hal apa?",
        options = listOf("pasien", "keluar RS (sembuh)", "terjadi", "rawat inap"),
        correctAnswer = "terjadi",
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barusan di luar terjadi hal apa?",
        targetHanzi = "刚才 外面 发生 什么 事了",
        targetPinyin = "Gāngcái wàimiàn fāshēng shénme shìle",
        wordChips = listOf("发生:fāshēng", "刚才:Gāngcái", "事了:shìle", "外面:wàimiàn", "什么:shénme"),
        correctAnswer = "刚才,外面,发生,什么,事了",
        illustrationRes = 0,
        audioToSpeak = "刚才外面发生什么事了。"
    ),
    Exercise(
        id = "u45_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan khawatir, saya sudah sampai rumah dengan selamat.",
        targetHanzi = "别担心 我已经 平安 到家 了",
        targetPinyin = "Biédānxīn wǒyǐjīng píngān dàojiā le",
        wordChips = listOf("到家:dàojiā", "我已经:wǒyǐjīng", "平安:píngān", "了:le", "别担心:Biédānxīn"),
        correctAnswer = "别担心,我已经,平安,到家,了",
        audioToSpeak = "别担心我已经平安到家了。"
    )
)

val bab45Stage5Part2Exercises = listOf(
    Exercise(
        id = "u45_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        targetTranslation = "menyadari / menemukan",
        correctAnswer = "menyadari / menemukan",
        audioToSpeak = "发现",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_p1_1", "menyadari / menemukan", "", R.drawable.art_action_search, true),
            PictureOption("u45_s5_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u45_s5_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u45_s5_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u45_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        targetTranslation = "khawatir / cemas",
        correctAnswer = "khawatir / cemas",
        audioToSpeak = "担心",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u45_s5_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u45_s5_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u45_s5_p2_p2_1", "khawatir / cemas", "", R.drawable.art_emotion_worry, true)
        )
    ),
    Exercise(
        id = "u45_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien / orang sakit",
        correctAnswer = "pasien / orang sakit",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u45_s5_p2_q3_pc1_opt3", "pasien / orang sakit", "", R.drawable.art_person_single, true),
            PictureOption("u45_s5_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u45_s5_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u45_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u45_s5_p2_q3_pc2_opt1", "rawat inap", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u45_s5_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u45_s5_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u45_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p2_q3_1", "发现", "fāxiàn", "menyadari / menemukan"),
            MatchPairItem("u45_s5_p2_q3_2", "担心", "dānxīn", "khawatir / cemas"),
            MatchPairItem("u45_s5_p2_q3_3", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s5_p2_q3_4", "住院", "zhùyuàn", "rawat inap")
        )
    ),
    Exercise(
        id = "u45_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyadari / menemukan",
        sentenceWithBlank = "发现 (________)",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        correctAnswer = "faxian",
        keyboardKeys = listOf("f", "a", "x", "i", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "发现"
    ),
    Exercise(
        id = "u45_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khawatir / cemas",
        sentenceWithBlank = "担心 (________)",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        correctAnswer = "danxin",
        keyboardKeys = listOf("d", "a", "n", "x", "i", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "担心"
    ),
    Exercise(
        id = "u45_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "定期体检 能帮我们 及早发现 身体潜在 的小 问题",
        targetPinyin = "Dìngqītǐjiǎn néngbāngwǒmen jízǎofāxiàn shēntǐqiánzài dexiǎo wèntí",
        targetTranslation = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        options = listOf(
            "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        audioToSpeak = "定期体检能帮我们及早发现身体潜在的小问题。"
    ),
    Exercise(
        id = "u45_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门在外 记得常给 家里 报平安 免得父母 总是担心",
        targetPinyin = "Chūménzàiwài jìdechánggěi jiālǐ bàopíngān miǎndefùmǔ zǒngshìdānxīn",
        targetTranslation = "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
        options = listOf(
            "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
        audioToSpeak = "出门在外记得常给家里报平安免得父母总是担心。"
    ),
    Exercise(
        id = "u45_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "定期体检 能帮我们 及早发现 身体潜在 的小 问题",
        targetPinyin = "Dìngqītǐjiǎn néngbāngwǒmen jízǎofāxiàn shēntǐqiánzài dexiǎo wèntí",
        targetTranslation = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        sentenceWithBlank = "Arti dari 「发现」 adalah ________.",
        options = listOf("keluar RS (sembuh)", "rawat inap", "menyadari", "pasien"),
        correctAnswer = "menyadari",
        audioToSpeak = "定期体检能帮我们及早发现身体潜在的小问题。"
    ),
    Exercise(
        id = "u45_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemeriksaan rutin membantu kita menemukan masalah kecil kesehatan sejak dini.",
        targetHanzi = "定期体检 能帮我们 及早发现 身体潜在 的小 问题",
        targetPinyin = "Dìngqītǐjiǎn néngbāngwǒmen jízǎofāxiàn shēntǐqiánzài dexiǎo wèntí",
        wordChips = listOf("的小:dexiǎo", "定期体检:Dìngqītǐjiǎn", "问题:wèntí", "及早发现:jízǎofāxiàn", "能帮我们:néngbāngwǒmen", "身体潜在:shēntǐqiánzài"),
        correctAnswer = "定期体检,能帮我们,及早发现,身体潜在,的小,问题",
        illustrationRes = 0,
        audioToSpeak = "定期体检能帮我们及早发现身体潜在的小问题。"
    ),
    Exercise(
        id = "u45_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat di perantauan ingat sering beri kabar agar orang tua tidak selalu khawatir.",
        targetHanzi = "出门在外 记得常给 家里 报平安 免得父母 总是担心",
        targetPinyin = "Chūménzàiwài jìdechánggěi jiālǐ bàopíngān miǎndefùmǔ zǒngshìdānxīn",
        wordChips = listOf("报平安:bàopíngān", "出门在外:Chūménzàiwài", "免得父母:miǎndefùmǔ", "记得常给:jìdechánggěi", "总是担心:zǒngshìdānxīn", "家里:jiālǐ"),
        correctAnswer = "出门在外,记得常给,家里,报平安,免得父母,总是担心",
        audioToSpeak = "出门在外记得常给家里报平安免得父母总是担心。"
    )
)
