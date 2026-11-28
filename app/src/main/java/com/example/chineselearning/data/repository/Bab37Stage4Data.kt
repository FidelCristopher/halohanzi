package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab37Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (中间 -> di tengah)
    Exercise(
        id = "u37_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        targetTranslation = "di tengah",
        correctAnswer = "di tengah",
        audioToSpeak = "中间",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_opt1", "di tengah", "", R.drawable.ic_pos_in, true),
            PictureOption("u37_s4_p1_opt2", "samping", "", R.drawable.ic_pos_right, false),
            PictureOption("u37_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia duduk di tengah baris pertama.)
    Exercise(
        id = "u37_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia duduk di posisi paling tengah baris pertama.",
        targetHanzi = "他 坐 在 第 一 排 的 最 中间 。",
        targetPinyin = "Tā zuò zài dì yī pái de zuì zhōngjiān .",
        wordChips = listOf("他:tā", "坐:zuò", "在:zài", "第:dì", "一:yī", "排:pái", "的:de", "最:zuì", "中间:zhōngjiān", "。:."),
        correctAnswer = "他,坐,在,第,一,排,的,最,中间,。",
        audioToSpeak = "小明坐在第一排最中间的位置上。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tengah & Di Antara)
    Exercise(
        id = "u37_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p1_m1", "中", "zhōng", "tengah / dalam"),
            MatchPairItem("u37_s4_p1_m2", "中间", "zhōngjiān", "di tengah"),
            MatchPairItem("u37_s4_p1_m3", "第一排", "dìyī pái", "baris pertama"),
            MatchPairItem("u37_s4_p1_m4", "位置", "wèizhì", "posisi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tengah -> zhōng)
    Exercise(
        id = "u37_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah / dalam",
        sentenceWithBlank = "中 (________)",
        targetHanzi = "中",
        targetPinyin = "zhōng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "中"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perkara ini sudah ada jawaban di dalam hati.",
        targetHanzi = "这 件 事 在 大家 心 中 有 了 答案 。",
        targetPinyin = "Zhè jiàn shì zài dàjiā xīn zhōng yǒu le dá'àn .",
        wordChips = listOf("这:zhè", "件:jiàn", "事:shì", "在:zài", "大家:dàjiā", "心:xīn", "中:zhōng", "有:yǒu", "了:le", "答案:dá'àn", "。:."),
        correctAnswer = "这,件,事,在,大家,心,中,有,了,答案,。",
        illustrationRes = 0,
        audioToSpeak = "这件事情已经在大家心目中有了答案。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 站 在 教室 中间 讲课 。",
        targetPinyin = "Lǎoshī zhàn zài jiàoshì zhōngjiān jiǎngkè .",
        targetTranslation = "Guru berdiri di tengah ruang kelas mengajar.",
        correctAnswer = "Lǎoshī zhàn zài jiàoshì zhōngjiān jiǎngkè .\n老师 站 在 教室 中间 讲课 。",
        options = listOf(
            "Lǎoshī zhàn zài jiàoshì zhōngjiān jiǎngkè .\n老师 站 在 教室 中间 讲课 。",
            "Xuésheng zuò zài kèzhuō pángbiān tīngjiǎng .\n学生 坐 在 课桌 旁边 听讲 。",
            "Xiàozhǎng zǒu zài zǒuláng zhōngjiān shìchá .\n校长 走 在 走廊 中间 视察 。"
        ),
        audioToSpeak = "老师站在教室中间讲课。"
    ),

    // 7. Soal 7: Pilihan Gambar (中 -> tengah)
    Exercise(
        id = "u37_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中",
        targetPinyin = "zhōng",
        targetTranslation = "tengah",
        correctAnswer = "tengah",
        audioToSpeak = "中",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_opt7_1", "tengah", "", R.drawable.ic_pos_in, true),
            PictureOption("u37_s4_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u37_s4_p1_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u37_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (di tengah -> zhōngjiān)
    Exercise(
        id = "u37_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah / di antara",
        sentenceWithBlank = "中间 (________)",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        correctAnswer = "zhongjian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "中间"
    ),

    // 9. Soal 9: Susun Kalimat (Di antara dua gedung ada taman kecil.)
    Exercise(
        id = "u37_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di antara dua gedung ada sebuah taman bunga kecil.",
        targetHanzi = "两 栋 楼 中间 有 个 小 花园 。",
        targetPinyin = "Liǎng dòng lóu zhōngjiān yǒu gè xiǎo huāyuán .",
        wordChips = listOf("两:liǎng", "栋:dòng", "楼:lóu", "中间:zhōngjiān", "有:yǒu", "个:gè", "小:xiǎo", "花园:huāyuán", "。:."),
        correctAnswer = "两,栋,楼,中间,有,个,小,花园,。",
        audioToSpeak = "两栋楼中间有个小花园。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tengah & Di Antara)
    Exercise(
        id = "u37_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p1_m10_1", "中", "zhōng", "tengah"),
            MatchPairItem("u37_s4_p1_m10_2", "中间", "zhōngjiān", "di tengah"),
            MatchPairItem("u37_s4_p1_m3", "答案", "dá'àn", "jawaban"),
            MatchPairItem("u37_s4_p1_m4", "讲课", "jiǎngkè", "mengajar")
        )
    )
)

val bab37Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (城市 -> kota)
    Exercise(
        id = "u37_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城市",
        targetPinyin = "chéngshì",
        targetTranslation = "kota",
        correctAnswer = "kota",
        audioToSpeak = "城市",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_opt1", "kota", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s2_p2_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u37_s4_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s4_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kota modern ini berkembang pesat.)
    Exercise(
        id = "u37_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota metropolitan modern ini berkembang sangat cepat.",
        targetHanzi = "这 座 现代 城市 发展 十分 迅速 。",
        targetPinyin = "Zhè zuò xiàndài chéngshì fāzhǎn shífēn xùnsù .",
        wordChips = listOf("这:zhè", "座:zuò", "现代:xiàndài", "城市:chéngshì", "发展:fāzhǎn", "十分:shífēn", "迅速:xùnsù", "。:."),
        correctAnswer = "这,座,现代,城市,发展,十分,迅速,。",
        audioToSpeak = "近年来这座现代化的城市发展十分迅速。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kota & Kota Administratif)
    Exercise(
        id = "u37_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p2_m1", "城市", "chéngshì", "kota"),
            MatchPairItem("u37_s4_p2_m2", "市", "shì", "kota administratif"),
            MatchPairItem("u37_s4_p2_m3", "现代", "xiàndài", "modern"),
            MatchPairItem("u37_s4_p2_m4", "熟悉", "shúxī", "akrab / kenal")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kota -> chéngshì)
    Exercise(
        id = "u37_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota",
        sentenceWithBlank = "城市 (________)",
        targetHanzi = "城市",
        targetPinyin = "chéngshì",
        correctAnswer = "chengshi",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "城市"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia orang Kota Beijing, sangat kenal daerah ini.",
        targetHanzi = "他 是 北京 市 人 ， 非常 熟悉 这里 。",
        targetPinyin = "Tā shì Běijīng shì rén , fēicháng shúxī zhèlǐ .",
        wordChips = listOf("他:tā", "是:shì", "北京:Běijīng", "市:shì", "人:rén", "，:,", "非常:fēicháng", "熟悉:shúxī", "这里:zhèlǐ", "。:."),
        correctAnswer = "他,是,北京,市,人,，,非常,熟悉,这里,。",
        illustrationRes = 0,
        audioToSpeak = "他是北京市本地人，对胡同非常熟悉。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "住 在 大 城市 交通 非常 方便 。",
        targetPinyin = "Zhù zài dà chéngshì jiāotōng fēicháng fāngbiàn .",
        targetTranslation = "Tinggal di kota besar transportasinya sangat praktis.",
        correctAnswer = "Zhù zài dà chéngshì jiāotōng fēicháng fāngbiàn .\n住 在 大 城市 交通 非常 方便 。",
        options = listOf(
            "Zhù zài dà chéngshì jiāotōng fēicháng fāngbiàn .\n住 在 大 城市 交通 非常 方便 。",
            "Zhù zài xiǎo chéngzhèn huánjìng fēicháng ānjìng .\n住 在 小 城镇 环境 非常 安静 。",
            "Zhù zài xīn nóngcūn kōngqì fēicháng qīngxīn .\n住 在 新 农村 空气 非常 清新 。"
        ),
        audioToSpeak = "住在城市里交通非常方便。"
    ),

    // 7. Soal 7: Pilihan Gambar (市 -> kota administratif)
    Exercise(
        id = "u37_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市",
        targetPinyin = "shì",
        targetTranslation = "kota administratif",
        correctAnswer = "kota administratif",
        audioToSpeak = "市",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_opt7_1", "kota administratif", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s4_p2_opt7_2", "stasiun", "", R.drawable.ic_place_station, false),
            PictureOption("u37_s4_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s4_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kota -> shì)
    Exercise(
        id = "u37_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota administratif",
        sentenceWithBlank = "市 (________)",
        targetHanzi = "市",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "市"
    ),

    // 9. Soal 9: Susun Kalimat (Pemerintah kota umumkan rencana baru.)
    Exercise(
        id = "u37_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah kota mengumumkan rencana pembangunan baru.",
        targetHanzi = "市 政府 公布 了 新 的 规划 方案 。",
        targetPinyin = "Shì zhèngfǔ gōngbù le xīn de guīhuà fāng'àn .",
        wordChips = listOf("市:Shì", "政府:zhèngfǔ", "公布:gōngbù", "了:le", "新:xīn", "的:de", "规划:guīhuà", "方案:fāng'àn", "。:."),
        correctAnswer = "市,政府,公布,了,新,的,规划,方案,。",
        audioToSpeak = "市政府公布了新的规划方案。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kota & Kota Administratif)
    Exercise(
        id = "u37_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p2_m10_1", "城市", "chéngshì", "kota"),
            MatchPairItem("u37_s4_p2_m10_2", "市", "shì", "kota administratif"),
            MatchPairItem("u37_s4_p2_m3", "交通", "jiāotōng", "transportasi"),
            MatchPairItem("u37_s4_p2_m4", "发展", "fāzhǎn", "perkembangan")
        )
    )
)
