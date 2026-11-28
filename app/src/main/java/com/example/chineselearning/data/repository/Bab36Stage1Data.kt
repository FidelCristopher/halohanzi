package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab36Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (附近 -> sekitar / dekat)
    Exercise(
        id = "u36_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "sekitar / dekat",
        correctAnswer = "sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_opt1", "sekitar / dekat", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s1_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s1_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di dekat rumah ada supermarket.)
    Exercise(
        id = "u36_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dekat rumah saya ada supermarket dan apotek.",
        targetHanzi = "我 家 附近 有 超市 和 药店 。",
        targetPinyin = "Wǒ jiā fùjìn yǒu chāoshì hé yàodiàn .",
        wordChips = listOf("我:wǒ", "家:jiā", "附近:fùjìn", "有:yǒu", "超市:chāoshì", "和:hé", "药店:yàodiàn", "。:."),
        correctAnswer = "我,家,附近,有,超市,和,药店,。",
        audioToSpeak = "我家附近有一家大型超市和药店。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dekat & Kompleks)
    Exercise(
        id = "u36_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p1_m1", "附近", "fùjìn", "dekat / sekitar"),
            MatchPairItem("u36_s1_p1_m2", "小区", "xiǎoqū", "kompleks perumahan"),
            MatchPairItem("u36_s1_p1_m3", "超市", "chāoshì", "supermarket"),
            MatchPairItem("u36_s1_p1_m4", "环境", "huánjìng", "lingkungan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (dekat -> fùjìn)
    Exercise(
        id = "u36_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dekat / sekitar",
        sentenceWithBlank = "附近 (________)",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        correctAnswer = "fujin",
        keyboardKeys = listOf("f", "u", "j", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "附近"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lingkungan kompleks perumahan ini sangat baik.",
        targetHanzi = "这个 小区 的 环境 非常 好 。",
        targetPinyin = "Zhège xiǎoqū de huánjìng fēicháng hǎo .",
        wordChips = listOf("这个:zhège", "小区:xiǎoqū", "的:de", "环境:huánjìng", "非常:fēicháng", "好:hǎo", "。:."),
        correctAnswer = "这个,小区,的,环境,非常,好,。",
        illustrationRes = 0,
        audioToSpeak = "这个小区的绿化和治安都非常好。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 附近 有 一 个 美丽 的 公园 。",
        targetPinyin = "Xuéxiào fùjìn yǒu yí gè měilì de gōngyuán .",
        targetTranslation = "Di dekat sekolah ada sebuah taman yang indah.",
        correctAnswer = "Xuéxiào fùjìn yǒu yí gè měilì de gōngyuán .\n学校 附近 有 一 个 美丽 的 公园 。",
        options = listOf(
            "Xuéxiào fùjìn yǒu yí gè měilì de gōngyuán .\n学校 附近 有 一 个 美丽 的 公园 。",
            "Yīyuàn fùjìn yǒu yí gè gānjìng de yàodiàn .\n医院 附近 有 一 个 干净 的 药店 。",
            "Chēzhàn fùjìn yǒu yí gè fánhuá de shāngchǎng .\n车站 附近 有 一 个 繁华 的 商场 。"
        ),
        audioToSpeak = "学校附近有一个美丽的花园公园。"
    ),

    // 7. Soal 7: Pilihan Gambar (小区 -> kompleks perumahan)
    Exercise(
        id = "u36_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_opt7_1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s1_p1_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u36_s1_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s1_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kompleks perumahan -> xiǎoqū)
    Exercise(
        id = "u36_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kompleks perumahan",
        sentenceWithBlank = "小区 (________)",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        correctAnswer = "xiaoqu",
        keyboardKeys = listOf("x", "i", "a", "o", "q", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "小区"
    ),

    // 9. Soal 9: Susun Kalimat (Dia tinggal di kompleks baru.)
    Exercise(
        id = "u36_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tinggal di dalam sebuah kompleks baru.",
        targetHanzi = "他 住 在 一 个 新 小区 里 。",
        targetPinyin = "Tā zhù zài yí gè xīn xiǎoqū lǐ .",
        wordChips = listOf("他:tā", "住:zhù", "在:zài", "一:yí", "个:gè", "新:xīn", "小区:xiǎoqū", "里:lǐ", "。:."),
        correctAnswer = "他,住,在,一,个,新,小区,里,。",
        audioToSpeak = "他住在一个新小区里。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dekat & Kompleks)
    Exercise(
        id = "u36_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p1_m10_1", "附近", "fùjìn", "dekat / sekitar"),
            MatchPairItem("u36_s1_p1_m2", "小区", "xiǎoqū", "kompleks perumahan"),
            MatchPairItem("u36_s1_p1_m3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u36_s1_p1_m4", "美丽", "měilì", "indah / asri")
        )
    )
)

val bab36Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (楼梯 -> tangga)
    Exercise(
        id = "u36_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "楼梯",
        targetPinyin = "lóutī",
        targetTranslation = "tangga",
        correctAnswer = "tangga",
        audioToSpeak = "楼梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_opt1", "tangga", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s1_p2_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s1_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s1_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Untuk olahraga dia naik tangga.)
    Exercise(
        id = "u36_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi berolahraga badan, dia berjalan lewat tangga.",
        targetHanzi = "为了 锻炼 身体 ， 他 走 楼梯 。",
        targetPinyin = "Wèile duànliàn shēntǐ , tā zǒu lóutī .",
        wordChips = listOf("为了:wèile", "锻炼:duànliàn", "身体:shēntǐ", "，:,", "他:tā", "走:zǒu", "楼梯:lóutī", "。:."),
        correctAnswer = "为了,锻炼,身体,，,他,走,楼梯,。",
        audioToSpeak = "为了锻炼身体，他走楼梯。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tangga & Lift)
    Exercise(
        id = "u36_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p2_m1", "楼梯", "lóutī", "tangga"),
            MatchPairItem("u36_s1_p2_m2", "电梯", "diàntī", "lift / elevator"),
            MatchPairItem("u36_s1_p2_m3", "身体", "shēntǐ", "badan / tubuh"),
            MatchPairItem("u36_s1_p2_m4", "等候", "děnghòu", "menunggu")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tangga -> lóutī)
    Exercise(
        id = "u36_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangga",
        sentenceWithBlank = "楼梯 (________)",
        targetHanzi = "楼梯",
        targetPinyin = "lóutī",
        correctAnswer = "louti",
        keyboardKeys = listOf("l", "o", "u", "t", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "楼梯"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong semua orang berdiri di samping lift menunggu.",
        targetHanzi = "请 大家 站在 电梯 旁边 等候 。",
        targetPinyin = "Qǐng dàjiā zhànzài diàntī pángbiān děnghòu .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "站在:zhànzài", "电梯:diàntī", "旁边:pángbiān", "等候:děnghòu", "。:."),
        correctAnswer = "请,大家,站在,电梯,旁边,等候,。",
        illustrationRes = 0,
        audioToSpeak = "请大家站在电梯门旁边耐心等候。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电梯 坏 了 ， 我们 走 楼梯 吧 。",
        targetPinyin = "Diàntī huài le , wǒmen zǒu lóutī ba .",
        targetTranslation = "Lift rusak, ayo kita jalan lewat tangga saja.",
        correctAnswer = "Diàntī huài le , wǒmen zǒu lóutī ba .\n电梯 坏 了 ， 我们 走 楼梯 吧 。",
        options = listOf(
            "Diàntī huài le , wǒmen zǒu lóutī ba .\n电梯 坏 了 ， 我们 走 楼梯 吧 。",
            "Qìchē huài le , wǒmen zuò dìtiě ba .\n汽车 坏 了 ， 我们 坐 地铁 吧 。",
            "Ménsuǒ huài le , wǒmen jiào shīfu ba .\n门锁 坏 了 ， 我们 叫 师傅 吧 。"
        ),
        audioToSpeak = "电梯坏了，我们走楼梯吧。"
    ),

    // 7. Soal 7: Pilihan Gambar (电梯 -> lift / elevator)
    Exercise(
        id = "u36_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        targetTranslation = "lift / elevator",
        correctAnswer = "lift / elevator",
        audioToSpeak = "电梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_opt7_1", "lift / elevator", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s1_p2_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s1_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s1_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lift -> diàntī)
    Exercise(
        id = "u36_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lift / elevator",
        sentenceWithBlank = "电梯 (________)",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        correctAnswer = "dianti",
        keyboardKeys = listOf("d", "i", "a", "n", "t", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "电梯"
    ),

    // 9. Soal 9: Susun Kalimat (Lift gedung ini sangat cepat.)
    Exercise(
        id = "u36_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lift gedung ini bergerak sangat cepat.",
        targetHanzi = "这 座 楼 的 电梯 非常 快 。",
        targetPinyin = "Zhè zuò lóu de diàntī fēicháng kuài .",
        wordChips = listOf("这:zhè", "座:zuò", "楼:lóu", "的:de", "电梯:diàntī", "非常:fēicháng", "快:kuài", "。:."),
        correctAnswer = "这,座,楼,的,电梯,非常,快,。",
        audioToSpeak = "这座楼的电梯非常快。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tangga & Lift)
    Exercise(
        id = "u36_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p2_m10_1", "楼梯", "lóutī", "tangga"),
            MatchPairItem("u36_s1_p2_m10_2", "电梯", "diàntī", "lift"),
            MatchPairItem("u36_s1_p2_m3", "大楼", "dàlóu", "gedung besar"),
            MatchPairItem("u36_s1_p2_m4", "非常快", "fēicháng kuài", "sangat cepat")
        )
    )
)
