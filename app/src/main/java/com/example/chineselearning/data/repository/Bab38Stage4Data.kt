package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab38Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (方便 -> praktis)
    Exercise(
        id = "u38_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方便",
        targetPinyin = "fāngbiàn",
        targetTranslation = "praktis",
        correctAnswer = "praktis",
        audioToSpeak = "方便",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_opt1", "praktis", "", R.drawable.art_fam_home, true),
            PictureOption("u38_s4_p1_opt2", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s4_p1_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s4_p1_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tinggal dekat stasiun MRT belanja praktis.)
    Exercise(
        id = "u38_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tinggal di dekat stasiun MRT berbelanja sangat praktis.",
        targetHanzi = "住 在 地铁站 旁边 购物 非常 方便 。",
        targetPinyin = "Zhù zài dìtiězhàn pángbiān gòuwù fēicháng fāngbiàn .",
        wordChips = listOf("住:zhù", "在:zài", "地铁站:dìtiězhàn", "旁边:pángbiān", "购物:gòuwù", "非常:fēicháng", "方便:fāngbiàn", "。:."),
        correctAnswer = "住,在,地铁站,旁边,购物,非常,方便,。",
        audioToSpeak = "住在地铁站旁边出门买东西非常方便。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Praktis & Satuan Kendaraan)
    Exercise(
        id = "u38_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p1_m1", "方便", "fāngbiàn", "praktis / mudah"),
            MatchPairItem("u38_s4_p1_m2", "辆", "liàng", "unit kendaraan"),
            MatchPairItem("u38_s4_p1_m3", "旁边", "pángbiān", "di samping"),
            MatchPairItem("u38_s4_p1_m4", "停放", "tíngfàng", "diparkir")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (praktis -> fāngbiàn)
    Exercise(
        id = "u38_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "praktis / mudah",
        sentenceWithBlank = "方便 (________)",
        targetHanzi = "方便",
        targetPinyin = "fāngbiàn",
        correctAnswer = "fangbian",
        keyboardKeys = listOf("f", "a", "n", "g", "b", "i", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "方便"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pinggir jalan terparkir satu unit mobil hitam.",
        targetHanzi = "路边 停放 着 一 辆 黑色 汽车 。",
        targetPinyin = "Lùbiān tíngfàng zhe yí liàng hēisè qìchē .",
        wordChips = listOf("路边:lùbiān", "停放:tíngfàng", "着:zhe", "一:yí", "辆:liàng", "黑色:hēisè", "汽车:qìchē", "。:."),
        correctAnswer = "路边,停放,着,一,辆,黑色,汽车,。",
        illustrationRes = 0,
        audioToSpeak = "马路边停放着一辆黑色的家用小汽车。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 辆 自行车 骑 起来 很 方便 。",
        targetPinyin = "Zhè liàng zìxíngchē qí qǐlái hěn fāngbiàn .",
        targetTranslation = "Sepeda ini dikendarai sangat praktis.",
        correctAnswer = "Zhè liàng zìxíngchē qí qǐlái hěn fāngbiàn .\n这 辆 自行车 骑 起来 很 方便 。",
        options = listOf(
            "Zhè liàng zìxíngchē qí qǐlái hěn fāngbiàn .\n这 辆 自行车 骑 起来 很 方便 。",
            "Nà liàng gōnggòngqìchē zuò qǐlái hěn shūfu .\n那 辆 公共汽车 坐 起来 很 舒服 。",
            "Zhè bù zhìnéngshǒujī yòng qǐlái hěn shùnshǒu .\n这 部 智能手机 用 起来 很 顺手 。"
        ),
        audioToSpeak = "这辆自行车骑起来很方便。"
    ),

    // 7. Soal 7: Pilihan Gambar (辆 -> satuan kendaraan)
    Exercise(
        id = "u38_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        targetTranslation = "unit kendaraan",
        correctAnswer = "unit kendaraan",
        audioToSpeak = "辆",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_opt7_1", "unit kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s4_p1_opt7_2", "bus", "", R.drawable.ic_trans_bus, false),
            PictureOption("u38_s4_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (satuan kendaraan -> liàng)
    Exercise(
        id = "u38_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit kendaraan",
        sentenceWithBlank = "辆 (________)",
        targetHanzi = "辆",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "辆"
    ),

    // 9. Soal 9: Susun Kalimat (Perusahaan baru membeli dua unit mobil.)
    Exercise(
        id = "u38_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan baru membeli dua unit mobil niaga.",
        targetHanzi = "公司 新 买 了 两 辆 商务车 。",
        targetPinyin = "Gōngsī xīn mǎi le liǎng liàng shāngwùchē .",
        wordChips = listOf("公司:gōngsī", "新:xīn", "买:mǎi", "了:le", "两:liǎng", "辆:liàng", "商务车:shāngwùchē", "。:."),
        correctAnswer = "公司,新,买,了,两,辆,商务车,。",
        audioToSpeak = "公司新买了两辆商务车。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Praktis & Satuan)
    Exercise(
        id = "u38_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p1_m10_1", "方便", "fāngbiàn", "praktis"),
            MatchPairItem("u38_s4_p1_m2", "辆", "liàng", "unit kendaraan"),
            MatchPairItem("u38_s4_p1_m3", "商务车", "shāngwùchē", "mobil niaga"),
            MatchPairItem("u38_s4_p1_m4", "购物", "gòuwù", "berbelanja")
        )
    )
)

val bab38Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (司机 -> supir / pengemudi)
    Exercise(
        id = "u38_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "司机",
        targetPinyin = "sījī",
        targetTranslation = "supir",
        correctAnswer = "supir",
        audioToSpeak = "司机",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_opt1", "supir", "", R.drawable.art_person_guru, true),
            PictureOption("u38_s4_p2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s4_p2_opt3", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pak supir taksi sangat hafal jalan.)
    Exercise(
        id = "u38_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pak supir taksi sangat akrab dengan jalanan.",
        targetHanzi = "出租车 司机 师傅 对 道路 很 熟悉 。",
        targetPinyin = "Chūzūchē sījī shīfu duì dàolù hěn shúxī .",
        wordChips = listOf("出租车:chūzūchē", "司机:sījī", "师傅:shīfu", "对:duì", "道路:dàolù", "很:hěn", "熟悉:shúxī", "。:."),
        correctAnswer = "出租车,司机,师傅,对,道路,很,熟悉,。",
        audioToSpeak = "出租车司机师傅对道路很熟悉。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Supir & Lampu Lalu Lintas)
    Exercise(
        id = "u38_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p2_m1", "司机", "sījī", "supir / pengemudi"),
            MatchPairItem("u38_s4_p2_m2", "红绿灯", "hóng-lǜdēng", "lampu lalu lintas"),
            MatchPairItem("u38_s4_p2_m3", "路口", "lùkǒu", "persimpangan"),
            MatchPairItem("u38_s4_p2_m4", "看清", "kànqīng", "melihat jelas")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (supir -> sījī)
    Exercise(
        id = "u38_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "supir / pengemudi",
        sentenceWithBlank = "司机 (________)",
        targetHanzi = "司机",
        targetPinyin = "sījī",
        correctAnswer = "siji",
        keyboardKeys = listOf("s", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "司机"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyetir lewat persimpangan harus melihat jelas lampu lalu lintas.",
        targetHanzi = "开车 过 路口 要 看清 红绿灯 。",
        targetPinyin = "Kāichē guò lùkǒu yào kànqīng hóng-lǜdēng .",
        wordChips = listOf("开车:kāichē", "过:guò", "路口:lùkǒu", "要:yào", "看清:kànqīng", "红绿灯:hóng-lǜdēng", "。:."),
        correctAnswer = "开车,过,路口,要,看清,红绿灯,。",
        illustrationRes = 0,
        audioToSpeak = "开车经过路口必须严格看清红绿灯指示。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路口 的 红绿灯 变成 红灯 了 。",
        targetPinyin = "Qiánmiàn lùkǒu de hóng-lǜdēng biànchéng hóngdēng le .",
        targetTranslation = "Lampu lalu lintas di depan persimpangan berubah jadi merah.",
        correctAnswer = "Qiánmiàn lùkǒu de hóng-lǜdēng biànchéng hóngdēng le .\n前面 路口 的 红绿灯 变成 红灯 了 。",
        options = listOf(
            "Qiánmiàn lùkǒu de hóng-lǜdēng biànchéng hóngdēng le .\n前面 路口 的 红绿灯 变成 红灯 了 。",
            "Qiánmiàn chēzhàn de zhǐshìpái biànchéng lǜdēng le .\n前面 车站 的 指示牌 变成 绿灯 了 。",
            "Qiánmiàn qiáoliáng de jǐngshìdēng shǎnshuò huángdēng le .\n前面 桥梁 的 警示灯 闪烁 黄灯 了 。"
        ),
        audioToSpeak = "前面路口的红绿灯变成红灯了。"
    ),

    // 7. Soal 7: Pilihan Gambar (红绿灯 -> lampu lalu lintas)
    Exercise(
        id = "u38_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红绿灯",
        targetPinyin = "hóng-lǜdēng",
        targetTranslation = "lampu lalu lintas",
        correctAnswer = "lampu lalu lintas",
        audioToSpeak = "红绿灯",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_opt7_1", "lampu lalu lintas", "", R.drawable.ic_pos_arrive, true),
            PictureOption("u38_s4_p2_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s4_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u38_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lampu lalin -> hóng-lǜdēng)
    Exercise(
        id = "u38_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampu lalu lintas",
        sentenceWithBlank = "红绿灯 (________)",
        targetHanzi = "红绿灯",
        targetPinyin = "hóng-lǜdēng",
        correctAnswer = "honglvdeng",
        keyboardKeys = listOf("h", "o", "n", "g", "l", "v", "d", "e", "a", "i", "u", "b"),
        audioToSpeak = "红绿灯"
    ),

    // 9. Soal 9: Susun Kalimat (Supir ingatkan penumpang pegang pegangan.)
    Exercise(
        id = "u38_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Supir mengingatkan penumpang memegang pegangan tangan.",
        targetHanzi = "司机 提醒 乘客 抓好 车 上 扶手 。",
        targetPinyin = "Sījī tíxǐng chéngkè zhuāhǎo chē shang fúshou .",
        wordChips = listOf("司机:sījī", "提醒:tíxǐng", "乘客:chéngkè", "抓好:zhuāhǎo", "车:chē", "上:shang", "扶手:fúshou", "。:."),
        correctAnswer = "司机,提醒,乘客,抓好,车,上,扶手,。",
        audioToSpeak = "司机提醒乘客抓好车上扶手。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Supir & Rambu)
    Exercise(
        id = "u38_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p2_m10_1", "司机", "sījī", "supir"),
            MatchPairItem("u38_s4_p2_m10_2", "红绿灯", "hóng-lǜdēng", "lampu lalu lintas"),
            MatchPairItem("u38_s4_p2_m3", "熟悉", "shúxī", "kenal baik"),
            MatchPairItem("u38_s4_p2_m4", "提醒", "tíxǐng", "mengingatkan")
        )
    )
)
