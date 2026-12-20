package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 80: Energi, Mesin & Infrastruktur Modern - STAGE 5
// =========================================================================

val bab80Stage5Part1Exercises = listOf(
    Exercise(
        id = "u80_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修",
        targetPinyin = "xiū",
        targetTranslation = "membangun / memperbaiki",
        correctAnswer = "membangun / memperbaiki",
        audioToSpeak = "修",
        pictureOptions = listOf(
            PictureOption("u80_s5_p1_opt1_1", "membangun / memperbaiki", "", R.drawable.art_work_gentleman, true),
            PictureOption("u80_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u80_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u80_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u80_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah membangun jalan raya dan jembatan baru bagi warga desa.",
        targetHanzi = "政府 为 乡村 修 了 宽阔 的 新 公路 和 桥",
        targetPinyin = "Zhèngfǔ wèi xiāngcūn xiū le kuānkuò de xīn gōnglù hé qiáo",
        wordChips = listOf("政府:Zhèngfǔ", "为:wèi", "乡村:xiāngcūn", "修:xiū", "了:le", "宽阔:kuānkuò", "的:de", "新:xīn", "公路:gōnglù", "和:hé", "桥:qiáo"),
        correctAnswer = "政府,为,乡村,修,了,宽阔,的,新,公路,和,桥",
        audioToSpeak = "政府为乡村修了宽阔的新公路和桥。"
    ),

    Exercise(
        id = "u80_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s5_p1_m3_1", "修", "xiū", "membangun / perbaiki"),
            MatchPairItem("u80_s5_p1_m3_2", "修理", "xiūlǐ", "memperbaiki / servis"),
            MatchPairItem("u80_s5_p1_m3_3", "公路", "gōnglù", "jalan raya"),
            MatchPairItem("u80_s5_p1_m3_4", "师傅", "shīfu", "teknisi / master")
        )
    ),

    Exercise(
        id = "u80_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun / memperbaiki",
        sentenceWithBlank = "修 (________)",
        targetHanzi = "修",
        targetPinyin = "xiū",
        correctAnswer = "xiu",
        keyboardKeys = listOf("x", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "修"
    ),

    Exercise(
        id = "u80_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mesin yang rusak itu sudah diperbaiki tuntas oleh teknisi ahli.",
        targetHanzi = "那台 故障 机器 已经 被 师傅 修理 好 了",
        targetPinyin = "Nàtái gùzhàng jīqì yǐjīng bèi shīfu xiūlǐ hǎo le",
        wordChips = listOf("那台:Nàtái", "故障:gùzhàng", "机器:jīqì", "已经:yǐjīng", "被:bèi", "师傅:shīfu", "修理:xiūlǐ", "好:hǎo", "了:le"),
        correctAnswer = "那台,故障,机器,已经,被,师傅,修理,好,了",
        illustrationRes = 0,
        audioToSpeak = "那台故障机器已经被师傅修理好了。"
    ),

    Exercise(
        id = "u80_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校门口 的 路灯 正在 由 电工 师傅 修理 。",
        targetPinyin = "Xiàoménkǒu de lùdēng zhèngzài yóu diàngōng shīfu xiūlǐ .",
        targetTranslation = "Lampu jalan di depan kampus sedang diperbaiki oleh petugas listrik.",
        correctAnswer = "Xiàoménkǒu de lùdēng zhèngzài yóu diàngōng shīfu xiūlǐ .\n校门口 的 路灯 正在 由 电工 师傅 修理 。",
        options = listOf(
            "Xiàoménkǒu de lùdēng zhèngzài yóu diàngōng shīfu xiūlǐ .\n校门口 的 路灯 正在 由 电工 师傅 修理 。",
            "Cāochǎngshang de xuésheng zhèngzài gēnzhe tǐyù jiàoliàn pǎobù .\n操场上 的 学生 正在 跟着 体育 教练 跑步 。",
            "Bówùguǎn de zhǎntīng zhèngzài zhǎnchū gǔdài qīngtóng qìmǐn .\n博物馆 的 展厅 正在 展出 古代 青铜 器皿 。"
        ),
        audioToSpeak = "校门口的路灯正在由电工师傅修理。"
    ),

    Exercise(
        id = "u80_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修理",
        targetPinyin = "xiūlǐ",
        targetTranslation = "memperbaiki / servis",
        correctAnswer = "memperbaiki / servis",
        audioToSpeak = "修理",
        pictureOptions = listOf(
            PictureOption("u80_s5_p1_opt7_1", "memperbaiki / servis", "", R.drawable.art_work_office, true),
            PictureOption("u80_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u80_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u80_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbaiki / servis",
        sentenceWithBlank = "修理 (________)",
        targetHanzi = "修理",
        targetPinyin = "xiūlǐ",
        correctAnswer = "xiuli",
        keyboardKeys = listOf("x", "i", "u", "l", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "修理"
    ),

    Exercise(
        id = "u80_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalur rel kereta cepat yang baru dibangun memendekkan waktu tempuh.",
        targetHanzi = "新 修 的 高铁 线路 缩短 了 两地 车程",
        targetPinyin = "Xīn xiū de gāotiě xiànlù suōduǎn le liǎngdì chēchéng",
        wordChips = listOf("新:Xīn", "修:xiū", "的:de", "高铁:gāotiě", "线路:xiànlù", "缩短:suōduǎn", "了:le", "两地:liǎngdì", "车程:chēchéng"),
        correctAnswer = "新,修,的,高铁,线路,缩短,了,两地,车程",
        audioToSpeak = "新修的高铁线路缩短了两地车程。"
    ),

    Exercise(
        id = "u80_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s5_p1_m10_1", "修", "xiū", "membangun / perbaiki"),
            MatchPairItem("u80_s5_p1_m10_2", "修理", "xiūlǐ", "memperbaiki / servis"),
            MatchPairItem("u80_s5_p1_m10_3", "故障", "gùzhàng", "gangguan / rusak"),
            MatchPairItem("u80_s5_p1_m10_4", "缩短", "suōduǎn", "memperpendek")
        )
    )
)

val bab80Stage5Part2Exercises = listOf(
    Exercise(
        id = "u80_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愉快",
        targetPinyin = "yúkuài",
        targetTranslation = "gembira / menyenangkan",
        correctAnswer = "gembira / menyenangkan",
        audioToSpeak = "愉快",
        pictureOptions = listOf(
            PictureOption("u80_s5_p2_opt1_1", "gembira / menyenangkan", "", R.drawable.art_med_healthy, true),
            PictureOption("u80_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u80_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u80_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerja sama proyek energi bersih antara kedua tim berjalan menyenangkan.",
        targetHanzi = "两个 团队 之间 的 项目 合作 十分 愉快",
        targetPinyin = "Liǎngge tuánduì zhījiān de xiàngmù hézuò shífēn yúkuài",
        wordChips = listOf("两个:Liǎngge", "团队:tuánduì", "之间:zhījiān", "的:de", "项目:xiàngmù", "合作:hézuò", "十分:shífēn", "愉快:yúkuài"),
        correctAnswer = "两个,团队,之间,的,项目,合作,十分,愉快",
        audioToSpeak = "两个团队之间的项目合作十分愉快。"
    ),

    Exercise(
        id = "u80_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s5_p2_m3_1", "愉快", "yúkuài", "gembira / menyenangkan"),
            MatchPairItem("u80_s5_p2_m3_2", "之间", "zhījiān", "di antara"),
            MatchPairItem("u80_s5_p2_m3_3", "信任", "xìnrèn", "kepercayaan"),
            MatchPairItem("u80_s5_p2_m3_4", "桥梁", "qiáoliáng", "jembatan penghubung")
        )
    ),

    Exercise(
        id = "u80_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gembira / menyenangkan",
        sentenceWithBlank = "愉快 (________)",
        targetHanzi = "愉快",
        targetPinyin = "yúkuài",
        correctAnswer = "yukuai",
        keyboardKeys = listOf("y", "u", "k", "a", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "愉快"
    ),

    Exercise(
        id = "u80_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta cepat menghubungkan perjalanan antarkota menjadi makin dekat dan cepat.",
        targetHanzi = "高铁 让 两座 城市 之间 的 距离 变近 了",
        targetPinyin = "Gāotiě ràng liǎngzuò chéngshì zhījiān de jùlí biànjìn le",
        wordChips = listOf("高铁:Gāotiě", "让:ràng", "两座:liǎngzuò", "城市:chéngshì", "之间:zhījiān", "的:de", "距离:jùlí", "变近:biànjìn", "了:le"),
        correctAnswer = "高铁,让,两座,城市,之间,的,距离,变近,了",
        illustrationRes = 0,
        audioToSpeak = "高铁让两座城市之间的距离变近了。"
    ),

    Exercise(
        id = "u80_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 旅途 愉快 ， 一切 顺利 平安 归来 ！",
        targetPinyin = "Zhù nǐ lǚtú yúkuài , yíqiè shùnlì píng'ān guīlái !",
        targetTranslation = "Semoga perjalanan dinasmu menyenangkan dan pekerjaan lancar sampai kembali!",
        correctAnswer = "Zhù nǐ lǚtú yúkuài , yíqiè shùnlì píng'ān guīlái !\n祝 你 旅途 愉快 ， 一切 顺利 平安 归来 ！",
        options = listOf(
            "Zhù nǐ lǚtú yúkuài , yíqiè shùnlì píng'ān guīlái !\n祝 你 旅途 愉快 ， 一切 顺利 平安 归来 ！",
            "Qǐng bǎ fángjiān dēngguāng guānhǎo , yǎngchéng jiéyuē hǎo xíguàn !\n请 把 房间 灯光 关好 ， 养成 节约 好 习惯 ！",
            "Jìde míngtiān dàishàng zhèngjiàn , zhǔnshí cānjiā zīgé kǎoshì !\n记得 明天 带上 证件 ， 准时 参加 资格 考试 ！"
        ),
        audioToSpeak = "祝你旅途愉快，一切顺利平安归来！"
    ),

    Exercise(
        id = "u80_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之间",
        targetPinyin = "zhījiān",
        targetTranslation = "di antara",
        correctAnswer = "di antara",
        audioToSpeak = "之间",
        pictureOptions = listOf(
            PictureOption("u80_s5_p2_opt7_1", "di antara", "", R.drawable.art_two_friends, true),
            PictureOption("u80_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u80_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u80_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u80_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di antara",
        sentenceWithBlank = "之间 (________)",
        targetHanzi = "之间",
        targetPinyin = "zhījiān",
        correctAnswer = "zhijian",
        keyboardKeys = listOf("z", "h", "i", "j", "a", "n", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "之间"
    ),

    Exercise(
        id = "u80_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rekan kerja saling memahami membangun kepercayaan di antara seluruh anggota.",
        targetHanzi = "同事 之间 互相 理解 建立 了 深厚 信任",
        targetPinyin = "Tóngshì zhījiān hùxiāng lǐjiě jiànlì le shēnhòu xìnrèn",
        wordChips = listOf("同事:Tóngshì", "之间:zhījiān", "互相:hùxiāng", "理解:lǐjiě", "建立:jiànlì", "了:le", "深厚:shēnhòu", "信任:xìnrèn"),
        correctAnswer = "同事,之间,互相,理解,建立,了,深厚,信任",
        audioToSpeak = "同事之间互相理解，建立了深厚信任。"
    ),

    Exercise(
        id = "u80_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s5_p2_m10_1", "修", "xiū", "membangun / perbaiki"),
            MatchPairItem("u80_s5_p2_m10_2", "修理", "xiūlǐ", "memperbaiki"),
            MatchPairItem("u80_s5_p2_m10_3", "愉快", "yúkuài", "menyenangkan"),
            MatchPairItem("u80_s5_p2_m10_4", "之间", "zhījiān", "di antara")
        )
    )
)
