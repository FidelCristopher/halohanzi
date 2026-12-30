package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 5: Menerobos, Merebut & Memperhatikan
 * Kosakata: 闯 (chuǎng), 夺 (duó), 顾 (gù)
 */

val bab249Stage5Part1Exercises = listOf(
    Exercise(
        id = "u249_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "无论多着急过马路都不能闯红灯",
        targetPinyin = "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng",
        targetTranslation = "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.",
        dialogueSpeakerText = "中国跳水队再次成功夺得冠军",
        dialogueSpeakerPinyin = "Zhōngguó tiàoshuǐduì zàicì chénggōng duó dé guànjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不能:bùnéng", "过马路:guòmǎlù", "红灯:hóngdēng", "着急:zháojí", "都:dōu", "闯:chuǎng", "多:duō", "无论:Wúlùn"),
        correctAnswer = "无论,多,着急,过马路,都,不能,闯,红灯",
        audioToSpeak = "无论多着急过马路都不能闯红灯。"
    ),
    Exercise(
        id = "u249_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国跳水队再次成功夺得冠军",
        targetPinyin = "Zhōngguó tiàoshuǐduì zàicì chénggōng duó dé guànjūn",
        targetTranslation = "Tim loncat indah Tiongkok kembali berhasil meraih juara.",
        dialogueSpeakerText = "无论多着急过马路都不能闯红灯",
        dialogueSpeakerPinyin = "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("冠军:guànjūn", "跳水队:tiàoshuǐduì", "再次:zàicì", "中国:Zhōngguó", "成功:chénggōng", "得:dé", "夺:duó"),
        correctAnswer = "中国,跳水队,再次,成功,夺,得,冠军",
        audioToSpeak = "中国跳水队再次成功夺得冠军。"
    ),
    Exercise(
        id = "u249_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "无论多着急过马路都不能闯红灯",
        targetPinyin = "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng",
        targetTranslation = "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.",
        sentenceWithBlank = "____ 多 着急 过马路 都 不能 闯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("无论:Wúlùn", "红灯:hóngdēng", "不能:bùnéng", "过马路:guòmǎlù"),
        correctAnswer = "无论,红灯",
        audioToSpeak = "无论多着急过马路都不能闯红灯。"
    ),
    Exercise(
        id = "u249_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国跳水队再次成功夺得冠军",
        targetPinyin = "Zhōngguó tiàoshuǐduì zàicì chénggōng duó dé guànjūn",
        targetTranslation = "Tim loncat indah Tiongkok kembali berhasil meraih juara.",
        sentenceWithBlank = "____ 跳水队 再次 成功 夺 得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "冠军:guànjūn", "跳水队:tiàoshuǐduì", "再次:zàicì"),
        correctAnswer = "中国,冠军",
        audioToSpeak = "中国跳水队再次成功夺得冠军。"
    ),
    Exercise(
        id = "u249_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闯",
        targetPinyin = "chuǎng",
        targetTranslation = "menerobos / merantau",
        correctAnswer = "menerobos / merantau",
        audioToSpeak = "闯",
        pictureOptions = listOf(
            PictureOption("u249_s5_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u249_s5_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u249_s5_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u249_s5_p1_p1_1", "menerobos / merantau", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u249_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夺",
        targetPinyin = "duó",
        targetTranslation = "merebut / meraih",
        correctAnswer = "merebut / meraih",
        audioToSpeak = "夺",
        pictureOptions = listOf(
            PictureOption("u249_s5_p1_p2_1", "merebut / meraih", "", R.drawable.art_tour_travel, true),
            PictureOption("u249_s5_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u249_s5_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u249_s5_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u249_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s5_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u249_s5_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u249_s5_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u249_s5_p1_q3_pc1_opt3", "diplomasi", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u249_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s5_p1_q3_pc2_opt1", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s5_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u249_s5_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u249_s5_p1_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u249_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s5_p1_q3_1", "闯", "chuǎng", "menerobos / merantau"),
            MatchPairItem("u249_s5_p1_q3_2", "夺", "duó", "merebut / meraih"),
            MatchPairItem("u249_s5_p1_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s5_p1_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerobos / merantau",
        sentenceWithBlank = "闯 (________)",
        targetHanzi = "闯",
        targetPinyin = "chuǎng",
        correctAnswer = "chuang",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "闯"
    ),
    Exercise(
        id = "u249_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merebut / meraih",
        sentenceWithBlank = "夺 (________)",
        targetHanzi = "夺",
        targetPinyin = "duó",
        correctAnswer = "duo",
        keyboardKeys = listOf("d", "u", "o", "a", "e", "i", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "夺"
    ),
    Exercise(
        id = "u249_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论 多 着急 过马路 都 不能 闯 红灯",
        targetPinyin = "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng",
        targetTranslation = "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.",
        options = listOf(
            "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.",
        audioToSpeak = "无论多着急过马路都不能闯红灯。"
    ),
    Exercise(
        id = "u249_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 跳水队 再次 成功 夺 得 冠军",
        targetPinyin = "Zhōngguó tiàoshuǐduì zàicì chénggōng duó dé guànjūn",
        targetTranslation = "Tim loncat indah Tiongkok kembali berhasil meraih juara.",
        options = listOf(
            "Tim loncat indah Tiongkok kembali berhasil meraih juara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim loncat indah Tiongkok kembali berhasil meraih juara.",
        audioToSpeak = "中国跳水队再次成功夺得冠军。"
    ),
    Exercise(
        id = "u249_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "无论 多 着急 过马路 都 不能 闯 红灯",
        targetPinyin = "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng",
        targetTranslation = "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.",
        sentenceWithBlank = "Seberapa pun terburu-buru, menyeberang jalan tidak boleh ________ lampu merah.",
        options = listOf("interaksi sosial", "dalam dan luar negeri", "menerobos", "diplomasi"),
        correctAnswer = "menerobos",
        audioToSpeak = "无论多着急过马路都不能闯红灯。"
    ),
    Exercise(
        id = "u249_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.",
        targetHanzi = "无论 多 着急 过马路 都 不能 闯 红灯",
        targetPinyin = "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng",
        wordChips = listOf("不能:bùnéng", "过马路:guòmǎlù", "红灯:hóngdēng", "着急:zháojí", "都:dōu", "闯:chuǎng", "多:duō", "无论:Wúlùn"),
        correctAnswer = "无论,多,着急,过马路,都,不能,闯,红灯",
        illustrationRes = 0,
        audioToSpeak = "无论多着急过马路都不能闯红灯。"
    ),
    Exercise(
        id = "u249_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tim loncat indah Tiongkok kembali berhasil meraih juara.",
        targetHanzi = "中国 跳水队 再次 成功 夺 得 冠军",
        targetPinyin = "Zhōngguó tiàoshuǐduì zàicì chénggōng duó dé guànjūn",
        wordChips = listOf("冠军:guànjūn", "跳水队:tiàoshuǐduì", "再次:zàicì", "中国:Zhōngguó", "成功:chénggōng", "得:dé", "夺:duó"),
        correctAnswer = "中国,跳水队,再次,成功,夺,得,冠军",
        audioToSpeak = "中国跳水队再次成功夺得冠军。"
    )
)

val bab249Stage5Part2Exercises = listOf(
    Exercise(
        id = "u249_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夺",
        targetPinyin = "duó",
        targetTranslation = "merebut / meraih",
        correctAnswer = "merebut / meraih",
        audioToSpeak = "夺",
        pictureOptions = listOf(
            PictureOption("u249_s5_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u249_s5_p2_p1_1", "merebut / meraih", "", R.drawable.art_two_friends, true),
            PictureOption("u249_s5_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u249_s5_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u249_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顾",
        targetPinyin = "gù",
        targetTranslation = "mengurus / memperhatikan",
        correctAnswer = "mengurus / memperhatikan",
        audioToSpeak = "顾",
        pictureOptions = listOf(
            PictureOption("u249_s5_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u249_s5_p2_p2_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u249_s5_p2_p2_1", "mengurus / memperhatikan", "", R.drawable.art_person_guru, true),
            PictureOption("u249_s5_p2_p2_3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u249_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s5_p2_q3_pc1_opt3", "diplomasi", "", R.drawable.art_pos_out, true),
            PictureOption("u249_s5_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u249_s5_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u249_s5_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u249_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s5_p2_q3_pc2_opt2", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s5_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u249_s5_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u249_s5_p2_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u249_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s5_p2_q3_1", "夺", "duó", "merebut / meraih"),
            MatchPairItem("u249_s5_p2_q3_2", "顾", "gù", "mengurus / memperhatikan"),
            MatchPairItem("u249_s5_p2_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s5_p2_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merebut / meraih",
        sentenceWithBlank = "夺 (________)",
        targetHanzi = "夺",
        targetPinyin = "duó",
        correctAnswer = "duo",
        keyboardKeys = listOf("d", "u", "o", "a", "e", "i", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "夺"
    ),
    Exercise(
        id = "u249_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus / memperhatikan",
        sentenceWithBlank = "顾 (________)",
        targetHanzi = "顾",
        targetPinyin = "gù",
        correctAnswer = "gu",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "顾"
    ),
    Exercise(
        id = "u249_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 最近 太忙 连 吃饭 都顾 不 上",
        targetPinyin = "Tā zuìjìn tàimáng lián chīfàn dōugù bú shàng",
        targetTranslation = "Dia belakangan terlalu sibuk sampai tidak sempat mengurus makan.",
        options = listOf(
            "Dia belakangan terlalu sibuk sampai tidak sempat mengurus makan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia belakangan terlalu sibuk sampai tidak sempat mengurus makan.",
        audioToSpeak = "他最近太忙连吃饭都顾不上。"
    ),
    Exercise(
        id = "u249_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻人 应该 勇敢去 外面 的 世界 闯 一闯",
        targetPinyin = "Niánqīngrén yīnggāi yǒnggǎnqù wàimiàn de shìjiè chuǎng yìchuǎng",
        targetTranslation = "Anak muda sebaiknya berani merantau mencoba dunia luar.",
        options = listOf(
            "Anak muda sebaiknya berani merantau mencoba dunia luar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak muda sebaiknya berani merantau mencoba dunia luar.",
        audioToSpeak = "年轻人应该勇敢去外面的世界闯一闯。"
    ),
    Exercise(
        id = "u249_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 最近 太忙 连 吃饭 都顾 不 上",
        targetPinyin = "Tā zuìjìn tàimáng lián chīfàn dōugù bú shàng",
        targetTranslation = "Dia belakangan terlalu sibuk sampai tidak sempat mengurus makan.",
        sentenceWithBlank = "Arti dari 「夺」 adalah ________.",
        options = listOf("diplomasi", "merebut", "interaksi sosial", "dalam dan luar negeri"),
        correctAnswer = "merebut",
        audioToSpeak = "他最近太忙连吃饭都顾不上。"
    ),
    Exercise(
        id = "u249_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia belakangan terlalu sibuk sampai tidak sempat mengurus makan.",
        targetHanzi = "他 最近 太忙 连 吃饭 都顾 不 上",
        targetPinyin = "Tā zuìjìn tàimáng lián chīfàn dōugù bú shàng",
        wordChips = listOf("都顾:dōugù", "吃饭:chīfàn", "连:lián", "不:bú", "最近:zuìjìn", "他:Tā", "上:shàng", "太忙:tàimáng"),
        correctAnswer = "他,最近,太忙,连,吃饭,都顾,不,上",
        illustrationRes = 0,
        audioToSpeak = "他最近太忙连吃饭都顾不上。"
    ),
    Exercise(
        id = "u249_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak muda sebaiknya berani merantau mencoba dunia luar.",
        targetHanzi = "年轻人 应该 勇敢去 外面 的 世界 闯 一闯",
        targetPinyin = "Niánqīngrén yīnggāi yǒnggǎnqù wàimiàn de shìjiè chuǎng yìchuǎng",
        wordChips = listOf("世界:shìjiè", "年轻人:Niánqīngrén", "一闯:yìchuǎng", "的:de", "勇敢去:yǒnggǎnqù", "应该:yīnggāi", "闯:chuǎng", "外面:wàimiàn"),
        correctAnswer = "年轻人,应该,勇敢去,外面,的,世界,闯,一闯",
        audioToSpeak = "年轻人应该勇敢去外面的世界闯一闯。"
    )
)
