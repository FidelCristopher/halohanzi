package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 243 - Stage 7: Bercampur & Berperang
 * Kosakata: 混 (hùn), 打仗 (dǎzhàng)
 */

val bab243Stage7Part1Exercises = listOf(
    Exercise(
        id = "u243_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请不要把生食和熟食混在一起",
        targetPinyin = "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ",
        targetTranslation = "Tolong jangan mencampur makanan mentah dan matang jadi satu.",
        dialogueSpeakerText = "全世界人民都渴望和平反对打仗",
        dialogueSpeakerPinyin = "Quánshìjiè rénmín dōu kěwàng hépíng fǎnduì dǎzhàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("和:hé", "不要:búyào", "请:Qǐng", "混:hùn", "把:bǎ", "在一起:zàiyìqǐ", "熟食:shúshí", "生食:shēngshí"),
        correctAnswer = "请,不要,把,生食,和,熟食,混,在一起",
        audioToSpeak = "请不要把生食和熟食混在一起。"
    ),
    Exercise(
        id = "u243_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "全世界人民都渴望和平反对打仗",
        targetPinyin = "Quánshìjiè rénmín dōu kěwàng hépíng fǎnduì dǎzhàng",
        targetTranslation = "Rakyat seluruh dunia mendambakan perdamaian dan menolak peperangan.",
        dialogueSpeakerText = "请不要把生食和熟食混在一起",
        dialogueSpeakerPinyin = "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打仗:dǎzhàng", "渴望:kěwàng", "都:dōu", "和平:hépíng", "全世界:Quánshìjiè", "反对:fǎnduì", "人民:rénmín"),
        correctAnswer = "全世界,人民,都,渴望,和平,反对,打仗",
        audioToSpeak = "全世界人民都渴望和平反对打仗。"
    ),
    Exercise(
        id = "u243_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请不要把生食和熟食混在一起",
        targetPinyin = "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ",
        targetTranslation = "Tolong jangan mencampur makanan mentah dan matang jadi satu.",
        sentenceWithBlank = "____ 不要 把 生食 和 熟食 混 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "在一起:zàiyìqǐ", "和:hé", "不要:búyào"),
        correctAnswer = "请,在一起",
        audioToSpeak = "请不要把生食和熟食混在一起。"
    ),
    Exercise(
        id = "u243_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "全世界人民都渴望和平反对打仗",
        targetPinyin = "Quánshìjiè rénmín dōu kěwàng hépíng fǎnduì dǎzhàng",
        targetTranslation = "Rakyat seluruh dunia mendambakan perdamaian dan menolak peperangan.",
        sentenceWithBlank = "____ 人民 都 渴望 和平 反对 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("全世界:Quánshìjiè", "打仗:dǎzhàng", "渴望:kěwàng", "都:dōu"),
        correctAnswer = "全世界,打仗",
        audioToSpeak = "全世界人民都渴望和平反对打仗。"
    ),
    Exercise(
        id = "u243_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "混",
        targetPinyin = "hùn",
        targetTranslation = "bercampur / membaur",
        correctAnswer = "bercampur / membaur",
        audioToSpeak = "混",
        pictureOptions = listOf(
            PictureOption("u243_s7_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u243_s7_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u243_s7_p1_p1_1", "bercampur / membaur", "", R.drawable.art_two_friends, true),
            PictureOption("u243_s7_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u243_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打仗",
        targetPinyin = "dǎzhàng",
        targetTranslation = "berperang",
        correctAnswer = "berperang",
        audioToSpeak = "打仗",
        pictureOptions = listOf(
            PictureOption("u243_s7_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u243_s7_p1_p2_1", "berperang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u243_s7_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u243_s7_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u243_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s7_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u243_s7_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u243_s7_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u243_s7_p1_q3_pc1_opt3", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u243_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s7_p1_q3_pc2_opt2", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s7_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u243_s7_p1_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u243_s7_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u243_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s7_p1_q3_1", "混", "hùn", "bercampur / membaur"),
            MatchPairItem("u243_s7_p1_q3_2", "打仗", "dǎzhàng", "berperang"),
            MatchPairItem("u243_s7_p1_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s7_p1_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bercampur / membaur",
        sentenceWithBlank = "混 (________)",
        targetHanzi = "混",
        targetPinyin = "hùn",
        correctAnswer = "hun",
        keyboardKeys = listOf("h", "u", "n", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "混"
    ),
    Exercise(
        id = "u243_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berperang",
        sentenceWithBlank = "打仗 (________)",
        targetHanzi = "打仗",
        targetPinyin = "dǎzhàng",
        correctAnswer = "dazhang",
        keyboardKeys = listOf("d", "a", "z", "h", "n", "g", "e", "i", "o", "u", "b", "j"),
        audioToSpeak = "打仗"
    ),
    Exercise(
        id = "u243_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 不要 把 生食 和 熟食 混 在一起",
        targetPinyin = "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ",
        targetTranslation = "Tolong jangan mencampur makanan mentah dan matang jadi satu.",
        options = listOf(
            "Tolong jangan mencampur makanan mentah dan matang jadi satu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong jangan mencampur makanan mentah dan matang jadi satu.",
        audioToSpeak = "请不要把生食和熟食混在一起。"
    ),
    Exercise(
        id = "u243_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全世界 人民 都 渴望 和平 反对 打仗",
        targetPinyin = "Quánshìjiè rénmín dōu kěwàng hépíng fǎnduì dǎzhàng",
        targetTranslation = "Rakyat seluruh dunia mendambakan perdamaian dan menolak peperangan.",
        options = listOf(
            "Rakyat seluruh dunia mendambakan perdamaian dan menolak peperangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rakyat seluruh dunia mendambakan perdamaian dan menolak peperangan.",
        audioToSpeak = "全世界人民都渴望和平反对打仗。"
    ),
    Exercise(
        id = "u243_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 不要 把 生食 和 熟食 混 在一起",
        targetPinyin = "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ",
        targetTranslation = "Tolong jangan mencampur makanan mentah dan matang jadi satu.",
        sentenceWithBlank = "Arti dari 「混」 adalah ________.",
        options = listOf("bercampur", "memimpin", "bersemangat maju", "pegawai"),
        correctAnswer = "bercampur",
        audioToSpeak = "请不要把生食和熟食混在一起。"
    ),
    Exercise(
        id = "u243_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jangan mencampur makanan mentah dan matang jadi satu.",
        targetHanzi = "请 不要 把 生食 和 熟食 混 在一起",
        targetPinyin = "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ",
        wordChips = listOf("和:hé", "不要:búyào", "请:Qǐng", "混:hùn", "把:bǎ", "在一起:zàiyìqǐ", "熟食:shúshí", "生食:shēngshí"),
        correctAnswer = "请,不要,把,生食,和,熟食,混,在一起",
        illustrationRes = 0,
        audioToSpeak = "请不要把生食和熟食混在一起。"
    ),
    Exercise(
        id = "u243_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rakyat seluruh dunia mendambakan perdamaian dan menolak peperangan.",
        targetHanzi = "全世界 人民 都 渴望 和平 反对 打仗",
        targetPinyin = "Quánshìjiè rénmín dōu kěwàng hépíng fǎnduì dǎzhàng",
        wordChips = listOf("打仗:dǎzhàng", "渴望:kěwàng", "都:dōu", "和平:hépíng", "全世界:Quánshìjiè", "反对:fǎnduì", "人民:rénmín"),
        correctAnswer = "全世界,人民,都,渴望,和平,反对,打仗",
        audioToSpeak = "全世界人民都渴望和平反对打仗。"
    )
)

val bab243Stage7Part2Exercises = listOf(
    Exercise(
        id = "u243_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "混",
        targetPinyin = "hùn",
        targetTranslation = "bercampur / membaur",
        correctAnswer = "bercampur / membaur",
        audioToSpeak = "混",
        pictureOptions = listOf(
            PictureOption("u243_s7_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u243_s7_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u243_s7_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u243_s7_p2_p1_1", "bercampur / membaur", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u243_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打仗",
        targetPinyin = "dǎzhàng",
        targetTranslation = "berperang",
        correctAnswer = "berperang",
        audioToSpeak = "打仗",
        pictureOptions = listOf(
            PictureOption("u243_s7_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u243_s7_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u243_s7_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u243_s7_p2_p2_1", "berperang", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u243_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s7_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u243_s7_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u243_s7_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u243_s7_p2_q3_pc1_opt3", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u243_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s7_p2_q3_pc2_opt3", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s7_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u243_s7_p2_q3_pc2_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u243_s7_p2_q3_pc2_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u243_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s7_p2_q3_1", "混", "hùn", "bercampur / membaur"),
            MatchPairItem("u243_s7_p2_q3_2", "打仗", "dǎzhàng", "berperang"),
            MatchPairItem("u243_s7_p2_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s7_p2_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bercampur / membaur",
        sentenceWithBlank = "混 (________)",
        targetHanzi = "混",
        targetPinyin = "hùn",
        correctAnswer = "hun",
        keyboardKeys = listOf("h", "u", "n", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "混"
    ),
    Exercise(
        id = "u243_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berperang",
        sentenceWithBlank = "打仗 (________)",
        targetHanzi = "打仗",
        targetPinyin = "dǎzhàng",
        correctAnswer = "dazhang",
        keyboardKeys = listOf("d", "a", "z", "h", "n", "g", "e", "i", "o", "u", "b", "j"),
        audioToSpeak = "打仗"
    ),
    Exercise(
        id = "u243_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 刚来 公司 几天 就 和 大家 混熟了",
        targetPinyin = "Tā gānglái gōngsī jǐtiān jiù hé dàjiā hùnshúle",
        targetTranslation = "Dia baru beberapa hari di kantor sudah akrab membaur dengan semua orang.",
        options = listOf(
            "Dia baru beberapa hari di kantor sudah akrab membaur dengan semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia baru beberapa hari di kantor sudah akrab membaur dengan semua orang.",
        audioToSpeak = "他刚来公司几天就和大家混熟了。"
    ),
    Exercise(
        id = "u243_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 历史电影 还原 了 古代 打仗 的 场景",
        targetPinyin = "Zhèbù lìshǐdiànyǐng huányuán le gǔdài dǎzhàng de chǎngjǐng",
        targetTranslation = "Film sejarah ini menggambarkan kembali adegan perang zaman kuno.",
        options = listOf(
            "Film sejarah ini menggambarkan kembali adegan perang zaman kuno.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film sejarah ini menggambarkan kembali adegan perang zaman kuno.",
        audioToSpeak = "这部历史电影还原了古代打仗的场景。"
    ),
    Exercise(
        id = "u243_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 刚来 公司 几天 就 和 大家 混熟了",
        targetPinyin = "Tā gānglái gōngsī jǐtiān jiù hé dàjiā hùnshúle",
        targetTranslation = "Dia baru beberapa hari di kantor sudah akrab membaur dengan semua orang.",
        sentenceWithBlank = "Arti dari 「混」 adalah ________.",
        options = listOf("memimpin", "bercampur", "pegawai", "bersemangat maju"),
        correctAnswer = "bercampur",
        audioToSpeak = "他刚来公司几天就和大家混熟了。"
    ),
    Exercise(
        id = "u243_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia baru beberapa hari di kantor sudah akrab membaur dengan semua orang.",
        targetHanzi = "他 刚来 公司 几天 就 和 大家 混熟了",
        targetPinyin = "Tā gānglái gōngsī jǐtiān jiù hé dàjiā hùnshúle",
        wordChips = listOf("就:jiù", "他:Tā", "公司:gōngsī", "大家:dàjiā", "混熟了:hùnshúle", "和:hé", "刚来:gānglái", "几天:jǐtiān"),
        correctAnswer = "他,刚来,公司,几天,就,和,大家,混熟了",
        illustrationRes = 0,
        audioToSpeak = "他刚来公司几天就和大家混熟了。"
    ),
    Exercise(
        id = "u243_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film sejarah ini menggambarkan kembali adegan perang zaman kuno.",
        targetHanzi = "这部 历史电影 还原 了 古代 打仗 的 场景",
        targetPinyin = "Zhèbù lìshǐdiànyǐng huányuán le gǔdài dǎzhàng de chǎngjǐng",
        wordChips = listOf("古代:gǔdài", "的:de", "场景:chǎngjǐng", "打仗:dǎzhàng", "这部:Zhèbù", "历史电影:lìshǐdiànyǐng", "还原:huányuán", "了:le"),
        correctAnswer = "这部,历史电影,还原,了,古代,打仗,的,场景",
        audioToSpeak = "这部历史电影还原了古代打仗的场景。"
    )
)
