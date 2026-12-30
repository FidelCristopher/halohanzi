package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 6: Mengkritik, Mengalami & Terjebak
 * Kosakata: 指责 (zhǐzé), 历经 (lìjīng), 陷入 (xiànrù)
 */

val bab236Stage6Part1Exercises = listOf(
    Exercise(
        id = "u236_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出了问题应该解决而不是互相指责",
        targetPinyin = "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé",
        targetTranslation = "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.",
        dialogueSpeakerText = "这座古桥历经百年依然很坚固",
        dialogueSpeakerPinyin = "Zhèzuò gǔqiáo lìjīng bǎinián yīrán hěn jiāngù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("应该:yīnggāi", "互相:hùxiāng", "问题:wèntí", "解决:jiějué", "指责:zhǐzé", "而不是:érbúshì", "出了:Chūle"),
        correctAnswer = "出了,问题,应该,解决,而不是,互相,指责",
        audioToSpeak = "出了问题应该解决而不是互相指责。"
    ),
    Exercise(
        id = "u236_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座古桥历经百年依然很坚固",
        targetPinyin = "Zhèzuò gǔqiáo lìjīng bǎinián yīrán hěn jiāngù",
        targetTranslation = "Jembatan kuno ini melewati seratus tahun dan tetap kokoh.",
        dialogueSpeakerText = "出了问题应该解决而不是互相指责",
        dialogueSpeakerPinyin = "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坚固:jiāngù", "百年:bǎinián", "历经:lìjīng", "古桥:gǔqiáo", "依然:yīrán", "这座:Zhèzuò", "很:hěn"),
        correctAnswer = "这座,古桥,历经,百年,依然,很,坚固",
        audioToSpeak = "这座古桥历经百年依然很坚固。"
    ),
    Exercise(
        id = "u236_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出了问题应该解决而不是互相指责",
        targetPinyin = "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé",
        targetTranslation = "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.",
        sentenceWithBlank = "____ 问题 应该 解决 而不是 互相 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出了:Chūle", "指责:zhǐzé", "应该:yīnggāi", "互相:hùxiāng"),
        correctAnswer = "出了,指责",
        audioToSpeak = "出了问题应该解决而不是互相指责。"
    ),
    Exercise(
        id = "u236_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座古桥历经百年依然很坚固",
        targetPinyin = "Zhèzuò gǔqiáo lìjīng bǎinián yīrán hěn jiāngù",
        targetTranslation = "Jembatan kuno ini melewati seratus tahun dan tetap kokoh.",
        sentenceWithBlank = "____ 古桥 历经 百年 依然 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "坚固:jiāngù", "百年:bǎinián", "历经:lìjīng"),
        correctAnswer = "这座,坚固",
        audioToSpeak = "这座古桥历经百年依然很坚固。"
    ),
    Exercise(
        id = "u236_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指责",
        targetPinyin = "zhǐzé",
        targetTranslation = "menyalahkan / mengkritik",
        correctAnswer = "menyalahkan / mengkritik",
        audioToSpeak = "指责",
        pictureOptions = listOf(
            PictureOption("u236_s6_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u236_s6_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u236_s6_p1_p1_1", "menyalahkan / mengkritik", "", R.drawable.art_tour_travel, true),
            PictureOption("u236_s6_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u236_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "历经",
        targetPinyin = "lìjīng",
        targetTranslation = "melewati / mengalami",
        correctAnswer = "melewati / mengalami",
        audioToSpeak = "历经",
        pictureOptions = listOf(
            PictureOption("u236_s6_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u236_s6_p1_p2_1", "melewati / mengalami", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s6_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s6_p1_p2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u236_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s6_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u236_s6_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u236_s6_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u236_s6_p1_q3_pc1_opt2", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u236_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s6_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u236_s6_p1_q3_pc2_opt4", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u236_s6_p1_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u236_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s6_p1_q3_1", "指责", "zhǐzé", "menyalahkan / mengkritik"),
            MatchPairItem("u236_s6_p1_q3_2", "历经", "lìjīng", "melewati / mengalami"),
            MatchPairItem("u236_s6_p1_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s6_p1_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalahkan / mengkritik",
        sentenceWithBlank = "指责 (________)",
        targetHanzi = "指责",
        targetPinyin = "zhǐzé",
        correctAnswer = "zhize",
        keyboardKeys = listOf("z", "h", "i", "e", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "指责"
    ),
    Exercise(
        id = "u236_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewati / mengalami",
        sentenceWithBlank = "历经 (________)",
        targetHanzi = "历经",
        targetPinyin = "lìjīng",
        correctAnswer = "lijing",
        keyboardKeys = listOf("l", "i", "j", "n", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "历经"
    ),
    Exercise(
        id = "u236_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出了 问题 应该 解决 而不是 互相 指责",
        targetPinyin = "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé",
        targetTranslation = "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.",
        options = listOf(
            "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.",
        audioToSpeak = "出了问题应该解决而不是互相指责。"
    ),
    Exercise(
        id = "u236_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 古桥 历经 百年 依然 很 坚固",
        targetPinyin = "Zhèzuò gǔqiáo lìjīng bǎinián yīrán hěn jiāngù",
        targetTranslation = "Jembatan kuno ini melewati seratus tahun dan tetap kokoh.",
        options = listOf(
            "Jembatan kuno ini melewati seratus tahun dan tetap kokoh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jembatan kuno ini melewati seratus tahun dan tetap kokoh.",
        audioToSpeak = "这座古桥历经百年依然很坚固。"
    ),
    Exercise(
        id = "u236_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出了 问题 应该 解决 而不是 互相 指责",
        targetPinyin = "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé",
        targetTranslation = "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.",
        sentenceWithBlank = "Jika muncul masalah harus diselesaikan, bukan saling ________.",
        options = listOf("suasana", "menikmati pemandangan", "jumlah sesi", "menyalahkan"),
        correctAnswer = "menyalahkan",
        audioToSpeak = "出了问题应该解决而不是互相指责。"
    ),
    Exercise(
        id = "u236_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.",
        targetHanzi = "出了 问题 应该 解决 而不是 互相 指责",
        targetPinyin = "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé",
        wordChips = listOf("应该:yīnggāi", "互相:hùxiāng", "问题:wèntí", "解决:jiějué", "指责:zhǐzé", "而不是:érbúshì", "出了:Chūle"),
        correctAnswer = "出了,问题,应该,解决,而不是,互相,指责",
        illustrationRes = 0,
        audioToSpeak = "出了问题应该解决而不是互相指责。"
    ),
    Exercise(
        id = "u236_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jembatan kuno ini melewati seratus tahun dan tetap kokoh.",
        targetHanzi = "这座 古桥 历经 百年 依然 很 坚固",
        targetPinyin = "Zhèzuò gǔqiáo lìjīng bǎinián yīrán hěn jiāngù",
        wordChips = listOf("坚固:jiāngù", "百年:bǎinián", "历经:lìjīng", "古桥:gǔqiáo", "依然:yīrán", "这座:Zhèzuò", "很:hěn"),
        correctAnswer = "这座,古桥,历经,百年,依然,很,坚固",
        audioToSpeak = "这座古桥历经百年依然很坚固。"
    )
)

val bab236Stage6Part2Exercises = listOf(
    Exercise(
        id = "u236_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "历经",
        targetPinyin = "lìjīng",
        targetTranslation = "melewati / mengalami",
        correctAnswer = "melewati / mengalami",
        audioToSpeak = "历经",
        pictureOptions = listOf(
            PictureOption("u236_s6_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u236_s6_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s6_p2_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u236_s6_p2_p1_1", "melewati / mengalami", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u236_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陷入",
        targetPinyin = "xiànrù",
        targetTranslation = "terjebak / tenggelam dalam",
        correctAnswer = "terjebak / tenggelam dalam",
        audioToSpeak = "陷入",
        pictureOptions = listOf(
            PictureOption("u236_s6_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u236_s6_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u236_s6_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u236_s6_p2_p2_1", "terjebak / tenggelam dalam", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u236_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s6_p2_q3_pc1_opt4", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s6_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u236_s6_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u236_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u236_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s6_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u236_s6_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u236_s6_p2_q3_pc2_opt4", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s6_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u236_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s6_p2_q3_1", "历经", "lìjīng", "melewati / mengalami"),
            MatchPairItem("u236_s6_p2_q3_2", "陷入", "xiànrù", "terjebak / tenggelam dalam"),
            MatchPairItem("u236_s6_p2_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s6_p2_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewati / mengalami",
        sentenceWithBlank = "历经 (________)",
        targetHanzi = "历经",
        targetPinyin = "lìjīng",
        correctAnswer = "lijing",
        keyboardKeys = listOf("l", "i", "j", "n", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "历经"
    ),
    Exercise(
        id = "u236_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terjebak / tenggelam dalam",
        sentenceWithBlank = "陷入 (________)",
        targetHanzi = "陷入",
        targetPinyin = "xiànrù",
        correctAnswer = "xianru",
        keyboardKeys = listOf("x", "i", "a", "n", "r", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "陷入"
    ),
    Exercise(
        id = "u236_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听完 这番话 他 陷入 了 深深 的 思考",
        targetPinyin = "Tīngwán zhèfānhuà tā xiànrù le shēnshēn de sīkǎo",
        targetTranslation = "Setelah mendengar perkataan itu, dia tenggelam dalam pemikiran mendalam.",
        options = listOf(
            "Setelah mendengar perkataan itu, dia tenggelam dalam pemikiran mendalam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah mendengar perkataan itu, dia tenggelam dalam pemikiran mendalam.",
        audioToSpeak = "听完这番话他陷入了深深的思考。"
    ),
    Exercise(
        id = "u236_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 总是 指责 自己 下次 做好 就 行",
        targetPinyin = "Bié zǒngshì zhǐzé zìjǐ xiàcì zuòhǎo jiù xíng",
        targetTranslation = "Jangan terus menyalahkan diri sendiri, lain kali kerjakan lebih baik saja.",
        options = listOf(
            "Jangan terus menyalahkan diri sendiri, lain kali kerjakan lebih baik saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan terus menyalahkan diri sendiri, lain kali kerjakan lebih baik saja.",
        audioToSpeak = "别总是指责自己下次做好就行。"
    ),
    Exercise(
        id = "u236_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听完 这番话 他 陷入 了 深深 的 思考",
        targetPinyin = "Tīngwán zhèfānhuà tā xiànrù le shēnshēn de sīkǎo",
        targetTranslation = "Setelah mendengar perkataan itu, dia tenggelam dalam pemikiran mendalam.",
        sentenceWithBlank = "Arti dari 「历经」 adalah ________.",
        options = listOf("menikmati pemandangan", "melewati", "suasana", "jumlah sesi"),
        correctAnswer = "melewati",
        audioToSpeak = "听完这番话他陷入了深深的思考。"
    ),
    Exercise(
        id = "u236_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mendengar perkataan itu, dia tenggelam dalam pemikiran mendalam.",
        targetHanzi = "听完 这番话 他 陷入 了 深深 的 思考",
        targetPinyin = "Tīngwán zhèfānhuà tā xiànrù le shēnshēn de sīkǎo",
        wordChips = listOf("了:le", "思考:sīkǎo", "陷入:xiànrù", "的:de", "这番话:zhèfānhuà", "听完:Tīngwán", "深深:shēnshēn", "他:tā"),
        correctAnswer = "听完,这番话,他,陷入,了,深深,的,思考",
        illustrationRes = 0,
        audioToSpeak = "听完这番话他陷入了深深的思考。"
    ),
    Exercise(
        id = "u236_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan terus menyalahkan diri sendiri, lain kali kerjakan lebih baik saja.",
        targetHanzi = "别 总是 指责 自己 下次 做好 就 行",
        targetPinyin = "Bié zǒngshì zhǐzé zìjǐ xiàcì zuòhǎo jiù xíng",
        wordChips = listOf("自己:zìjǐ", "别:Bié", "行:xíng", "总是:zǒngshì", "下次:xiàcì", "就:jiù", "指责:zhǐzé", "做好:zuòhǎo"),
        correctAnswer = "别,总是,指责,自己,下次,做好,就,行",
        audioToSpeak = "别总是指责自己下次做好就行。"
    )
)
