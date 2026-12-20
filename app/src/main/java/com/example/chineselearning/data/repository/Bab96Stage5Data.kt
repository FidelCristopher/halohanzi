package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage5Part1Exercises = listOf(
    Exercise(
        id = "u96_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正好",
        targetPinyin = "zhènghǎo",
        targetTranslation = "kebetulan / tepat sekali",
        correctAnswer = "kebetulan / tepat sekali",
        audioToSpeak = "正好",
        pictureOptions = listOf(
            PictureOption("u96_s5_p1_opt1_1", "kebetulan / tepat sekali", "", R.drawable.art_time_clock, true),
            PictureOption("u96_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u96_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u96_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u96_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebetulan hari ini adalah Hari Konstitusi Nasional, sekolah mengadakan pameran edukasi hukum.",
        targetHanzi = "今天 正好 是 宪法日 ， 学校 举办 法治 宣传 展 。",
        targetPinyin = "Jīntiān zhènghǎo shì xiànfǎrì , xuéxiào jǔbàn fǎzhì xuānchuán zhǎn .",
        wordChips = listOf("今天:Jīntiān", "正好:zhènghǎo", "是:shì", "宪法日:xiànfǎrì", "，:,", "学校:xuéxiào", "举办:jǔbàn", "法治:fǎzhì", "宣传:xuānchuán", "展:zhǎn", "。:."),
        correctAnswer = "今天,正好,是,宪法日,，,学校,举办,法治,宣传,展,。",
        audioToSpeak = "今天正好是宪法日，学校举办法治宣传展。"
    ),

    Exercise(
        id = "u96_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s5_p1_m3_1", "正好", "zhènghǎo", "tepat / kebetulan"),
            MatchPairItem("u96_s5_p1_m3_2", "正确", "zhèngquè", "benar / tepat"),
            MatchPairItem("u96_s5_p1_m3_3", "宪法", "xiànfǎ", "konstitusi / UUD"),
            MatchPairItem("u96_s5_p1_m3_4", "维护", "wéihù", "menjaga / membela")
        )
    ),

    Exercise(
        id = "u96_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebetulan / tepat sekali",
        sentenceWithBlank = "正好 (________)",
        targetHanzi = "正好",
        targetPinyin = "zhènghǎo",
        correctAnswer = "zhenghao",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "o", "i", "u", "b", "d", "s"),
        audioToSpeak = "正好"
    ),

    Exercise(
        id = "u96_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap warga harus menggunakan cara yang benar dan sah untuk membela haknya.",
        targetHanzi = "公民 应当 采取 正确 合法 的 途径 维护 权利 。",
        targetPinyin = "Gōngmín yīngdāng cǎiqǔ zhèngquè héfǎ de tújìng wéihù quánlì .",
        wordChips = listOf("公民:Gōngmín", "应当:yīngdāng", "采取:cǎiqǔ", "正确:zhèngquè", "合法:héfǎ", "的:de", "途径:tújìng", "维护:wéihù", "权利:quánlì", "。:."),
        correctAnswer = "公民,应当,采取,正确,合法,的,途径,维护,权利,。",
        illustrationRes = 0,
        audioToSpeak = "公民应当采取正确合法的途径维护权利。"
    ),

    Exercise(
        id = "u96_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 来 得 正好 ， 律师 刚刚 开始 解答 合同 问题 。",
        targetPinyin = "Nǐ lái de zhènghǎo , lǜshī gānggāng kāishǐ jiědá hétong wèntí .",
        targetTranslation = "Kamu datang tepat waktu, pengacara baru saja mulai menjawab pertanyaan kontrak.",
        correctAnswer = "Nǐ lái de zhènghǎo , lǜshī gānggāng kāishǐ jiědá hétong wèntí .\n你 来 得 正好 ， 律师 刚刚 开始 解答 合同 问题 。",
        options = listOf(
            "Nǐ lái de zhènghǎo , lǜshī gānggāng kāishǐ jiědá hétong wèntí .\n你 来 得 正好 ， 律师 刚刚 开始 解答 合同 问题 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "你来得正好，律师刚刚开始解答合同问题。"
    ),

    Exercise(
        id = "u96_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正确",
        targetPinyin = "zhèngquè",
        targetTranslation = "benar / tepat",
        correctAnswer = "benar / tepat",
        audioToSpeak = "正确",
        pictureOptions = listOf(
            PictureOption("u96_s5_p1_opt7_1", "benar / tepat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u96_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u96_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u96_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u96_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benar / tepat",
        sentenceWithBlank = "正确 (________)",
        targetHanzi = "正确",
        targetPinyin = "zhèngquè",
        correctAnswer = "zhengque",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "正确"
    ),

    Exercise(
        id = "u96_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap isi seluruh formulir pendaftaran dengan informasi yang benar dan akurat.",
        targetHanzi = "请 大家 正确 填写 申请表 上 的 个人 信息 。",
        targetPinyin = "Qǐng dàjiā zhèngquè tiánxiě shēnqǐngbiǎo shàng de gèrén xìnxī .",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "正确:zhèngquè", "填写:tiánxiě", "申请表:shēnqǐngbiǎo", "上:shàng", "的:de", "个人:gèrén", "信息:xìnxī", "。:."),
        correctAnswer = "请,大家,正确,填写,申请表,上,的,个人,信息,。",
        audioToSpeak = "请大家正确填写申请表上的个人信息。"
    ),

    Exercise(
        id = "u96_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s5_p1_m10_1", "正好", "zhènghǎo", "pas pada waktunya"),
            MatchPairItem("u96_s5_p1_m10_2", "正确", "zhèngquè", "akurat / benar"),
            MatchPairItem("u96_s5_p1_m10_3", "律师", "lǜshī", "pengacara"),
            MatchPairItem("u96_s5_p1_m10_4", "途径", "tújìng", "jalur / cara")
        )
    )
)

