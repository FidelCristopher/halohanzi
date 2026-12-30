package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 239 - Stage 4: Karena, Mudah & Mengirim Uang
 * Kosakata: 出于 (chūyú), 易于 (yìyú), 汇 (huì)
 */

val bab239Stage4Part1Exercises = listOf(
    Exercise(
        id = "u239_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出于安全考虑请大家系好安全带",
        targetPinyin = "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài",
        targetTranslation = "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.",
        dialogueSpeakerText = "这种材料轻便而且易于清洗",
        dialogueSpeakerPinyin = "Zhèzhǒng cáiliào qīngbiàn érqiě yìyú qīngxǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("系好:jìhǎo", "考虑:kǎolǜ", "安全带:ānquándài", "请:qǐng", "大家:dàjiā", "安全:ānquán", "出于:Chūyú"),
        correctAnswer = "出于,安全,考虑,请,大家,系好,安全带",
        audioToSpeak = "出于安全考虑请大家系好安全带。"
    ),
    Exercise(
        id = "u239_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种材料轻便而且易于清洗",
        targetPinyin = "Zhèzhǒng cáiliào qīngbiàn érqiě yìyú qīngxǐ",
        targetTranslation = "Bahan ini ringan dan mudah dibersihkan.",
        dialogueSpeakerText = "出于安全考虑请大家系好安全带",
        dialogueSpeakerPinyin = "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("材料:cáiliào", "而且:érqiě", "清洗:qīngxǐ", "易于:yìyú", "这种:Zhèzhǒng", "轻便:qīngbiàn"),
        correctAnswer = "这种,材料,轻便,而且,易于,清洗",
        audioToSpeak = "这种材料轻便而且易于清洗。"
    ),
    Exercise(
        id = "u239_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出于安全考虑请大家系好安全带",
        targetPinyin = "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài",
        targetTranslation = "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.",
        sentenceWithBlank = "____ 安全 考虑 请 大家 系好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出于:Chūyú", "安全带:ānquándài", "系好:jìhǎo", "考虑:kǎolǜ"),
        correctAnswer = "出于,安全带",
        audioToSpeak = "出于安全考虑请大家系好安全带。"
    ),
    Exercise(
        id = "u239_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种材料轻便而且易于清洗",
        targetPinyin = "Zhèzhǒng cáiliào qīngbiàn érqiě yìyú qīngxǐ",
        targetTranslation = "Bahan ini ringan dan mudah dibersihkan.",
        sentenceWithBlank = "____ 材料 轻便 而且 易于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这种:Zhèzhǒng", "清洗:qīngxǐ", "材料:cáiliào", "而且:érqiě"),
        correctAnswer = "这种,清洗",
        audioToSpeak = "这种材料轻便而且易于清洗。"
    ),
    Exercise(
        id = "u239_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出于",
        targetPinyin = "chūyú",
        targetTranslation = "karena / didasari oleh",
        correctAnswer = "karena / didasari oleh",
        audioToSpeak = "出于",
        pictureOptions = listOf(
            PictureOption("u239_s4_p1_p1_1", "karena / didasari oleh", "", R.drawable.art_pos_out, true),
            PictureOption("u239_s4_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u239_s4_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u239_s4_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u239_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "易于",
        targetPinyin = "yìyú",
        targetTranslation = "mudah untuk",
        correctAnswer = "mudah untuk",
        audioToSpeak = "易于",
        pictureOptions = listOf(
            PictureOption("u239_s4_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u239_s4_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u239_s4_p1_p2_1", "mudah untuk", "", R.drawable.art_work_clipboard, true),
            PictureOption("u239_s4_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u239_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s4_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u239_s4_p1_q3_pc1_opt2", "perdagangan", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s4_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u239_s4_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u239_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s4_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u239_s4_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u239_s4_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u239_s4_p1_q3_pc2_opt4", "merek dagang", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s4_p1_q3_1", "出于", "chūyú", "karena / didasari oleh"),
            MatchPairItem("u239_s4_p1_q3_2", "易于", "yìyú", "mudah untuk"),
            MatchPairItem("u239_s4_p1_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s4_p1_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karena / didasari oleh",
        sentenceWithBlank = "出于 (________)",
        targetHanzi = "出于",
        targetPinyin = "chūyú",
        correctAnswer = "chuyu",
        keyboardKeys = listOf("c", "h", "u", "y", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出于"
    ),
    Exercise(
        id = "u239_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mudah untuk",
        sentenceWithBlank = "易于 (________)",
        targetHanzi = "易于",
        targetPinyin = "yìyú",
        correctAnswer = "yiyu",
        keyboardKeys = listOf("y", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "易于"
    ),
    Exercise(
        id = "u239_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出于 安全 考虑 请 大家 系好 安全带",
        targetPinyin = "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài",
        targetTranslation = "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.",
        options = listOf(
            "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.",
        audioToSpeak = "出于安全考虑请大家系好安全带。"
    ),
    Exercise(
        id = "u239_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 材料 轻便 而且 易于 清洗",
        targetPinyin = "Zhèzhǒng cáiliào qīngbiàn érqiě yìyú qīngxǐ",
        targetTranslation = "Bahan ini ringan dan mudah dibersihkan.",
        options = listOf(
            "Bahan ini ringan dan mudah dibersihkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahan ini ringan dan mudah dibersihkan.",
        audioToSpeak = "这种材料轻便而且易于清洗。"
    ),
    Exercise(
        id = "u239_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出于 安全 考虑 请 大家 系好 安全带",
        targetPinyin = "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài",
        targetTranslation = "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.",
        sentenceWithBlank = "Arti dari 「出于」 adalah ________.",
        options = listOf("pengeluaran", "perdagangan", "merek dagang", "karena"),
        correctAnswer = "karena",
        audioToSpeak = "出于安全考虑请大家系好安全带。"
    ),
    Exercise(
        id = "u239_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.",
        targetHanzi = "出于 安全 考虑 请 大家 系好 安全带",
        targetPinyin = "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài",
        wordChips = listOf("系好:jìhǎo", "考虑:kǎolǜ", "安全带:ānquándài", "请:qǐng", "大家:dàjiā", "安全:ānquán", "出于:Chūyú"),
        correctAnswer = "出于,安全,考虑,请,大家,系好,安全带",
        illustrationRes = 0,
        audioToSpeak = "出于安全考虑请大家系好安全带。"
    ),
    Exercise(
        id = "u239_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bahan ini ringan dan mudah dibersihkan.",
        targetHanzi = "这种 材料 轻便 而且 易于 清洗",
        targetPinyin = "Zhèzhǒng cáiliào qīngbiàn érqiě yìyú qīngxǐ",
        wordChips = listOf("材料:cáiliào", "而且:érqiě", "清洗:qīngxǐ", "易于:yìyú", "这种:Zhèzhǒng", "轻便:qīngbiàn"),
        correctAnswer = "这种,材料,轻便,而且,易于,清洗",
        audioToSpeak = "这种材料轻便而且易于清洗。"
    )
)

val bab239Stage4Part2Exercises = listOf(
    Exercise(
        id = "u239_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "易于",
        targetPinyin = "yìyú",
        targetTranslation = "mudah untuk",
        correctAnswer = "mudah untuk",
        audioToSpeak = "易于",
        pictureOptions = listOf(
            PictureOption("u239_s4_p2_p1_1", "mudah untuk", "", R.drawable.art_edu_study, true),
            PictureOption("u239_s4_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u239_s4_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u239_s4_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u239_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汇",
        targetPinyin = "huì",
        targetTranslation = "mengirim uang / berkumpul",
        correctAnswer = "mengirim uang / berkumpul",
        audioToSpeak = "汇",
        pictureOptions = listOf(
            PictureOption("u239_s4_p2_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u239_s4_p2_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u239_s4_p2_p2_1", "mengirim uang / berkumpul", "", R.drawable.art_social_party, true),
            PictureOption("u239_s4_p2_p2_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u239_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s4_p2_q3_pc1_opt2", "perdagangan", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s4_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u239_s4_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u239_s4_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u239_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s4_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u239_s4_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u239_s4_p2_q3_pc2_opt4", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s4_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u239_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s4_p2_q3_1", "易于", "yìyú", "mudah untuk"),
            MatchPairItem("u239_s4_p2_q3_2", "汇", "huì", "mengirim uang / berkumpul"),
            MatchPairItem("u239_s4_p2_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s4_p2_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mudah untuk",
        sentenceWithBlank = "易于 (________)",
        targetHanzi = "易于",
        targetPinyin = "yìyú",
        correctAnswer = "yiyu",
        keyboardKeys = listOf("y", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "易于"
    ),
    Exercise(
        id = "u239_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim uang / berkumpul",
        sentenceWithBlank = "汇 (________)",
        targetHanzi = "汇",
        targetPinyin = "huì",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "汇"
    ),
    Exercise(
        id = "u239_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 昨天 去 银行 给 弟弟 汇了 学费",
        targetPinyin = "Māma zuótiān qù yínháng gěi dìdi huìle xuéfèi",
        targetTranslation = "Kemarin Ibu pergi ke bank untuk mentransfer uang kuliah adik.",
        options = listOf(
            "Kemarin Ibu pergi ke bank untuk mentransfer uang kuliah adik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemarin Ibu pergi ke bank untuk mentransfer uang kuliah adik.",
        audioToSpeak = "妈妈昨天去银行给弟弟汇了学费。"
    ),
    Exercise(
        id = "u239_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 提出 这个 建议 完全 是 出于 好意",
        targetPinyin = "Tā tíchū zhège jiànyì wánquán shì chūyú hǎoyì",
        targetTranslation = "Dia mengajukan saran ini sepenuhnya karena niat baik.",
        options = listOf(
            "Dia mengajukan saran ini sepenuhnya karena niat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia mengajukan saran ini sepenuhnya karena niat baik.",
        audioToSpeak = "他提出这个建议完全是出于好意。"
    ),
    Exercise(
        id = "u239_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 昨天 去 银行 给 弟弟 汇了 学费",
        targetPinyin = "Māma zuótiān qù yínháng gěi dìdi huìle xuéfèi",
        targetTranslation = "Kemarin Ibu pergi ke bank untuk mentransfer uang kuliah adik.",
        sentenceWithBlank = "Arti dari 「易于」 adalah ________.",
        options = listOf("merek dagang", "mudah untuk", "pengeluaran", "perdagangan"),
        correctAnswer = "mudah untuk",
        audioToSpeak = "妈妈昨天去银行给弟弟汇了学费。"
    ),
    Exercise(
        id = "u239_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemarin Ibu pergi ke bank untuk mentransfer uang kuliah adik.",
        targetHanzi = "妈妈 昨天 去 银行 给 弟弟 汇了 学费",
        targetPinyin = "Māma zuótiān qù yínháng gěi dìdi huìle xuéfèi",
        wordChips = listOf("学费:xuéfèi", "汇了:huìle", "去:qù", "妈妈:Māma", "银行:yínháng", "弟弟:dìdi", "昨天:zuótiān", "给:gěi"),
        correctAnswer = "妈妈,昨天,去,银行,给,弟弟,汇了,学费",
        illustrationRes = 0,
        audioToSpeak = "妈妈昨天去银行给弟弟汇了学费。"
    ),
    Exercise(
        id = "u239_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia mengajukan saran ini sepenuhnya karena niat baik.",
        targetHanzi = "他 提出 这个 建议 完全 是 出于 好意",
        targetPinyin = "Tā tíchū zhège jiànyì wánquán shì chūyú hǎoyì",
        wordChips = listOf("是:shì", "他:Tā", "出于:chūyú", "提出:tíchū", "完全:wánquán", "好意:hǎoyì", "建议:jiànyì", "这个:zhège"),
        correctAnswer = "他,提出,这个,建议,完全,是,出于,好意",
        audioToSpeak = "他提出这个建议完全是出于好意。"
    )
)
