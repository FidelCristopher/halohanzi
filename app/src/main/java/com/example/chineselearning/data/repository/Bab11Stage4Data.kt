package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 4: Masuk Kelas & Pulang Kelas
 * Kosakata: 上课 (shàngkè), 下课 (xiàkè)
 */

val bab11Stage4Part1Exercises = listOf(
    Exercise(
        id = "u11_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "八点准时上课",
        targetPinyin = "Bā diǎn zhǔnshí shàngkè",
        targetTranslation = "Masuk kelas tepat pukul delapan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("点:diǎn", "八:Bā", "上课:shàngkè", "准时:zhǔnshí"),
        correctAnswer = "八,点,准时,上课",
        audioToSpeak = "八点准时上课。"
    ),
    Exercise(
        id = "u11_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下课后去喝茶",
        targetPinyin = "Xiàkè hòu qù hēchá",
        targetTranslation = "Setelah kelas selesai pergi minum teh.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("后:hòu", "去:qù", "下课:Xiàkè", "喝茶:hēchá"),
        correctAnswer = "下课,后,去,喝茶",
        audioToSpeak = "下课后去喝茶。"
    ),
    Exercise(
        id = "u11_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "八点准时上课",
        targetPinyin = "Bā diǎn zhǔnshí shàngkè",
        targetTranslation = "Masuk kelas tepat pukul delapan.",
        sentenceWithBlank = "____ 点 准时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("八:Bā", "上课:shàngkè", "点:diǎn", "准时:zhǔnshí"),
        correctAnswer = "八,上课",
        audioToSpeak = "八点准时上课。"
    ),
    Exercise(
        id = "u11_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下课后去喝茶",
        targetPinyin = "Xiàkè hòu qù hēchá",
        targetTranslation = "Setelah kelas selesai pergi minum teh.",
        sentenceWithBlank = "____ 后 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下课:Xiàkè", "喝茶:hēchá", "后:hòu", "去:qù"),
        correctAnswer = "下课,喝茶",
        audioToSpeak = "下课后去喝茶。"
    ),
    Exercise(
        id = "u11_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上课",
        targetPinyin = "shàngkè",
        targetTranslation = "masuk kelas / mengajar",
        correctAnswer = "masuk kelas / mengajar",
        audioToSpeak = "上课",
        pictureOptions = listOf(
            PictureOption("u11_s4_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u11_s4_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u11_s4_p1_p1_1", "masuk kelas / mengajar", "", R.drawable.art_person_guru, true),
            PictureOption("u11_s4_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u11_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下课",
        targetPinyin = "xiàkè",
        targetTranslation = "selesai kelas",
        correctAnswer = "selesai kelas",
        audioToSpeak = "下课",
        pictureOptions = listOf(
            PictureOption("u11_s4_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u11_s4_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u11_s4_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u11_s4_p1_p2_1", "selesai kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u11_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s4_p1_q3_pc1_opt4", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u11_s4_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u11_s4_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u11_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s4_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u11_s4_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u11_s4_p1_q3_pc2_opt3", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s4_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u11_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s4_p1_q3_1", "上课", "shàngkè", "masuk kelas / mengajar"),
            MatchPairItem("u11_s4_p1_q3_2", "下课", "xiàkè", "selesai kelas"),
            MatchPairItem("u11_s4_p1_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s4_p1_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk kelas / mengajar",
        sentenceWithBlank = "上课 (________)",
        targetHanzi = "上课",
        targetPinyin = "shàngkè",
        correctAnswer = "shangke",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "k", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "上课"
    ),
    Exercise(
        id = "u11_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selesai kelas",
        sentenceWithBlank = "下课 (________)",
        targetHanzi = "下课",
        targetPinyin = "xiàkè",
        correctAnswer = "xiake",
        keyboardKeys = listOf("x", "i", "a", "k", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "下课"
    ),
    Exercise(
        id = "u11_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "八 点 准时 上课",
        targetPinyin = "Bā diǎn zhǔnshí shàngkè",
        targetTranslation = "Masuk kelas tepat pukul delapan.",
        options = listOf(
            "Masuk kelas tepat pukul delapan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masuk kelas tepat pukul delapan.",
        audioToSpeak = "八点准时上课。"
    ),
    Exercise(
        id = "u11_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课 后 去 喝茶",
        targetPinyin = "Xiàkè hòu qù hēchá",
        targetTranslation = "Setelah kelas selesai pergi minum teh.",
        options = listOf(
            "Setelah kelas selesai pergi minum teh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kelas selesai pergi minum teh.",
        audioToSpeak = "下课后去喝茶。"
    ),
    Exercise(
        id = "u11_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "八 点 准时 上课",
        targetPinyin = "Bā diǎn zhǔnshí shàngkè",
        targetTranslation = "Masuk kelas tepat pukul delapan.",
        sentenceWithBlank = "________ tepat pukul delapan.",
        options = listOf("sekolah dasar (SD)", "sekolah", "masuk kelas", "sekolah menengah"),
        correctAnswer = "masuk kelas",
        audioToSpeak = "八点准时上课。"
    ),
    Exercise(
        id = "u11_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masuk kelas tepat pukul delapan.",
        targetHanzi = "八 点 准时 上课",
        targetPinyin = "Bā diǎn zhǔnshí shàngkè",
        wordChips = listOf("点:diǎn", "八:Bā", "上课:shàngkè", "准时:zhǔnshí"),
        correctAnswer = "八,点,准时,上课",
        illustrationRes = 0,
        audioToSpeak = "八点准时上课。"
    ),
    Exercise(
        id = "u11_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah kelas selesai pergi minum teh.",
        targetHanzi = "下课 后 去 喝茶",
        targetPinyin = "Xiàkè hòu qù hēchá",
        wordChips = listOf("后:hòu", "去:qù", "下课:Xiàkè", "喝茶:hēchá"),
        correctAnswer = "下课,后,去,喝茶",
        audioToSpeak = "下课后去喝茶。"
    )
)

val bab11Stage4Part2Exercises = listOf(
    Exercise(
        id = "u11_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上课",
        targetPinyin = "shàngkè",
        targetTranslation = "masuk kelas / mengajar",
        correctAnswer = "masuk kelas / mengajar",
        audioToSpeak = "上课",
        pictureOptions = listOf(
            PictureOption("u11_s4_p2_p1_1", "masuk kelas / mengajar", "", R.drawable.art_person_guru, true),
            PictureOption("u11_s4_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u11_s4_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u11_s4_p2_p1_3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u11_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下课",
        targetPinyin = "xiàkè",
        targetTranslation = "selesai kelas",
        correctAnswer = "selesai kelas",
        audioToSpeak = "下课",
        pictureOptions = listOf(
            PictureOption("u11_s4_p2_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u11_s4_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u11_s4_p2_p2_1", "selesai kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u11_s4_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u11_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学校",
        targetPinyin = "xuéxiào",
        targetTranslation = "sekolah",
        correctAnswer = "sekolah",
        audioToSpeak = "学校",
        pictureOptions = listOf(
            PictureOption("u11_s4_p2_q3_pc1_opt2", "sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u11_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u11_s4_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u11_s4_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u11_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小学",
        targetPinyin = "xiǎoxué",
        targetTranslation = "sekolah dasar (SD)",
        correctAnswer = "sekolah dasar (SD)",
        audioToSpeak = "小学",
        pictureOptions = listOf(
            PictureOption("u11_s4_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u11_s4_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u11_s4_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u11_s4_p2_q3_pc2_opt3", "sekolah dasar (SD)", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u11_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u11_s4_p2_q3_1", "上课", "shàngkè", "masuk kelas / mengajar"),
            MatchPairItem("u11_s4_p2_q3_2", "下课", "xiàkè", "selesai kelas"),
            MatchPairItem("u11_s4_p2_q3_3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u11_s4_p2_q3_4", "小学", "xiǎoxué", "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk kelas / mengajar",
        sentenceWithBlank = "上课 (________)",
        targetHanzi = "上课",
        targetPinyin = "shàngkè",
        correctAnswer = "shangke",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "k", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "上课"
    ),
    Exercise(
        id = "u11_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selesai kelas",
        sentenceWithBlank = "下课 (________)",
        targetHanzi = "下课",
        targetPinyin = "xiàkè",
        correctAnswer = "xiake",
        keyboardKeys = listOf("x", "i", "a", "k", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "下课"
    ),
    Exercise(
        id = "u11_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上课的 时候请 认真 听 老师 讲",
        targetPinyin = "Shàngkède shíhouqǐng rènzhēn tīng lǎoshī jiǎng",
        targetTranslation = "Saat di kelas harap dengarkan penjelasan guru dengan saksama.",
        options = listOf(
            "Saat di kelas harap dengarkan penjelasan guru dengan saksama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat di kelas harap dengarkan penjelasan guru dengan saksama.",
        audioToSpeak = "上课的时候请认真听老师讲。"
    ),
    Exercise(
        id = "u11_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课后 咱们 一起去 食堂 吃 午饭",
        targetPinyin = "Xiàkèhòu zánmen yìqǐqù shítáng chī wǔfàn",
        targetTranslation = "Sepulang kelas yuk kita makan siang bareng di kantin.",
        options = listOf(
            "Sepulang kelas yuk kita makan siang bareng di kantin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepulang kelas yuk kita makan siang bareng di kantin.",
        audioToSpeak = "下课后咱们一起去食堂吃午饭。"
    ),
    Exercise(
        id = "u11_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "上课的 时候请 认真 听 老师 讲",
        targetPinyin = "Shàngkède shíhouqǐng rènzhēn tīng lǎoshī jiǎng",
        targetTranslation = "Saat di kelas harap dengarkan penjelasan guru dengan saksama.",
        sentenceWithBlank = "Arti dari 「上课」 adalah ________.",
        options = listOf("sekolah", "sekolah dasar (SD)", "masuk kelas", "sekolah menengah"),
        correctAnswer = "masuk kelas",
        audioToSpeak = "上课的时候请认真听老师讲。"
    ),
    Exercise(
        id = "u11_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat di kelas harap dengarkan penjelasan guru dengan saksama.",
        targetHanzi = "上课的 时候请 认真 听 老师 讲",
        targetPinyin = "Shàngkède shíhouqǐng rènzhēn tīng lǎoshī jiǎng",
        wordChips = listOf("时候请:shíhouqǐng", "听:tīng", "上课的:Shàngkède", "讲:jiǎng", "老师:lǎoshī", "认真:rènzhēn"),
        correctAnswer = "上课的,时候请,认真,听,老师,讲",
        illustrationRes = 0,
        audioToSpeak = "上课的时候请认真听老师讲。"
    ),
    Exercise(
        id = "u11_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepulang kelas yuk kita makan siang bareng di kantin.",
        targetHanzi = "下课后 咱们 一起去 食堂 吃 午饭",
        targetPinyin = "Xiàkèhòu zánmen yìqǐqù shítáng chī wǔfàn",
        wordChips = listOf("吃:chī", "下课后:Xiàkèhòu", "咱们:zánmen", "午饭:wǔfàn", "食堂:shítáng", "一起去:yìqǐqù"),
        correctAnswer = "下课后,咱们,一起去,食堂,吃,午饭",
        audioToSpeak = "下课后咱们一起去食堂吃午饭。"
    )
)