val bab96Stage5Part2Exercises = listOf(
    Exercise(
        id = "u96_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正式",
        targetPinyin = "zhèngshì",
        targetTranslation = "resmi / formal",
        correctAnswer = "resmi / formal",
        audioToSpeak = "正式",
        pictureOptions = listOf(
            PictureOption("u96_s5_p2_opt1_1", "resmi / formal", "", R.drawable.art_work_gentleman, true),
            PictureOption("u96_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u96_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u96_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u96_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Peraturan keselamatan lalu lintas yang baru akan resmi berlaku mulai bulan depan.",
        targetHanzi = "新 的 交通 安全 法规 将 于 下月 正式 实施 。",
        targetPinyin = "Xīn de jiāotōng ānquán fǎguī jiāng yú xiàyuè zhèngshì shíshī .",
        wordChips = listOf("新:Xīn", "的:de", "交通:jiāotōng", "安全:ānquán", "法规:fǎguī", "将:jiāng", "于:yú", "下月:xiàyuè", "正式:zhèngshì", "实施:shíshī", "。:."),
        correctAnswer = "新,的,交通,安全,法规,将,于,下月,正式,实施,。",
        audioToSpeak = "新的交通安全法规将于下月正式实施。"
    ),

    Exercise(
        id = "u96_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s5_p2_m3_1", "正式", "zhèngshì", "resmi / formal"),
            MatchPairItem("u96_s5_p2_m3_2", "左右", "zuǒyòu", "sekitar / kiri-kanan"),
            MatchPairItem("u96_s5_p2_m3_3", "实施", "shíshī", "diberlakukan"),
            MatchPairItem("u96_s5_p2_m3_4", "通知", "tōngzhī", "pemberitahuan")
        )
    ),

    Exercise(
        id = "u96_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "resmi / formal",
        sentenceWithBlank = "正式 (________)",
        targetHanzi = "正式",
        targetPinyin = "zhèngshì",
        correctAnswer = "zhengshi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "s", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "正式"
    ),

    Exercise(
        id = "u96_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyeberang jalan, pejalan kaki harus memperhatikan kendaraan dari kiri dan kanan.",
        targetHanzi = "过 马路 时 必须 注意 观察 左右 来往 车辆 。",
        targetPinyin = "Guò mǎlù shí bìxū zhùyì guānchá zuǒyòu láiwǎng chēliàng .",
        wordChips = listOf("过:Guò", "马路:mǎlù", "时:shí", "必须:bìxū", "注意:zhùyì", "观察:guānchá", "左右:zuǒyòu", "来往:láiwǎng", "车辆:chēliàng", "。:."),
        correctAnswer = "过,马路,时,必须,注意,观察,左右,来往,车辆,。",
        illustrationRes = 0,
        audioToSpeak = "过马路时必须注意观察左右来往车辆。"
    ),

    Exercise(
        id = "u96_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "所有 正式 通知 都 会 在 政府 官网 公开 发布 。",
        targetPinyin = "Suǒyǒu zhèngshì tōngzhī dōu huì zài zhèngfǔ guānwǎng gōngkāi fābù .",
        targetTranslation = "Seluruh pemberitahuan resmi akan diumumkan secara terbuka di situs pemerintah.",
        correctAnswer = "Suǒyǒu zhèngshì tōngzhī dōu huì zài zhèngfǔ guānwǎng gōngkāi fābù .\n所有 正式 通知 都 会 在 政府 官网 公开 发布 。",
        options = listOf(
            "Suǒyǒu zhèngshì tōngzhī dōu huì zài zhèngfǔ guānwǎng gōngkāi fābù .\n所有 正式 通知 都 会 在 政府 官网 公开 发布 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "所有正式通知都会在政府官网公开发布。"
    ),

    Exercise(
        id = "u96_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左右",
        targetPinyin = "zuǒyòu",
        targetTranslation = "sekitar / kiri-kanan",
        correctAnswer = "sekitar / kiri-kanan",
        audioToSpeak = "左右",
        pictureOptions = listOf(
            PictureOption("u96_s5_p2_opt7_1", "sekitar / kiri-kanan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u96_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u96_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u96_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u96_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekitar / kiri-kanan",
        sentenceWithBlank = "左右 (________)",
        targetHanzi = "左右",
        targetPinyin = "zuǒyòu",
        correctAnswer = "zuoyou",
        keyboardKeys = listOf("z", "u", "o", "y", "a", "e", "i", "n", "g", "b", "d", "s"),
        audioToSpeak = "左右"
    ),

    Exercise(
        id = "u96_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengurusan dokumen izin usaha ini memakan waktu sekitar lima hari kerja.",
        targetHanzi = "办理 这 项 许可证 大约 需要 五 天 左右 。",
        targetPinyin = "Bànlǐ zhè xiàng xǔkězhèng dàyuē xūyào wǔ tiān zuǒyòu .",
        wordChips = listOf("办理:Bànlǐ", "这:zhè", "项:xiàng", "许可证:xǔkězhèng", "大约:dàyuē", "需要:xūyào", "五:wǔ", "天:tiān", "左右:zuǒyòu", "。:."),
        correctAnswer = "办理,这,项,许可证,大约,需要,五,天,左右,。",
        audioToSpeak = "办理这项许可证大约需要五天左右。"
    ),

    Exercise(
        id = "u96_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s5_p2_m10_1", "正式", "zhèngshì", "sah / formal"),
            MatchPairItem("u96_s5_p2_m10_2", "左右", "zuǒyòu", "kurang lebih / kiri-kanan"),
            MatchPairItem("u96_s5_p2_m10_3", "许可证", "xǔkězhèng", "surat izin"),
            MatchPairItem("u96_s5_p2_m10_4", "公开", "gōngkāi", "terbuka / publik")
        )
    )
)
