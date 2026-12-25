package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab43Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (网站 -> situs web)
    Exercise(
        id = "u43_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_opt1", "situs web", "", R.drawable.art_work_computer, true),
            PictureOption("u43_s1_p1_opt2", "buku", "", R.drawable.art_edu_notebook, false),
            PictureOption("u43_s1_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u43_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kamu bisa login ke website resmi sekolah.)
    Exercise(
        id = "u43_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa masuk ke website resmi sekolah kami.",
        targetHanzi = "你 能 登录 我们 学校 的 官方 网站 。",
        targetPinyin = "Nǐ néng dēnglù wǒmen xuéxiào de guānfāng wǎngzhàn .",
        wordChips = listOf("你:nǐ", "能:néng", "登录:dēnglù", "我们:wǒmen", "学校:xuéxiào", "的:de", "官方:guānfāng", "网站:wǎngzhàn", "。:."),
        correctAnswer = "你,能,登录,我们,学校,的,官方,网站,。",
        audioToSpeak = "你可以登录我们学校的官方网站查询招生简章。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Website & E-Book)
    Exercise(
        id = "u43_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p1_m1", "网站", "wǎngzhàn", "situs web / website"),
            MatchPairItem("u43_s1_p1_m2", "电子书", "diànzǐshū", "buku elektronik / e-book"),
            MatchPairItem("u43_s1_p1_m3", "官方", "guānfāng", "resmi"),
            MatchPairItem("u43_s1_p1_m4", "轻便", "qīngbiàn", "ringan praktis")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (situs web -> wǎngzhàn)
    Exercise(
        id = "u43_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situs web",
        sentenceWithBlank = "网站 (________)",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        correctAnswer = "wangzhan",
        keyboardKeys = listOf("w", "a", "n", "g", "z", "h", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "网站"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca e-book di tablet sangat ringan dan praktis.",
        targetHanzi = "看 电子书 随身 携带 起来 非常 轻便 。",
        targetPinyin = "Kàn diànzǐshū suíshēn xiédài qǐlái fēicháng qīngbiàn .",
        wordChips = listOf("看:kàn", "电子书:diànzǐshū", "随身:suíshēn", "携带:xiédài", "起来:qǐlái", "非常:fēicháng", "轻便:qīngbiàn", "。:."),
        correctAnswer = "看,电子书,随身,携带,起来,非常,轻便,。",
        illustrationRes = 0,
        audioToSpeak = "在平板电脑上看电子书携带起来非常轻便。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 网站 有 很多 汉语 学习 资料 。",
        targetPinyin = "Zhège wǎngzhàn yǒu hěnduō Hànyǔ xuéxí zīliào .",
        targetTranslation = "Website ini memiliki banyak materi belajar bahasa Mandarin.",
        correctAnswer = "Zhège wǎngzhàn yǒu hěnduō Hànyǔ xuéxí zīliào .\n这个 网站 有 很多 汉语 学习 资料 。",
        options = listOf(
            "Zhège wǎngzhàn yǒu hěnduō Hànyǔ xuéxí zīliào .\n这个 网站 有 很多 汉语 学习 资料 。",
            "Nàge píngtái yǒu hěnduō Yīngyǔ shìtīng zīyuán .\n那个 平台 有 很多 英语 视听 资源 。",
            "Zhèjiā lùntán yǒu hěnduō kēxué tǎolùn tiēwén .\n这家 论坛 有 很多 科学 讨论 贴文 。"
        ),
        audioToSpeak = "这个网站有很多汉语学习资料。"
    ),

    // 7. Soal 7: Pilihan Gambar (电子书 -> buku elektronik)
    Exercise(
        id = "u43_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "e-book",
        correctAnswer = "e-book",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s1_p1_opt7_1", "e-book", "", R.drawable.art_edu_notebook, true),
            PictureOption("u43_s1_p1_opt7_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u43_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s1_p1_opt7_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (buku elektronik -> diànzǐshū)
    Exercise(
        id = "u43_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku elektronik / e-book",
        sentenceWithBlank = "电子书 (________)",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        correctAnswer = "dianzishu",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "s", "h", "u", "e", "o", "b", "g"),
        audioToSpeak = "电子书"
    ),

    // 9. Soal 9: Susun Kalimat (Saya mengunduh e-book baru di internet.)
    Exercise(
        id = "u43_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mengunduh e-book baru di internet.",
        targetHanzi = "我 在 网上 下载 了 新 电子书 。",
        targetPinyin = "Wǒ zài wǎngshang xiàzài le xīn diànzǐshū .",
        wordChips = listOf("我:wǒ", "在:zài", "网上:wǎngshang", "下载:xiàzài", "了:le", "新:xīn", "电子书:diànzǐshū", "。:."),
        correctAnswer = "我,在,网上,下载,了,新,电子书,。",
        audioToSpeak = "我在网上下载了新电子书。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Website & E-Book)
    Exercise(
        id = "u43_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p1_m10_1", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s1_p1_m10_2", "电子书", "diànzǐshū", "e-book"),
            MatchPairItem("u43_s1_p1_m3", "下载", "xiàzài", "mengunduh"),
            MatchPairItem("u43_s1_p1_m4", "资料", "zīliào", "materi data")
        )
    )
)

val bab43Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (耳机 -> headphone)
    Exercise(
        id = "u43_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳机",
        targetPinyin = "ěrjī",
        targetTranslation = "headphone",
        correctAnswer = "headphone",
        audioToSpeak = "耳机",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_opt1", "headphone", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u43_s1_p2_opt2", "koran", "", R.drawable.art_edu_notebook, false),
            PictureOption("u43_s1_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u43_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di tempat tenang dengar lagu pakailah earphone.)
    Exercise(
        id = "u43_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di tempat tenang saat dengar lagu tolong pakai earphone.",
        targetHanzi = "在 安静 的 地方 听歌 请 戴 耳机 。",
        targetPinyin = "Zài ānjìng de dìfang tīnggē qǐng dài ěrjī .",
        wordChips = listOf("在:zài", "安静:ānjìng", "的:de", "地方:dìfang", "听歌:tīnggē", "请:qǐng", "戴:dài", "耳机:ěrjī", "。:."),
        correctAnswer = "在,安静,的,地方,听歌,请,戴,耳机,。",
        audioToSpeak = "在安静的公共场所听音乐时请自觉佩戴耳机。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Earphone & Koran)
    Exercise(
        id = "u43_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p2_m1", "耳机", "ěrjī", "earphone / headphone"),
            MatchPairItem("u43_s1_p2_m2", "报纸", "bàozhǐ", "koran / surat kabar"),
            MatchPairItem("u43_s1_p2_m3", "喝茶", "hēchá", "minum teh"),
            MatchPairItem("u43_s1_p2_m4", "戴上", "dàishang", "mengenakan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (headphone -> ěrjī)
    Exercise(
        id = "u43_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "earphone / headphone",
        sentenceWithBlank = "耳机 (________)",
        targetHanzi = "耳机",
        targetPinyin = "ěrjī",
        correctAnswer = "erji",
        keyboardKeys = listOf("e", "r", "j", "i", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "耳机"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek tiap pagi saat minum teh membaca koran.",
        targetHanzi = "爷爷 每天 早晨 喝 茶 的 时候 读 报纸 。",
        targetPinyin = "Yéye měitiān zǎochen hē chá de shíhou dú bàozhǐ .",
        wordChips = listOf("爷爷:yéye", "每天:měitiān", "早晨:zǎochen", "喝:hē", "茶:chá", "的:de", "时候:shíhou", "读:dú", "报纸:bàozhǐ", "。:."),
        correctAnswer = "爷爷,每天,早晨,喝,茶,的,时候,读,报纸,。",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天早晨喝茶的时候喜欢浏览当天的报纸。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 副 新 耳机 的 音质 非常 清楚 。",
        targetPinyin = "Zhè fù xīn ěrjī de yīnzhì fēicháng qīngchu .",
        targetTranslation = "Headphone baru ini kualitas suaranya sangat jernih.",
        correctAnswer = "Zhè fù xīn ěrjī de yīnzhì fēicháng qīngchu .\n这 副 新 耳机 的 音质 非常 清楚 。",
        options = listOf(
            "Zhè fù xīn ěrjī de yīnzhì fēicháng qīngchu .\n这 副 新 耳机 的 音质 非常 清楚 。",
            "Nà tái xīn diànnǎo de píngmù fēicháng míngliàng .\n那 台 新 电脑 的 屏幕 非常 明亮 。",
            "Zhè bù xīn shǒujī de fǎnyìng fēicháng língmǐn .\n这 部 新 手机 的 反应 非常 灵敏 。"
        ),
        audioToSpeak = "这副新耳机的音质非常清楚。"
    ),

    // 7. Soal 7: Pilihan Gambar (报纸 -> koran)
    Exercise(
        id = "u43_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        targetTranslation = "koran",
        correctAnswer = "koran",
        audioToSpeak = "报纸",
        pictureOptions = listOf(
            PictureOption("u43_s1_p2_opt7_1", "koran", "", R.drawable.art_edu_notebook, true),
            PictureOption("u43_s1_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u43_s1_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (koran -> bàozhǐ)
    Exercise(
        id = "u43_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koran",
        sentenceWithBlank = "报纸 (________)",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        correctAnswer = "baozhi",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "i", "e", "u", "d", "g", "j", "l"),
        audioToSpeak = "报纸"
    ),

    // 9. Soal 9: Susun Kalimat (Di atas meja ada koran hari ini dan teh.)
    Exercise(
        id = "u43_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada koran hari ini dan secangkir teh.",
        targetHanzi = "桌 上 放 着 今天的 报纸 和 茶 。",
        targetPinyin = "Zhuō shang fàng zhe jīntiānde bàozhǐ hé chá .",
        wordChips = listOf("桌:zhuō", "上:shang", "放:fàng", "着:zhe", "今天的:jīntiānde", "报纸:bàozhǐ", "和:hé", "茶:chá", "。:."),
        correctAnswer = "桌,上,放,着,今天的,报纸,和,茶,。",
        audioToSpeak = "桌上放着今天的报纸和茶。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Headphone & Koran)
    Exercise(
        id = "u43_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s1_p2_m10_1", "耳机", "ěrjī", "earphone"),
            MatchPairItem("u43_s1_p2_m10_2", "报纸", "bàozhǐ", "koran"),
            MatchPairItem("u43_s1_p2_m3", "音质", "yīnzhì", "kualitas suara"),
            MatchPairItem("u43_s1_p2_m4", "今天", "jīntiān", "hari ini")
        )
    )
)
