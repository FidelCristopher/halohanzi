package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 243 - Stage 5: Mengejek, Menghindari & Melacak
 * Kosakata: 嘲笑 (cháoxiào), 躲避 (duǒbì), 跟踪 (gēnzōng)
 */

val bab243Stage5Part1Exercises = listOf(
    Exercise(
        id = "u243_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要嘲笑别人的失误要多鼓励",
        targetPinyin = "Búyào cháoxiào biérén de shīwù yào duō gǔlì",
        targetTranslation = "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.",
        dialogueSpeakerText = "行人纷纷跑进屋檐下躲避大雨",
        dialogueSpeakerPinyin = "Xíngrén fēnfēn pǎojìn wūyán xià duǒbì dàyǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("鼓励:gǔlì", "的:de", "嘲笑:cháoxiào", "不要:Búyào", "多:duō", "失误:shīwù", "要:yào", "别人:biérén"),
        correctAnswer = "不要,嘲笑,别人,的,失误,要,多,鼓励",
        audioToSpeak = "不要嘲笑别人的失误要多鼓励。"
    ),
    Exercise(
        id = "u243_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "行人纷纷跑进屋檐下躲避大雨",
        targetPinyin = "Xíngrén fēnfēn pǎojìn wūyán xià duǒbì dàyǔ",
        targetTranslation = "Pejalan kaki bergegas masuk ke bawah atap untuk menghindari hujan deras.",
        dialogueSpeakerText = "不要嘲笑别人的失误要多鼓励",
        dialogueSpeakerPinyin = "Búyào cháoxiào biérén de shīwù yào duō gǔlì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大雨:dàyǔ", "躲避:duǒbì", "跑进:pǎojìn", "行人:Xíngrén", "纷纷:fēnfēn", "屋檐:wūyán", "下:xià"),
        correctAnswer = "行人,纷纷,跑进,屋檐,下,躲避,大雨",
        audioToSpeak = "行人纷纷跑进屋檐下躲避大雨。"
    ),
    Exercise(
        id = "u243_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要嘲笑别人的失误要多鼓励",
        targetPinyin = "Búyào cháoxiào biérén de shīwù yào duō gǔlì",
        targetTranslation = "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.",
        sentenceWithBlank = "____ 嘲笑 别人 的 失误 要 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Búyào", "鼓励:gǔlì", "的:de", "嘲笑:cháoxiào"),
        correctAnswer = "不要,鼓励",
        audioToSpeak = "不要嘲笑别人的失误要多鼓励。"
    ),
    Exercise(
        id = "u243_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "行人纷纷跑进屋檐下躲避大雨",
        targetPinyin = "Xíngrén fēnfēn pǎojìn wūyán xià duǒbì dàyǔ",
        targetTranslation = "Pejalan kaki bergegas masuk ke bawah atap untuk menghindari hujan deras.",
        sentenceWithBlank = "____ 纷纷 跑进 屋檐 下 躲避 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("行人:Xíngrén", "大雨:dàyǔ", "躲避:duǒbì", "跑进:pǎojìn"),
        correctAnswer = "行人,大雨",
        audioToSpeak = "行人纷纷跑进屋檐下躲避大雨。"
    ),
    Exercise(
        id = "u243_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘲笑",
        targetPinyin = "cháoxiào",
        targetTranslation = "mengejek / menertawakan",
        correctAnswer = "mengejek / menertawakan",
        audioToSpeak = "嘲笑",
        pictureOptions = listOf(
            PictureOption("u243_s5_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u243_s5_p1_p1_1", "mengejek / menertawakan", "", R.drawable.art_body_mouth, true),
            PictureOption("u243_s5_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u243_s5_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u243_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躲避",
        targetPinyin = "duǒbì",
        targetTranslation = "menghindari / berlindung",
        correctAnswer = "menghindari / berlindung",
        audioToSpeak = "躲避",
        pictureOptions = listOf(
            PictureOption("u243_s5_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u243_s5_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u243_s5_p1_p2_1", "menghindari / berlindung", "", R.drawable.art_work_clipboard, true),
            PictureOption("u243_s5_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u243_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s5_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u243_s5_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u243_s5_p1_q3_pc1_opt1", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s5_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u243_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s5_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u243_s5_p1_q3_pc2_opt2", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s5_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u243_s5_p1_q3_pc2_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u243_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s5_p1_q3_1", "嘲笑", "cháoxiào", "mengejek / menertawakan"),
            MatchPairItem("u243_s5_p1_q3_2", "躲避", "duǒbì", "menghindari / berlindung"),
            MatchPairItem("u243_s5_p1_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s5_p1_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengejek / menertawakan",
        sentenceWithBlank = "嘲笑 (________)",
        targetHanzi = "嘲笑",
        targetPinyin = "cháoxiào",
        correctAnswer = "chaoxiao",
        keyboardKeys = listOf("c", "h", "a", "o", "x", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "嘲笑"
    ),
    Exercise(
        id = "u243_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghindari / berlindung",
        sentenceWithBlank = "躲避 (________)",
        targetHanzi = "躲避",
        targetPinyin = "duǒbì",
        correctAnswer = "duobi",
        keyboardKeys = listOf("d", "u", "o", "b", "i", "a", "e", "g", "h", "j", "l", "m"),
        audioToSpeak = "躲避"
    ),
    Exercise(
        id = "u243_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 嘲笑 别人 的 失误 要 多 鼓励",
        targetPinyin = "Búyào cháoxiào biérén de shīwù yào duō gǔlì",
        targetTranslation = "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.",
        options = listOf(
            "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.",
        audioToSpeak = "不要嘲笑别人的失误要多鼓励。"
    ),
    Exercise(
        id = "u243_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "行人 纷纷 跑进 屋檐 下 躲避 大雨",
        targetPinyin = "Xíngrén fēnfēn pǎojìn wūyán xià duǒbì dàyǔ",
        targetTranslation = "Pejalan kaki bergegas masuk ke bawah atap untuk menghindari hujan deras.",
        options = listOf(
            "Pejalan kaki bergegas masuk ke bawah atap untuk menghindari hujan deras.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pejalan kaki bergegas masuk ke bawah atap untuk menghindari hujan deras.",
        audioToSpeak = "行人纷纷跑进屋檐下躲避大雨。"
    ),
    Exercise(
        id = "u243_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "不要 嘲笑 别人 的 失误 要 多 鼓励",
        targetPinyin = "Búyào cháoxiào biérén de shīwù yào duō gǔlì",
        targetTranslation = "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.",
        sentenceWithBlank = "Jangan ________ kesalahan orang lain, berilah lebih banyak semangat.",
        options = listOf("bersemangat maju", "memimpin", "pegawai", "mengejek"),
        correctAnswer = "mengejek",
        audioToSpeak = "不要嘲笑别人的失误要多鼓励。"
    ),
    Exercise(
        id = "u243_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.",
        targetHanzi = "不要 嘲笑 别人 的 失误 要 多 鼓励",
        targetPinyin = "Búyào cháoxiào biérén de shīwù yào duō gǔlì",
        wordChips = listOf("鼓励:gǔlì", "的:de", "嘲笑:cháoxiào", "不要:Búyào", "多:duō", "失误:shīwù", "要:yào", "别人:biérén"),
        correctAnswer = "不要,嘲笑,别人,的,失误,要,多,鼓励",
        illustrationRes = 0,
        audioToSpeak = "不要嘲笑别人的失误要多鼓励。"
    ),
    Exercise(
        id = "u243_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pejalan kaki bergegas masuk ke bawah atap untuk menghindari hujan deras.",
        targetHanzi = "行人 纷纷 跑进 屋檐 下 躲避 大雨",
        targetPinyin = "Xíngrén fēnfēn pǎojìn wūyán xià duǒbì dàyǔ",
        wordChips = listOf("大雨:dàyǔ", "躲避:duǒbì", "跑进:pǎojìn", "行人:Xíngrén", "纷纷:fēnfēn", "屋檐:wūyán", "下:xià"),
        correctAnswer = "行人,纷纷,跑进,屋檐,下,躲避,大雨",
        audioToSpeak = "行人纷纷跑进屋檐下躲避大雨。"
    )
)

val bab243Stage5Part2Exercises = listOf(
    Exercise(
        id = "u243_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躲避",
        targetPinyin = "duǒbì",
        targetTranslation = "menghindari / berlindung",
        correctAnswer = "menghindari / berlindung",
        audioToSpeak = "躲避",
        pictureOptions = listOf(
            PictureOption("u243_s5_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u243_s5_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u243_s5_p2_p1_1", "menghindari / berlindung", "", R.drawable.art_edu_study, true),
            PictureOption("u243_s5_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u243_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跟踪",
        targetPinyin = "gēnzōng",
        targetTranslation = "melacak / memantau",
        correctAnswer = "melacak / memantau",
        audioToSpeak = "跟踪",
        pictureOptions = listOf(
            PictureOption("u243_s5_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u243_s5_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u243_s5_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u243_s5_p2_p2_1", "melacak / memantau", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u243_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s5_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u243_s5_p2_q3_pc1_opt4", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s5_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u243_s5_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u243_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s5_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u243_s5_p2_q3_pc2_opt3", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s5_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u243_s5_p2_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u243_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s5_p2_q3_1", "躲避", "duǒbì", "menghindari / berlindung"),
            MatchPairItem("u243_s5_p2_q3_2", "跟踪", "gēnzōng", "melacak / memantau"),
            MatchPairItem("u243_s5_p2_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s5_p2_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghindari / berlindung",
        sentenceWithBlank = "躲避 (________)",
        targetHanzi = "躲避",
        targetPinyin = "duǒbì",
        correctAnswer = "duobi",
        keyboardKeys = listOf("d", "u", "o", "b", "i", "a", "e", "g", "h", "j", "l", "m"),
        audioToSpeak = "躲避"
    ),
    Exercise(
        id = "u243_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melacak / memantau",
        sentenceWithBlank = "跟踪 (________)",
        targetHanzi = "跟踪",
        targetPinyin = "gēnzōng",
        correctAnswer = "genzong",
        keyboardKeys = listOf("g", "e", "n", "z", "o", "a", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "跟踪"
    ),
    Exercise(
        id = "u243_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 手机 上 可以 实时 跟踪 快递 位置",
        targetPinyin = "Zài shǒujī shàng kěyǐ shíshí gēnzōng kuàidì wèizhì",
        targetTranslation = "Di ponsel kita bisa melacak posisi paket secara langsung.",
        options = listOf(
            "Di ponsel kita bisa melacak posisi paket secara langsung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di ponsel kita bisa melacak posisi paket secara langsung.",
        audioToSpeak = "在手机上可以实时跟踪快递位置。"
    ),
    Exercise(
        id = "u243_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 困难 应该 勇敢 面对 而不是 躲避",
        targetPinyin = "Yùdào kùnnan yīnggāi yǒnggǎn miànduì érbúshì duǒbì",
        targetTranslation = "Saat menghadapi kesulitan, hadapi dengan berani bukan menghindarinya.",
        options = listOf(
            "Saat menghadapi kesulitan, hadapi dengan berani bukan menghindarinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menghadapi kesulitan, hadapi dengan berani bukan menghindarinya.",
        audioToSpeak = "遇到困难应该勇敢面对而不是躲避。"
    ),
    Exercise(
        id = "u243_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "在 手机 上 可以 实时 跟踪 快递 位置",
        targetPinyin = "Zài shǒujī shàng kěyǐ shíshí gēnzōng kuàidì wèizhì",
        targetTranslation = "Di ponsel kita bisa melacak posisi paket secara langsung.",
        sentenceWithBlank = "Arti dari 「躲避」 adalah ________.",
        options = listOf("bersemangat maju", "pegawai", "memimpin", "menghindari"),
        correctAnswer = "menghindari",
        audioToSpeak = "在手机上可以实时跟踪快递位置。"
    ),
    Exercise(
        id = "u243_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di ponsel kita bisa melacak posisi paket secara langsung.",
        targetHanzi = "在 手机 上 可以 实时 跟踪 快递 位置",
        targetPinyin = "Zài shǒujī shàng kěyǐ shíshí gēnzōng kuàidì wèizhì",
        wordChips = listOf("位置:wèizhì", "手机:shǒujī", "快递:kuàidì", "跟踪:gēnzōng", "实时:shíshí", "可以:kěyǐ", "上:shàng", "在:Zài"),
        correctAnswer = "在,手机,上,可以,实时,跟踪,快递,位置",
        illustrationRes = 0,
        audioToSpeak = "在手机上可以实时跟踪快递位置。"
    ),
    Exercise(
        id = "u243_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat menghadapi kesulitan, hadapi dengan berani bukan menghindarinya.",
        targetHanzi = "遇到 困难 应该 勇敢 面对 而不是 躲避",
        targetPinyin = "Yùdào kùnnan yīnggāi yǒnggǎn miànduì érbúshì duǒbì",
        wordChips = listOf("面对:miànduì", "勇敢:yǒnggǎn", "躲避:duǒbì", "而不是:érbúshì", "困难:kùnnan", "应该:yīnggāi", "遇到:Yùdào"),
        correctAnswer = "遇到,困难,应该,勇敢,面对,而不是,躲避",
        audioToSpeak = "遇到困难应该勇敢面对而不是躲避。"
    )
)
