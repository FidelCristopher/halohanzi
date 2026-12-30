package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 243 - Stage 4: Sisi, Garpu & Lingkaran
 * Kosakata: 侧 (cè), 叉 (chā), 圈 (quān)
 */

val bab243Stage4Part1Exercises = listOf(
    Exercise(
        id = "u243_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "道路两侧种满了高大的梧桐树",
        targetPinyin = "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù",
        targetTranslation = "Kedua sisi jalan ditanami penuh pohon besar yang rindang.",
        dialogueSpeakerText = "吃西餐时通常左手拿叉右手拿刀",
        dialogueSpeakerPinyin = "Chī xīcān shí tōngcháng zuǒshǒu náchā yòushǒu nádāo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("侧:cè", "两:liǎng", "梧桐树:wútóngshù", "种满了:zhòngmǎnle", "高大的:gāodàde", "道路:Dàolù"),
        correctAnswer = "道路,两,侧,种满了,高大的,梧桐树",
        audioToSpeak = "道路两侧种满了高大的梧桐树。"
    ),
    Exercise(
        id = "u243_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吃西餐时通常左手拿叉右手拿刀",
        targetPinyin = "Chī xīcān shí tōngcháng zuǒshǒu náchā yòushǒu nádāo",
        targetTranslation = "Saat makan hidangan Barat, biasanya tangan kiri memegang garpu dan kanan pisau.",
        dialogueSpeakerText = "道路两侧种满了高大的梧桐树",
        dialogueSpeakerPinyin = "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("拿刀:nádāo", "右手:yòushǒu", "拿叉:náchā", "西餐:xīcān", "通常:tōngcháng", "时:shí", "左手:zuǒshǒu", "吃:Chī"),
        correctAnswer = "吃,西餐,时,通常,左手,拿叉,右手,拿刀",
        audioToSpeak = "吃西餐时通常左手拿叉右手拿刀。"
    ),
    Exercise(
        id = "u243_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "道路两侧种满了高大的梧桐树",
        targetPinyin = "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù",
        targetTranslation = "Kedua sisi jalan ditanami penuh pohon besar yang rindang.",
        sentenceWithBlank = "____ 两 侧 种满了 高大的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("道路:Dàolù", "梧桐树:wútóngshù", "侧:cè", "两:liǎng"),
        correctAnswer = "道路,梧桐树",
        audioToSpeak = "道路两侧种满了高大的梧桐树。"
    ),
    Exercise(
        id = "u243_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吃西餐时通常左手拿叉右手拿刀",
        targetPinyin = "Chī xīcān shí tōngcháng zuǒshǒu náchā yòushǒu nádāo",
        targetTranslation = "Saat makan hidangan Barat, biasanya tangan kiri memegang garpu dan kanan pisau.",
        sentenceWithBlank = "____ 西餐 时 通常 左手 拿叉 右手 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吃:Chī", "拿刀:nádāo", "右手:yòushǒu", "拿叉:náchā"),
        correctAnswer = "吃,拿刀",
        audioToSpeak = "吃西餐时通常左手拿叉右手拿刀。"
    ),
    Exercise(
        id = "u243_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "侧",
        targetPinyin = "cè",
        targetTranslation = "sisi / sebelah",
        correctAnswer = "sisi / sebelah",
        audioToSpeak = "侧",
        pictureOptions = listOf(
            PictureOption("u243_s4_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u243_s4_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u243_s4_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u243_s4_p1_p1_1", "sisi / sebelah", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u243_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叉",
        targetPinyin = "chā",
        targetTranslation = "garpu / menyilang",
        correctAnswer = "garpu / menyilang",
        audioToSpeak = "叉",
        pictureOptions = listOf(
            PictureOption("u243_s4_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u243_s4_p1_p2_1", "garpu / menyilang", "", R.drawable.art_two_friends, true),
            PictureOption("u243_s4_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u243_s4_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u243_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s4_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u243_s4_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u243_s4_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u243_s4_p1_q3_pc1_opt1", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u243_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s4_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u243_s4_p1_q3_pc2_opt2", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s4_p1_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u243_s4_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u243_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s4_p1_q3_1", "侧", "cè", "sisi / sebelah"),
            MatchPairItem("u243_s4_p1_q3_2", "叉", "chā", "garpu / menyilang"),
            MatchPairItem("u243_s4_p1_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s4_p1_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisi / sebelah",
        sentenceWithBlank = "侧 (________)",
        targetHanzi = "侧",
        targetPinyin = "cè",
        correctAnswer = "ce",
        keyboardKeys = listOf("c", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "侧"
    ),
    Exercise(
        id = "u243_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garpu / menyilang",
        sentenceWithBlank = "叉 (________)",
        targetHanzi = "叉",
        targetPinyin = "chā",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "叉"
    ),
    Exercise(
        id = "u243_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "道路 两 侧 种满了 高大的 梧桐树",
        targetPinyin = "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù",
        targetTranslation = "Kedua sisi jalan ditanami penuh pohon besar yang rindang.",
        options = listOf(
            "Kedua sisi jalan ditanami penuh pohon besar yang rindang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedua sisi jalan ditanami penuh pohon besar yang rindang.",
        audioToSpeak = "道路两侧种满了高大的梧桐树。"
    ),
    Exercise(
        id = "u243_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 西餐 时 通常 左手 拿叉 右手 拿刀",
        targetPinyin = "Chī xīcān shí tōngcháng zuǒshǒu náchā yòushǒu nádāo",
        targetTranslation = "Saat makan hidangan Barat, biasanya tangan kiri memegang garpu dan kanan pisau.",
        options = listOf(
            "Saat makan hidangan Barat, biasanya tangan kiri memegang garpu dan kanan pisau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat makan hidangan Barat, biasanya tangan kiri memegang garpu dan kanan pisau.",
        audioToSpeak = "吃西餐时通常左手拿叉右手拿刀。"
    ),
    Exercise(
        id = "u243_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "道路 两 侧 种满了 高大的 梧桐树",
        targetPinyin = "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù",
        targetTranslation = "Kedua sisi jalan ditanami penuh pohon besar yang rindang.",
        sentenceWithBlank = "Kedua ________ jalan ditanami penuh pohon besar yang rindang.",
        options = listOf("bersemangat maju", "pegawai", "sisi", "memimpin"),
        correctAnswer = "sisi",
        audioToSpeak = "道路两侧种满了高大的梧桐树。"
    ),
    Exercise(
        id = "u243_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua sisi jalan ditanami penuh pohon besar yang rindang.",
        targetHanzi = "道路 两 侧 种满了 高大的 梧桐树",
        targetPinyin = "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù",
        wordChips = listOf("侧:cè", "两:liǎng", "梧桐树:wútóngshù", "种满了:zhòngmǎnle", "高大的:gāodàde", "道路:Dàolù"),
        correctAnswer = "道路,两,侧,种满了,高大的,梧桐树",
        illustrationRes = 0,
        audioToSpeak = "道路两侧种满了高大的梧桐树。"
    ),
    Exercise(
        id = "u243_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat makan hidangan Barat, biasanya tangan kiri memegang garpu dan kanan pisau.",
        targetHanzi = "吃 西餐 时 通常 左手 拿叉 右手 拿刀",
        targetPinyin = "Chī xīcān shí tōngcháng zuǒshǒu náchā yòushǒu nádāo",
        wordChips = listOf("拿刀:nádāo", "右手:yòushǒu", "拿叉:náchā", "西餐:xīcān", "通常:tōngcháng", "时:shí", "左手:zuǒshǒu", "吃:Chī"),
        correctAnswer = "吃,西餐,时,通常,左手,拿叉,右手,拿刀",
        audioToSpeak = "吃西餐时通常左手拿叉右手拿刀。"
    )
)

val bab243Stage4Part2Exercises = listOf(
    Exercise(
        id = "u243_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叉",
        targetPinyin = "chā",
        targetTranslation = "garpu / menyilang",
        correctAnswer = "garpu / menyilang",
        audioToSpeak = "叉",
        pictureOptions = listOf(
            PictureOption("u243_s4_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u243_s4_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u243_s4_p2_p1_1", "garpu / menyilang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u243_s4_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u243_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "圈",
        targetPinyin = "quān",
        targetTranslation = "lingkaran / putaran",
        correctAnswer = "lingkaran / putaran",
        audioToSpeak = "圈",
        pictureOptions = listOf(
            PictureOption("u243_s4_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u243_s4_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u243_s4_p2_p2_1", "lingkaran / putaran", "", R.drawable.art_work_clipboard, true),
            PictureOption("u243_s4_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u243_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s4_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u243_s4_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u243_s4_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u243_s4_p2_q3_pc1_opt2", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u243_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s4_p2_q3_pc2_opt3", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s4_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u243_s4_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u243_s4_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u243_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s4_p2_q3_1", "叉", "chā", "garpu / menyilang"),
            MatchPairItem("u243_s4_p2_q3_2", "圈", "quān", "lingkaran / putaran"),
            MatchPairItem("u243_s4_p2_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s4_p2_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garpu / menyilang",
        sentenceWithBlank = "叉 (________)",
        targetHanzi = "叉",
        targetPinyin = "chā",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "叉"
    ),
    Exercise(
        id = "u243_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lingkaran / putaran",
        sentenceWithBlank = "圈 (________)",
        targetHanzi = "圈",
        targetPinyin = "quān",
        correctAnswer = "quan",
        keyboardKeys = listOf("q", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "圈"
    ),
    Exercise(
        id = "u243_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭 后 我 绕着 公园 跑了 三 圈",
        targetPinyin = "Wǎnfàn hòu wǒ ràozhe gōngyuán pǎole sān quān",
        targetTranslation = "Setelah makan malam, saya berlari mengelilingi taman tiga putaran.",
        options = listOf(
            "Setelah makan malam, saya berlari mengelilingi taman tiga putaran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan malam, saya berlari mengelilingi taman tiga putaran.",
        audioToSpeak = "晚饭后我绕着公园跑了三圈。"
    ),
    Exercise(
        id = "u243_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 重点 词语 用 红笔 圈 出来",
        targetPinyin = "Qǐng bǎ zhòngdiǎn cíyǔ yòng hóngbǐ quān chūlái",
        targetTranslation = "Tolong lingkari kosakata penting dengan pena merah.",
        options = listOf(
            "Tolong lingkari kosakata penting dengan pena merah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong lingkari kosakata penting dengan pena merah.",
        audioToSpeak = "请把重点词语用红笔圈出来。"
    ),
    Exercise(
        id = "u243_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚饭 后 我 绕着 公园 跑了 三 圈",
        targetPinyin = "Wǎnfàn hòu wǒ ràozhe gōngyuán pǎole sān quān",
        targetTranslation = "Setelah makan malam, saya berlari mengelilingi taman tiga putaran.",
        sentenceWithBlank = "Arti dari 「叉」 adalah ________.",
        options = listOf("bersemangat maju", "memimpin", "garpu", "pegawai"),
        correctAnswer = "garpu",
        audioToSpeak = "晚饭后我绕着公园跑了三圈。"
    ),
    Exercise(
        id = "u243_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan malam, saya berlari mengelilingi taman tiga putaran.",
        targetHanzi = "晚饭 后 我 绕着 公园 跑了 三 圈",
        targetPinyin = "Wǎnfàn hòu wǒ ràozhe gōngyuán pǎole sān quān",
        wordChips = listOf("我:wǒ", "晚饭:Wǎnfàn", "跑了:pǎole", "三:sān", "公园:gōngyuán", "绕着:ràozhe", "圈:quān", "后:hòu"),
        correctAnswer = "晚饭,后,我,绕着,公园,跑了,三,圈",
        illustrationRes = 0,
        audioToSpeak = "晚饭后我绕着公园跑了三圈。"
    ),
    Exercise(
        id = "u243_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong lingkari kosakata penting dengan pena merah.",
        targetHanzi = "请 把 重点 词语 用 红笔 圈 出来",
        targetPinyin = "Qǐng bǎ zhòngdiǎn cíyǔ yòng hóngbǐ quān chūlái",
        wordChips = listOf("用:yòng", "重点:zhòngdiǎn", "请:Qǐng", "词语:cíyǔ", "红笔:hóngbǐ", "把:bǎ", "出来:chūlái", "圈:quān"),
        correctAnswer = "请,把,重点,词语,用,红笔,圈,出来",
        audioToSpeak = "请把重点词语用红笔圈出来。"
    )
)
