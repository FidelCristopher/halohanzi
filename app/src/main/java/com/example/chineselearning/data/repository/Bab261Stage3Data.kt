package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 261 - Stage 3: Jujur, Kebenaran & Dunia Luar
 * Kosakata: 实话 (shíhuà), 真相 (zhēnxiàng), 外界 (wàijiè)
 */

val bab261Stage3Part1Exercises = listOf(
    Exercise(
        id = "u261_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "说实话这道菜的味道真的非常不错",
        targetPinyin = "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò",
        targetTranslation = "Jujur saja, rasa masakan ini benar-benar sangat enak.",
        dialogueSpeakerText = "经过仔细调查事情的真相终于大白",
        dialogueSpeakerPinyin = "Jīngguò zǐxì diàochá shìqing de zhēnxiàng zhōngyú dàbái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("说:Shuō", "这道:zhèdào", "非常:fēicháng", "真的:zhēnde", "味道:wèidào", "实话:shíhuà", "不错:búcuò", "菜的:càide"),
        correctAnswer = "说,实话,这道,菜的,味道,真的,非常,不错",
        audioToSpeak = "说实话这道菜的味道真的非常不错。"
    ),
    Exercise(
        id = "u261_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经过仔细调查事情的真相终于大白",
        targetPinyin = "Jīngguò zǐxì diàochá shìqing de zhēnxiàng zhōngyú dàbái",
        targetTranslation = "Setelah penyelidikan cermat, fakta sebenarnya akhirnya terungkap.",
        dialogueSpeakerText = "说实话这道菜的味道真的非常不错",
        dialogueSpeakerPinyin = "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大白:dàbái", "仔细:zǐxì", "终于:zhōngyú", "经过:Jīngguò", "事情:shìqing", "调查:diàochá", "的:de", "真相:zhēnxiàng"),
        correctAnswer = "经过,仔细,调查,事情,的,真相,终于,大白",
        audioToSpeak = "经过仔细调查事情的真相终于大白。"
    ),
    Exercise(
        id = "u261_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "说实话这道菜的味道真的非常不错",
        targetPinyin = "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò",
        targetTranslation = "Jujur saja, rasa masakan ini benar-benar sangat enak.",
        sentenceWithBlank = "____ 实话 这道 菜的 味道 真的 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("说:Shuō", "不错:búcuò", "这道:zhèdào", "非常:fēicháng"),
        correctAnswer = "说,不错",
        audioToSpeak = "说实话这道菜的味道真的非常不错。"
    ),
    Exercise(
        id = "u261_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经过仔细调查事情的真相终于大白",
        targetPinyin = "Jīngguò zǐxì diàochá shìqing de zhēnxiàng zhōngyú dàbái",
        targetTranslation = "Setelah penyelidikan cermat, fakta sebenarnya akhirnya terungkap.",
        sentenceWithBlank = "____ 仔细 调查 事情 的 真相 终于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经过:Jīngguò", "大白:dàbái", "仔细:zǐxì", "终于:zhōngyú"),
        correctAnswer = "经过,大白",
        audioToSpeak = "经过仔细调查事情的真相终于大白。"
    ),
    Exercise(
        id = "u261_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实话",
        targetPinyin = "shíhuà",
        targetTranslation = "perkataan jujur",
        correctAnswer = "perkataan jujur",
        audioToSpeak = "实话",
        pictureOptions = listOf(
            PictureOption("u261_s3_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u261_s3_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u261_s3_p1_p1_1", "perkataan jujur", "", R.drawable.art_body_mouth, true),
            PictureOption("u261_s3_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u261_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真相",
        targetPinyin = "zhēnxiàng",
        targetTranslation = "fakta sebenarnya",
        correctAnswer = "fakta sebenarnya",
        audioToSpeak = "真相",
        pictureOptions = listOf(
            PictureOption("u261_s3_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u261_s3_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u261_s3_p1_p2_1", "fakta sebenarnya", "", R.drawable.art_tour_travel, true),
            PictureOption("u261_s3_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u261_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s3_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u261_s3_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u261_s3_p1_q3_pc1_opt1", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s3_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u261_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s3_p1_q3_pc2_opt1", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s3_p1_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u261_s3_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u261_s3_p1_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u261_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s3_p1_q3_1", "实话", "shíhuà", "perkataan jujur"),
            MatchPairItem("u261_s3_p1_q3_2", "真相", "zhēnxiàng", "fakta sebenarnya"),
            MatchPairItem("u261_s3_p1_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s3_p1_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perkataan jujur",
        sentenceWithBlank = "实话 (________)",
        targetHanzi = "实话",
        targetPinyin = "shíhuà",
        correctAnswer = "shihua",
        keyboardKeys = listOf("s", "h", "i", "u", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "实话"
    ),
    Exercise(
        id = "u261_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fakta sebenarnya",
        sentenceWithBlank = "真相 (________)",
        targetHanzi = "真相",
        targetPinyin = "zhēnxiàng",
        correctAnswer = "zhenxiang",
        keyboardKeys = listOf("z", "h", "e", "n", "x", "i", "a", "g", "o", "u", "b", "d"),
        audioToSpeak = "真相"
    ),
    Exercise(
        id = "u261_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "说 实话 这道 菜的 味道 真的 非常 不错",
        targetPinyin = "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò",
        targetTranslation = "Jujur saja, rasa masakan ini benar-benar sangat enak.",
        options = listOf(
            "Jujur saja, rasa masakan ini benar-benar sangat enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jujur saja, rasa masakan ini benar-benar sangat enak.",
        audioToSpeak = "说实话这道菜的味道真的非常不错。"
    ),
    Exercise(
        id = "u261_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 仔细 调查 事情 的 真相 终于 大白",
        targetPinyin = "Jīngguò zǐxì diàochá shìqing de zhēnxiàng zhōngyú dàbái",
        targetTranslation = "Setelah penyelidikan cermat, fakta sebenarnya akhirnya terungkap.",
        options = listOf(
            "Setelah penyelidikan cermat, fakta sebenarnya akhirnya terungkap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah penyelidikan cermat, fakta sebenarnya akhirnya terungkap.",
        audioToSpeak = "经过仔细调查事情的真相终于大白。"
    ),
    Exercise(
        id = "u261_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "说 实话 这道 菜的 味道 真的 非常 不错",
        targetPinyin = "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò",
        targetTranslation = "Jujur saja, rasa masakan ini benar-benar sangat enak.",
        sentenceWithBlank = "Arti dari 「实话」 adalah ________.",
        options = listOf("konsep", "membayangkan", "perkataan jujur", "alur pemikiran"),
        correctAnswer = "perkataan jujur",
        audioToSpeak = "说实话这道菜的味道真的非常不错。"
    ),
    Exercise(
        id = "u261_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jujur saja, rasa masakan ini benar-benar sangat enak.",
        targetHanzi = "说 实话 这道 菜的 味道 真的 非常 不错",
        targetPinyin = "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò",
        wordChips = listOf("说:Shuō", "这道:zhèdào", "非常:fēicháng", "真的:zhēnde", "味道:wèidào", "实话:shíhuà", "不错:búcuò", "菜的:càide"),
        correctAnswer = "说,实话,这道,菜的,味道,真的,非常,不错",
        illustrationRes = 0,
        audioToSpeak = "说实话这道菜的味道真的非常不错。"
    ),
    Exercise(
        id = "u261_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah penyelidikan cermat, fakta sebenarnya akhirnya terungkap.",
        targetHanzi = "经过 仔细 调查 事情 的 真相 终于 大白",
        targetPinyin = "Jīngguò zǐxì diàochá shìqing de zhēnxiàng zhōngyú dàbái",
        wordChips = listOf("大白:dàbái", "仔细:zǐxì", "终于:zhōngyú", "经过:Jīngguò", "事情:shìqing", "调查:diàochá", "的:de", "真相:zhēnxiàng"),
        correctAnswer = "经过,仔细,调查,事情,的,真相,终于,大白",
        audioToSpeak = "经过仔细调查事情的真相终于大白。"
    )
)

val bab261Stage3Part2Exercises = listOf(
    Exercise(
        id = "u261_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真相",
        targetPinyin = "zhēnxiàng",
        targetTranslation = "fakta sebenarnya",
        correctAnswer = "fakta sebenarnya",
        audioToSpeak = "真相",
        pictureOptions = listOf(
            PictureOption("u261_s3_p2_p1_1", "fakta sebenarnya", "", R.drawable.art_two_friends, true),
            PictureOption("u261_s3_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u261_s3_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u261_s3_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u261_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外界",
        targetPinyin = "wàijiè",
        targetTranslation = "dunia luar / pihak luar",
        correctAnswer = "dunia luar / pihak luar",
        audioToSpeak = "外界",
        pictureOptions = listOf(
            PictureOption("u261_s3_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u261_s3_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u261_s3_p2_p2_1", "dunia luar / pihak luar", "", R.drawable.art_pos_out, true),
            PictureOption("u261_s3_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u261_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s3_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u261_s3_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u261_s3_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u261_s3_p2_q3_pc1_opt3", "konsep / prinsip", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u261_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s3_p2_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u261_s3_p2_q3_pc2_opt3", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s3_p2_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u261_s3_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u261_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s3_p2_q3_1", "真相", "zhēnxiàng", "fakta sebenarnya"),
            MatchPairItem("u261_s3_p2_q3_2", "外界", "wàijiè", "dunia luar / pihak luar"),
            MatchPairItem("u261_s3_p2_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s3_p2_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fakta sebenarnya",
        sentenceWithBlank = "真相 (________)",
        targetHanzi = "真相",
        targetPinyin = "zhēnxiàng",
        correctAnswer = "zhenxiang",
        keyboardKeys = listOf("z", "h", "e", "n", "x", "i", "a", "g", "o", "u", "b", "d"),
        audioToSpeak = "真相"
    ),
    Exercise(
        id = "u261_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dunia luar / pihak luar",
        sentenceWithBlank = "外界 (________)",
        targetHanzi = "外界",
        targetPinyin = "wàijiè",
        correctAnswer = "waijie",
        keyboardKeys = listOf("w", "a", "i", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "外界"
    ),
    Exercise(
        id = "u261_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 太 在意 外界 的 评价 做好 自己",
        targetPinyin = "Búyào tài zàiyì wàijiè de píngjià zuòhǎo zìjǐ",
        targetTranslation = "Jangan terlalu memikirkan penilaian luar, lakukan yang terbaik saja.",
        options = listOf(
            "Jangan terlalu memikirkan penilaian luar, lakukan yang terbaik saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan terlalu memikirkan penilaian luar, lakukan yang terbaik saja.",
        audioToSpeak = "不要太在意外界的评价做好自己。"
    ),
    Exercise(
        id = "u261_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 之间 应该 坦诚 相待 多 说 实话",
        targetPinyin = "Péngyou zhījiān yīnggāi tǎnchéng xiāngdài duō shuō shíhuà",
        targetTranslation = "Antarteman harus saling terbuka dan berkata jujur.",
        options = listOf(
            "Antarteman harus saling terbuka dan berkata jujur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Antarteman harus saling terbuka dan berkata jujur.",
        audioToSpeak = "朋友之间应该坦诚相待多说实话。"
    ),
    Exercise(
        id = "u261_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "不要 太 在意 外界 的 评价 做好 自己",
        targetPinyin = "Búyào tài zàiyì wàijiè de píngjià zuòhǎo zìjǐ",
        targetTranslation = "Jangan terlalu memikirkan penilaian luar, lakukan yang terbaik saja.",
        sentenceWithBlank = "Arti dari 「真相」 adalah ________.",
        options = listOf("konsep", "membayangkan", "alur pemikiran", "fakta sebenarnya"),
        correctAnswer = "fakta sebenarnya",
        audioToSpeak = "不要太在意外界的评价做好自己。"
    ),
    Exercise(
        id = "u261_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan terlalu memikirkan penilaian luar, lakukan yang terbaik saja.",
        targetHanzi = "不要 太 在意 外界 的 评价 做好 自己",
        targetPinyin = "Búyào tài zàiyì wàijiè de píngjià zuòhǎo zìjǐ",
        wordChips = listOf("外界:wàijiè", "的:de", "在意:zàiyì", "太:tài", "做好:zuòhǎo", "评价:píngjià", "不要:Búyào", "自己:zìjǐ"),
        correctAnswer = "不要,太,在意,外界,的,评价,做好,自己",
        illustrationRes = 0,
        audioToSpeak = "不要太在意外界的评价做好自己。"
    ),
    Exercise(
        id = "u261_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Antarteman harus saling terbuka dan berkata jujur.",
        targetHanzi = "朋友 之间 应该 坦诚 相待 多 说 实话",
        targetPinyin = "Péngyou zhījiān yīnggāi tǎnchéng xiāngdài duō shuō shíhuà",
        wordChips = listOf("之间:zhījiān", "相待:xiāngdài", "坦诚:tǎnchéng", "应该:yīnggāi", "实话:shíhuà", "朋友:Péngyou", "多:duō", "说:shuō"),
        correctAnswer = "朋友,之间,应该,坦诚,相待,多,说,实话",
        audioToSpeak = "朋友之间应该坦诚相待多说实话。"
    )
)
