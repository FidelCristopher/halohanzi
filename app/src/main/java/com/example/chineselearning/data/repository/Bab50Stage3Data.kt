package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab50Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (刻 -> seperempat jam)
    Exercise(
        id = "u50_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刻",
        targetPinyin = "kè",
        targetTranslation = "seperempat jam",
        correctAnswer = "seperempat jam",
        audioToSpeak = "刻",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_opt1", "seperempat jam", "", R.drawable.ic_clock_half, true),
            PictureOption("u50_s3_p1_opt2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u50_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Waktu sekarang jam tujuh lewat seperempat.)
    Exercise(
        id = "u50_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu sekarang adalah jam tujuh lewat seperempat.",
        targetHanzi = "现在 的 时间 是 七 点 一 刻 。",
        targetPinyin = "Xiànzài de shíjiān shì qī diǎn yí kè .",
        wordChips = listOf("现在:Xiànzài", "的:de", "时间:shíjiān", "是:shì", "七:qī", "点:diǎn", "一:yí", "刻:kè", "。:."),
        correctAnswer = "现在,的,时间,是,七,点,一,刻,。",
        audioToSpeak = "现在腕表上的准确时间是清晨七点一刻整。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kuartal Jam & Setengah Hari)
    Exercise(
        id = "u50_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p1_m1", "刻", "kè", "seperempat jam (15 mnt)"),
            MatchPairItem("u50_s3_p1_m2", "半天", "bàntiān", "lama sekali"),
            MatchPairItem("u50_s3_p1_m3", "车站", "chēzhàn", "stasiun"),
            MatchPairItem("u50_s3_p1_m4", "等待", "děngdài", "menunggu")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (seperempat jam -> kè)
    Exercise(
        id = "u50_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperempat jam",
        sentenceWithBlank = "刻 (________)",
        targetHanzi = "刻",
        targetPinyin = "kè",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "刻"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia di stasiun cemas menunggu setengah hari lamanya.",
        targetHanzi = "他 在 车站 焦急 等 了 大半天 。",
        targetPinyin = "Tā zài chēzhàn jiāojí děng le dàbàntiān .",
        wordChips = listOf("他:Tā", "在:zài", "车站:chēzhàn", "焦急:jiāojí", "等:děng", "了:le", "大半天:dàbàntiān", "。:."),
        correctAnswer = "他,在,车站,焦急,等,了,大半天,。",
        illustrationRes = 0,
        audioToSpeak = "他在火车站出口处焦急地苦苦等了大半天，车才终于进站。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 将 在 九 点 一 刻 准时 开始 。",
        targetPinyin = "Huìyì jiāng zài jiǔ diǎn yí kè zhǔnshí kāishǐ .",
        targetTranslation = "Rapat akan tepat waktu dimulai jam 9 lewat 15.",
        correctAnswer = "Huìyì jiāng zài jiǔ diǎn yí kè zhǔnshí kāishǐ .\n会议 将 在 九 点 一 刻 准时 开始 。",
        options = listOf(
            "Huìyì jiāng zài jiǔ diǎn yí kè zhǔnshí kāishǐ .\n会议 将 在 九 点 一 刻 准时 开始 。",
            "Lièchē jiāng zài bā diǎn sān kè zhǔndiǎn jìnzhàn .\n列车 将 在 八 点 三 刻 准点 进站 。",
            "Bǐsài jiāng zài shí diǎn yí kè zhèngshì kāisài .\n比赛 将 在 十 点 一 刻 正式 开赛 。"
        ),
        audioToSpeak = "会议将在九点一刻准时开始。"
    ),

    // 7. Soal 7: Pilihan Gambar (半天 -> setengah hari / lama)
    Exercise(
        id = "u50_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "半天",
        targetPinyin = "bàntiān",
        targetTranslation = "setengah hari",
        correctAnswer = "setengah hari",
        audioToSpeak = "半天",
        pictureOptions = listOf(
            PictureOption("u50_s3_p1_opt7_1", "setengah hari", "", R.drawable.ic_story_timer, true),
            PictureOption("u50_s3_p1_opt7_2", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u50_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (setengah hari -> bàntiān)
    Exercise(
        id = "u50_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setengah hari / lama sekali",
        sentenceWithBlank = "半天 (________)",
        targetHanzi = "半天",
        targetPinyin = "bàntiān",
        correctAnswer = "bantian",
        keyboardKeys = listOf("b", "a", "n", "t", "i", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "半天"
    ),

    // 9. Soal 9: Susun Kalimat (Saya cari berkas ini setengah hari baru ketemu.)
    Exercise(
        id = "u50_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mencari materi berkas ini lama sekali setengah hari.",
        targetHanzi = "我 找 这 本 资料 找 了 半天 。",
        targetPinyin = "Wǒ zhǎo zhè běn zīliào zhǎo le bàntiān .",
        wordChips = listOf("我:Wǒ", "找:zhǎo", "这:zhè", "本:běn", "资料:zīliào", "找:zhǎo", "了:le", "半天:bàntiān", "。:."),
        correctAnswer = "我,找,这,本,资料,找,了,半天,。",
        audioToSpeak = "我找这本资料找了半天。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kuartal & Durasi)
    Exercise(
        id = "u50_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p1_m10_1", "刻", "kè", "seperempat jam"),
            MatchPairItem("u50_s3_p1_m10_2", "半天", "bàntiān", "lama sekali"),
            MatchPairItem("u50_s3_p1_m3", "准时", "zhǔnshí", "tepat waktu"),
            MatchPairItem("u50_s3_p1_m4", "资料", "zīliào", "data materi")
        )
    )
)

val bab50Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (前天 -> kemarin lusa)
    Exercise(
        id = "u50_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        targetTranslation = "kemarin lusa",
        correctAnswer = "kemarin lusa",
        audioToSpeak = "前天",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_opt1", "kemarin lusa", "", R.drawable.ic_cal_yesterday, true),
            PictureOption("u50_s3_p2_opt2", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u50_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kemarin lusa saya beli kamus ini di toko.)
    Exercise(
        id = "u50_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin lusa saya membeli kamus ini di toko buku.",
        targetHanzi = "前天 我 在 书店 买 了 这 本 词典 。",
        targetPinyin = "Qiántiān wǒ zài shūdiàn mǎi le zhè běn cídiǎn .",
        wordChips = listOf("前天:Qiántiān", "我:wǒ", "在:zài", "书店:shūdiàn", "买:mǎi", "了:le", "这:zhè", "本:běn", "词典:cídiǎn", "。:."),
        correctAnswer = "前天,我,在,书店,买,了,这,本,词典,。",
        audioToSpeak = "前天上午我在市中心新华书店买到了这本精装典籍。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemarin Lusa & Dua Tahun Lalu)
    Exercise(
        id = "u50_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p2_m1", "前天", "qiántiān", "kemarin lusa"),
            MatchPairItem("u50_s3_p2_m2", "前年", "qiánnián", "dua tahun lalu"),
            MatchPairItem("u50_s3_p2_m3_1", "泰山", "tàishān", "gunung Taishan"),
            MatchPairItem("u50_s3_p2_m4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kemarin lusa -> qiántiān)
    Exercise(
        id = "u50_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemarin lusa",
        sentenceWithBlank = "前天 (________)",
        targetHanzi = "前天",
        targetPinyin = "qiántiān",
        correctAnswer = "qiantian",
        keyboardKeys = listOf("q", "i", "a", "n", "t", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前天"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dua tahun lalu musim gugur kami sekelas naik gunung.",
        targetHanzi = "前年 秋天 我们 全体 同学 去 登山 。",
        targetPinyin = "Qiánnián qiūtiān wǒmen quántǐ tóngxué qù dēngshān .",
        wordChips = listOf("前年:Qiánnián", "秋天:qiūtiān", "我们:wǒmen", "全体:quántǐ", "同学:tóngxué", "去:qù", "登山:dēngshān", "。:."),
        correctAnswer = "前年,秋天,我们,全体,同学,去,登山,。",
        illustrationRes = 0,
        audioToSpeak = "前年秋天我们全班师生共同前往泰山开展地质研学。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 封 重要 信件 前天 已经 寄出 了 。",
        targetPinyin = "Zhè fēng zhòngyào xìnjiàn qiántiān yǐjīng jìchū le .",
        targetTranslation = "Surat penting ini kemarin lusa sudah terkirim.",
        correctAnswer = "Zhè fēng zhòngyào xìnjiàn qiántiān yǐjīng jìchū le .\n这 封 重要 信件 前天 已经 寄出 了 。",
        options = listOf(
            "Zhè fēng zhòngyào xìnjiàn qiántiān yǐjīng jìchū le .\n这 封 重要 信件 前天 已经 寄出 了 。",
            "Nà fèn hézuò xiéyì zuótiān yǐjīng qiānshǔ le .\n那 份 合作 协议 昨天 已经 签署 了 。",
            "Nà pī yánfā chéngguǒ jīnrì yǐjīng jiēxiǎo le .\n那 批 研发 成果 今日 已经 揭晓 了 。"
        ),
        audioToSpeak = "这封重要信件前天已经寄出了。"
    ),

    // 7. Soal 7: Pilihan Gambar (前年 -> dua tahun lalu)
    Exercise(
        id = "u50_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前年",
        targetPinyin = "qiánnián",
        targetTranslation = "dua tahun lalu",
        correctAnswer = "dua tahun lalu",
        audioToSpeak = "前年",
        pictureOptions = listOf(
            PictureOption("u50_s3_p2_opt7_1", "dua tahun lalu", "", R.drawable.ic_cal_year, true),
            PictureOption("u50_s3_p2_opt7_2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u50_s3_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u50_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (dua tahun lalu -> qiánnián)
    Exercise(
        id = "u50_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua tahun lalu",
        sentenceWithBlank = "前年 (________)",
        targetHanzi = "前年",
        targetPinyin = "qiánnián",
        correctAnswer = "qiannian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "前年"
    ),

    // 9. Soal 9: Susun Kalimat (Dua tahun lalu dia mulai belajar lukisan Tiongkok.)
    Exercise(
        id = "u50_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua tahun lalu dia mulai belajar lukisan tradisional Tiongkok.",
        targetHanzi = "前年 他 开始 学习 中国 传统 国画 。",
        targetPinyin = "Qiánnián tā kāishǐ xuéxí Zhōngguó chuántǒng guóhuà .",
        wordChips = listOf("前年:Qiánnián", "他:tā", "开始:kāishǐ", "学习:xuéxí", "中国:Zhōngguó", "传统:chuántǒng", "国画:guóhuà", "。:."),
        correctAnswer = "前年,他,开始,学习,中国,传统,国画,。",
        audioToSpeak = "前年他开始学习中国传统国画。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Urutan Kemarin & Tahun Lalu)
    Exercise(
        id = "u50_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s3_p2_m10_1", "前天", "qiántiān", "kemarin lusa"),
            MatchPairItem("u50_s3_p2_m10_2", "前年", "qiánnián", "dua tahun lalu"),
            MatchPairItem("u50_s3_p2_m3", "信件", "xìnjiàn", "surat pos"),
            MatchPairItem("u50_s3_p2_m4", "国画", "guóhuà", "lukisan tradisi")
        )
    )
)
