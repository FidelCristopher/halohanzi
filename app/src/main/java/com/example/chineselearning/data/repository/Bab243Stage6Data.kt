package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 243 - Stage 6: Basah Kuyup, Memadamkan & Menebang
 * Kosakata: 淋 (lín), 灭 (miè), 砍 (kǎn)
 */

val bab243Stage6Part1Exercises = listOf(
    Exercise(
        id = "u243_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "没带伞他在路上淋得浑身湿透",
        targetPinyin = "Méidàisǎn tā zài lùshàng línde húnshēn shītòu",
        targetTranslation = "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.",
        dialogueSpeakerText = "离开房间前记得把灯光全部灭掉",
        dialogueSpeakerPinyin = "Líkāi fángjiān qián jìde bǎ dēngguāng quánbù mièdiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("路上:lùshàng", "在:zài", "湿透:shītòu", "浑身:húnshēn", "没带伞:Méidàisǎn", "他:tā", "淋得:línde"),
        correctAnswer = "没带伞,他,在,路上,淋得,浑身,湿透",
        audioToSpeak = "没带伞他在路上淋得浑身湿透。"
    ),
    Exercise(
        id = "u243_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "离开房间前记得把灯光全部灭掉",
        targetPinyin = "Líkāi fángjiān qián jìde bǎ dēngguāng quánbù mièdiào",
        targetTranslation = "Sebelum meninggalkan kamar, ingat matikan semua lampu.",
        dialogueSpeakerText = "没带伞他在路上淋得浑身湿透",
        dialogueSpeakerPinyin = "Méidàisǎn tā zài lùshàng línde húnshēn shītòu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("把:bǎ", "前:qián", "全部:quánbù", "灭掉:mièdiào", "记得:jìde", "灯光:dēngguāng", "房间:fángjiān", "离开:Líkāi"),
        correctAnswer = "离开,房间,前,记得,把,灯光,全部,灭掉",
        audioToSpeak = "离开房间前记得把灯光全部灭掉。"
    ),
    Exercise(
        id = "u243_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "没带伞他在路上淋得浑身湿透",
        targetPinyin = "Méidàisǎn tā zài lùshàng línde húnshēn shītòu",
        targetTranslation = "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.",
        sentenceWithBlank = "____ 他 在 路上 淋得 浑身 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("没带伞:Méidàisǎn", "湿透:shītòu", "路上:lùshàng", "在:zài"),
        correctAnswer = "没带伞,湿透",
        audioToSpeak = "没带伞他在路上淋得浑身湿透。"
    ),
    Exercise(
        id = "u243_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "离开房间前记得把灯光全部灭掉",
        targetPinyin = "Líkāi fángjiān qián jìde bǎ dēngguāng quánbù mièdiào",
        targetTranslation = "Sebelum meninggalkan kamar, ingat matikan semua lampu.",
        sentenceWithBlank = "____ 房间 前 记得 把 灯光 全部 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("离开:Líkāi", "灭掉:mièdiào", "把:bǎ", "前:qián"),
        correctAnswer = "离开,灭掉",
        audioToSpeak = "离开房间前记得把灯光全部灭掉。"
    ),
    Exercise(
        id = "u243_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淋",
        targetPinyin = "lín",
        targetTranslation = "kehujanan / menyiram",
        correctAnswer = "kehujanan / menyiram",
        audioToSpeak = "淋",
        pictureOptions = listOf(
            PictureOption("u243_s6_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u243_s6_p1_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u243_s6_p1_p1_1", "kehujanan / menyiram", "", R.drawable.art_weather_rain, true),
            PictureOption("u243_s6_p1_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u243_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灭",
        targetPinyin = "miè",
        targetTranslation = "padam / memadamkan",
        correctAnswer = "padam / memadamkan",
        audioToSpeak = "灭",
        pictureOptions = listOf(
            PictureOption("u243_s6_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u243_s6_p1_p2_1", "padam / memadamkan", "", R.drawable.art_tour_travel, true),
            PictureOption("u243_s6_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u243_s6_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u243_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s6_p1_q3_pc1_opt2", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s6_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u243_s6_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u243_s6_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u243_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s6_p1_q3_pc2_opt4", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s6_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u243_s6_p1_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u243_s6_p1_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u243_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s6_p1_q3_1", "淋", "lín", "kehujanan / menyiram"),
            MatchPairItem("u243_s6_p1_q3_2", "灭", "miè", "padam / memadamkan"),
            MatchPairItem("u243_s6_p1_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s6_p1_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehujanan / menyiram",
        sentenceWithBlank = "淋 (________)",
        targetHanzi = "淋",
        targetPinyin = "lín",
        correctAnswer = "lin",
        keyboardKeys = listOf("l", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "淋"
    ),
    Exercise(
        id = "u243_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padam / memadamkan",
        sentenceWithBlank = "灭 (________)",
        targetHanzi = "灭",
        targetPinyin = "miè",
        correctAnswer = "mie",
        keyboardKeys = listOf("m", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "灭"
    ),
    Exercise(
        id = "u243_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没带伞 他 在 路上 淋得 浑身 湿透",
        targetPinyin = "Méidàisǎn tā zài lùshàng línde húnshēn shītòu",
        targetTranslation = "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.",
        options = listOf(
            "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.",
        audioToSpeak = "没带伞他在路上淋得浑身湿透。"
    ),
    Exercise(
        id = "u243_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开 房间 前 记得 把 灯光 全部 灭掉",
        targetPinyin = "Líkāi fángjiān qián jìde bǎ dēngguāng quánbù mièdiào",
        targetTranslation = "Sebelum meninggalkan kamar, ingat matikan semua lampu.",
        options = listOf(
            "Sebelum meninggalkan kamar, ingat matikan semua lampu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum meninggalkan kamar, ingat matikan semua lampu.",
        audioToSpeak = "离开房间前记得把灯光全部灭掉。"
    ),
    Exercise(
        id = "u243_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "没带伞 他 在 路上 淋得 浑身 湿透",
        targetPinyin = "Méidàisǎn tā zài lùshàng línde húnshēn shītòu",
        targetTranslation = "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.",
        sentenceWithBlank = "Tidak membawa payung, dia ________ sampai basah kuyup di jalan.",
        options = listOf("bersemangat maju", "memimpin", "kehujanan", "pegawai"),
        correctAnswer = "kehujanan",
        audioToSpeak = "没带伞他在路上淋得浑身湿透。"
    ),
    Exercise(
        id = "u243_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.",
        targetHanzi = "没带伞 他 在 路上 淋得 浑身 湿透",
        targetPinyin = "Méidàisǎn tā zài lùshàng línde húnshēn shītòu",
        wordChips = listOf("路上:lùshàng", "在:zài", "湿透:shītòu", "浑身:húnshēn", "没带伞:Méidàisǎn", "他:tā", "淋得:línde"),
        correctAnswer = "没带伞,他,在,路上,淋得,浑身,湿透",
        illustrationRes = 0,
        audioToSpeak = "没带伞他在路上淋得浑身湿透。"
    ),
    Exercise(
        id = "u243_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum meninggalkan kamar, ingat matikan semua lampu.",
        targetHanzi = "离开 房间 前 记得 把 灯光 全部 灭掉",
        targetPinyin = "Líkāi fángjiān qián jìde bǎ dēngguāng quánbù mièdiào",
        wordChips = listOf("把:bǎ", "前:qián", "全部:quánbù", "灭掉:mièdiào", "记得:jìde", "灯光:dēngguāng", "房间:fángjiān", "离开:Líkāi"),
        correctAnswer = "离开,房间,前,记得,把,灯光,全部,灭掉",
        audioToSpeak = "离开房间前记得把灯光全部灭掉。"
    )
)

val bab243Stage6Part2Exercises = listOf(
    Exercise(
        id = "u243_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灭",
        targetPinyin = "miè",
        targetTranslation = "padam / memadamkan",
        correctAnswer = "padam / memadamkan",
        audioToSpeak = "灭",
        pictureOptions = listOf(
            PictureOption("u243_s6_p2_p1_1", "padam / memadamkan", "", R.drawable.art_two_friends, true),
            PictureOption("u243_s6_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u243_s6_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u243_s6_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u243_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "砍",
        targetPinyin = "kǎn",
        targetTranslation = "memotong / menebang",
        correctAnswer = "memotong / menebang",
        audioToSpeak = "砍",
        pictureOptions = listOf(
            PictureOption("u243_s6_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u243_s6_p2_p2_1", "memotong / menebang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u243_s6_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u243_s6_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u243_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s6_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u243_s6_p2_q3_pc1_opt2", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s6_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u243_s6_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u243_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s6_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u243_s6_p2_q3_pc2_opt4", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s6_p2_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u243_s6_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u243_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s6_p2_q3_1", "灭", "miè", "padam / memadamkan"),
            MatchPairItem("u243_s6_p2_q3_2", "砍", "kǎn", "memotong / menebang"),
            MatchPairItem("u243_s6_p2_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s6_p2_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padam / memadamkan",
        sentenceWithBlank = "灭 (________)",
        targetHanzi = "灭",
        targetPinyin = "miè",
        correctAnswer = "mie",
        keyboardKeys = listOf("m", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "灭"
    ),
    Exercise(
        id = "u243_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotong / menebang",
        sentenceWithBlank = "砍 (________)",
        targetHanzi = "砍",
        targetPinyin = "kǎn",
        correctAnswer = "kan",
        keyboardKeys = listOf("k", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "砍"
    ),
    Exercise(
        id = "u243_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 森林 严禁 随意 乱 砍 树木",
        targetPinyin = "Bǎohù sēnlín yánjìn suíyì luàn kǎn shùmù",
        targetTranslation = "Lindungi hutan, dilarang keras menebang pohon sembarangan.",
        options = listOf(
            "Lindungi hutan, dilarang keras menebang pohon sembarangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lindungi hutan, dilarang keras menebang pohon sembarangan.",
        audioToSpeak = "保护森林严禁随意乱砍树木。"
    ),
    Exercise(
        id = "u243_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "消防员 很快 就 把 大火 扑 灭 了",
        targetPinyin = "Xiāofángyuán hěnkuài jiù bǎ dàhuǒ pū miè le",
        targetTranslation = "Petugas pemadam kebakaran segera memadamkan api besar itu.",
        options = listOf(
            "Petugas pemadam kebakaran segera memadamkan api besar itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Petugas pemadam kebakaran segera memadamkan api besar itu.",
        audioToSpeak = "消防员很快就把大火扑灭了。"
    ),
    Exercise(
        id = "u243_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "保护 森林 严禁 随意 乱 砍 树木",
        targetPinyin = "Bǎohù sēnlín yánjìn suíyì luàn kǎn shùmù",
        targetTranslation = "Lindungi hutan, dilarang keras menebang pohon sembarangan.",
        sentenceWithBlank = "Arti dari 「灭」 adalah ________.",
        options = listOf("memimpin", "pegawai", "padam", "bersemangat maju"),
        correctAnswer = "padam",
        audioToSpeak = "保护森林严禁随意乱砍树木。"
    ),
    Exercise(
        id = "u243_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lindungi hutan, dilarang keras menebang pohon sembarangan.",
        targetHanzi = "保护 森林 严禁 随意 乱 砍 树木",
        targetPinyin = "Bǎohù sēnlín yánjìn suíyì luàn kǎn shùmù",
        wordChips = listOf("保护:Bǎohù", "乱:luàn", "随意:suíyì", "树木:shùmù", "森林:sēnlín", "严禁:yánjìn", "砍:kǎn"),
        correctAnswer = "保护,森林,严禁,随意,乱,砍,树木",
        illustrationRes = 0,
        audioToSpeak = "保护森林严禁随意乱砍树木。"
    ),
    Exercise(
        id = "u243_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Petugas pemadam kebakaran segera memadamkan api besar itu.",
        targetHanzi = "消防员 很快 就 把 大火 扑 灭 了",
        targetPinyin = "Xiāofángyuán hěnkuài jiù bǎ dàhuǒ pū miè le",
        wordChips = listOf("大火:dàhuǒ", "了:le", "很快:hěnkuài", "就:jiù", "消防员:Xiāofángyuán", "把:bǎ", "灭:miè", "扑:pū"),
        correctAnswer = "消防员,很快,就,把,大火,扑,灭,了",
        audioToSpeak = "消防员很快就把大火扑灭了。"
    )
)
