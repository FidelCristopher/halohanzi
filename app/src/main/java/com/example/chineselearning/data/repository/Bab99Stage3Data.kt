package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage3Part1Exercises = listOf(
    Exercise(
        id = "u99_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改",
        targetPinyin = "gǎi",
        targetTranslation = "mengubah / memperbaiki",
        correctAnswer = "mengubah / memperbaiki",
        audioToSpeak = "改",
        pictureOptions = listOf(
            PictureOption("u99_s3_p1_opt1_1", "mengubah / memperbaiki", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u99_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u99_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u99_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u99_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bangunan pabrik tua itu diubah menjadi taman kreatif yang sangat digemari anak muda.",
        targetHanzi = "这 座 老 厂房 被 改 造成 了 时尚 文创园 。",
        targetPinyin = "Zhè zuò lǎo chǎngfáng bèi gǎi zàochéng le shíshàng wénchuàngyuán .",
        wordChips = listOf("这:Zhè", "座:zuò", "老:lǎo", "厂房:chǎngfáng", "被:bèi", "改:gǎi", "造成:zàochéng", "了:le", "时尚:shíshàng", "文创园:wénchuàngyuán", "。:."),
        correctAnswer = "这,座,老,厂房,被,改,造成,了,时尚,文创园,。",
        audioToSpeak = "这座老厂房被改造成了时尚文创园。"
    ),

    Exercise(
        id = "u99_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s3_p1_m3_1", "改", "gǎi", "mengubah / merevisi"),
            MatchPairItem("u99_s3_p1_m3_2", "改变", "gǎibiàn", "berubah / mengubah"),
            MatchPairItem("u99_s3_p1_m3_3", "改造", "gǎizào", "merenovasi / merombak"),
            MatchPairItem("u99_s3_p1_m3_4", "面貌", "miànmào", "wajah / tampilan")
        )
    ),

    Exercise(
        id = "u99_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengubah / memperbaiki",
        sentenceWithBlank = "改 (________)",
        targetHanzi = "改",
        targetPinyin = "gǎi",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "n", "b", "d", "h", "s", "t"),
        audioToSpeak = "改"
    ),

    Exercise(
        id = "u99_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel pintar dan belanja daring telah mengubah cara hidup sehari-hari masyarakat modern.",
        targetHanzi = "智能 手机 和 网购 深刻 改变 了 人们 的 生活 方式 。",
        targetPinyin = "Zhìnéng shǒujī hé wǎnggòu shēnkè gǎibiàn le rénmen de shēnghuó fāngshì .",
        wordChips = listOf("智能:Zhìnéng", "手机:shǒujī", "和:hé", "网购:wǎnggòu", "深刻:shēnkè", "改变:gǎibiàn", "了:le", "人们:rénmen", "的:de", "生活:shēnghuó", "方式:fāngshì", "。:."),
        correctAnswer = "智能,手机,和,网购,深刻,改变,了,人们,的,生活,方式,。",
        illustrationRes = 0,
        audioToSpeak = "智能手机和网购深刻改变了人们的生活方式。"
    ),

    Exercise(
        id = "u99_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 适应 市场 趋势 ， 公司 决定 改 用 新 商业 模式 。",
        targetPinyin = "Wèile shìyìng shìchǎng qūshì , gōngsī juédìng gǎi yòng xīn shāngyè móshì .",
        targetTranslation = "Demi beradaptasi dengan tren pasar, perusahaan memutuskan beralih ke model bisnis baru.",
        correctAnswer = "Wèile shìyìng shìchǎng qūshì , gōngsī juédìng gǎi yòng xīn shāngyè móshì .\n为了 适应 市场 趋势 ， 公司 决定 改 用 新 商业 模式 。",
        options = listOf(
            "Wèile shìyìng shìchǎng qūshì , gōngsī juédìng gǎi yòng xīn shāngyè móshì .\n为了 适应 市场 趋势 ， 公司 决定 改 用 新 商业 模式 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "为了适应市场趋势，公司决定改用新商业模式。"
    ),

    Exercise(
        id = "u99_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改变",
        targetPinyin = "gǎibiàn",
        targetTranslation = "berubah / mengubah",
        correctAnswer = "berubah / mengubah",
        audioToSpeak = "改变",
        pictureOptions = listOf(
            PictureOption("u99_s3_p1_opt7_1", "berubah / mengubah", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u99_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u99_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u99_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u99_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah / mengubah",
        sentenceWithBlank = "改变 (________)",
        targetHanzi = "改变",
        targetPinyin = "gǎibiàn",
        correctAnswer = "gaibian",
        keyboardKeys = listOf("g", "a", "i", "b", "n", "e", "o", "u", "d", "h", "s", "t"),
        audioToSpeak = "改变"
    ),

    Exercise(
        id = "u99_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya dengan berani mengubah pola pikir lama, kita dapat menyambut peluang masa depan.",
        targetHanzi = "只有 勇于 改变 旧 观念 ， 才能 抓住 未来 机遇 。",
        targetPinyin = "Zhǐyǒu yǒngyú gǎibiàn jiù guānniàn , cáinéng zhuāzhù wèilái jīyù .",
        wordChips = listOf("只有:Zhǐyǒu", "勇于:yǒngyú", "改变:gǎibiàn", "旧:jiù", "观念:guānniàn", "，:,", "才能:cáinéng", "抓住:zhuāzhù", "未来:wèilái", "机遇:jīyù", "。:."),
        correctAnswer = "只有,勇于,改变,旧,观念,，,才能,抓住,未来,机遇,。",
        audioToSpeak = "只有勇于改变旧观念，才能抓住未来机遇。"
    ),

    Exercise(
        id = "u99_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s3_p1_m10_1", "改", "gǎi", "mengganti / merombak"),
            MatchPairItem("u99_s3_p1_m10_2", "改变", "gǎibiàn", "perubahan"),
            MatchPairItem("u99_s3_p1_m10_3", "观念", "guānniàn", "pola pikir"),
            MatchPairItem("u99_s3_p1_m10_4", "模式", "móshì", "model / pola")
        )
    )
)

val bab99Stage3Part2Exercises = listOf(
    Exercise(
        id = "u99_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各个",
        targetPinyin = "gègè",
        targetTranslation = "setiap / berbagai",
        correctAnswer = "setiap / berbagai",
        audioToSpeak = "各个",
        pictureOptions = listOf(
            PictureOption("u99_s3_p2_opt1_1", "setiap / berbagai", "", R.drawable.art_edu_classroom, true),
            PictureOption("u99_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u99_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u99_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u99_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kecerdasan buatan telah diterapkan secara luas di berbagai sektor industri saat ini.",
        targetHanzi = "人工智能 正在 广泛 应用于 社会 的 各个 行业 。",
        targetPinyin = "Réngōngzhìnéng zhèngzài guǎngfàn yìngyòngyú shèhuì de gègè hángyè .",
        wordChips = listOf("人工智能:Réngōngzhìnéng", "正在:zhèngzài", "广泛:guǎngfàn", "应用于:yìngyòngyú", "社会:shèhuì", "的:de", "各个:gègè", "行业:hángyè", "。:."),
        correctAnswer = "人工智能,正在,广泛,应用于,社会,的,各个,行业,。",
        audioToSpeak = "人工智能正在广泛应用于社会的各个行业。"
    ),

    Exercise(
        id = "u99_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s3_p2_m3_1", "各个", "gègè", "setiap / berbagai"),
            MatchPairItem("u99_s3_p2_m3_2", "更加", "gèngjiā", "semakin / lebih"),
            MatchPairItem("u99_s3_p2_m3_3", "行业", "hángyè", "sektor industri"),
            MatchPairItem("u99_s3_p2_m3_4", "便捷", "biànjié", "cepat dan praktis")
        )
    ),

    Exercise(
        id = "u99_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setiap / berbagai",
        sentenceWithBlank = "各个 (________)",
        targetHanzi = "各个",
        targetPinyin = "gègè",
        correctAnswer = "gege",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "n", "b", "d", "h", "s", "t"),
        audioToSpeak = "各个"
    ),

    Exercise(
        id = "u99_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berkat transportasi cerdas, perjalanan antarkota menjadi semakin cepat dan ramah lingkungan.",
        targetHanzi = "智慧 交通 让 城市 出行 变得 更加 高效 环保 。",
        targetPinyin = "Zhìhuì jiāotōng ràng chéngshì chūxíng biànde gèngjiā gāoxiào huánbǎo .",
        wordChips = listOf("智慧:Zhìhuì", "交通:jiāotōng", "让:ràng", "城市:chéngshì", "出行:chūxíng", "变得:biànde", "更加:gèngjiā", "高效:gāoxiào", "环保:huánbǎo", "。:."),
        correctAnswer = "智慧,交通,让,城市,出行,变得,更加,高效,环保,。",
        illustrationRes = 0,
        audioToSpeak = "智慧交通让城市出行变得更加高效环保。"
    ),

    Exercise(
        id = "u99_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "改革 开放 带来 了 社会 各个 方面 的 巨大 进步 。",
        targetPinyin = "Gǎigé kāifàng dàilái le shèhuì gègè fāngmiàn de jùdà jìnbù .",
        targetTranslation = "Reformasi dan keterbukaan membawa kemajuan besar di berbagai aspek masyarakat.",
        correctAnswer = "Gǎigé kāifàng dàilái le shèhuì gègè fāngmiàn de jùdà jìnbù .\n改革 开放 带来 了 社会 各个 方面 的 巨大 进步 。",
        options = listOf(
            "Gǎigé kāifàng dàilái le shèhuì gègè fāngmiàn de jùdà jìnbù .\n改革 开放 带来 了 社会 各个 方面 的 巨大 进步 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "改革开放带来了社会各个方面的巨大进步。"
    ),

    Exercise(
        id = "u99_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更加",
        targetPinyin = "gèngjiā",
        targetTranslation = "semakin / lebih",
        correctAnswer = "semakin / lebih",
        audioToSpeak = "更加",
        pictureOptions = listOf(
            PictureOption("u99_s3_p2_opt7_1", "semakin / lebih", "", R.drawable.art_pos_up, true),
            PictureOption("u99_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u99_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u99_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u99_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semakin / lebih",
        sentenceWithBlank = "更加 (________)",
        targetHanzi = "更加",
        targetPinyin = "gèngjiā",
        correctAnswer = "gengjia",
        keyboardKeys = listOf("g", "e", "n", "j", "i", "a", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "更加"
    ),

    Exercise(
        id = "u99_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerja sama antarnegara menjadi semakin erat di era globalisasi saat ini.",
        targetHanzi = "在全球化 背景 下 ， 各国 联系 日益 更加 紧密 。",
        targetPinyin = "Zàiquánqiúhuà bèijǐng xià , gèguó liánxì rìyì gèngjiā jǐnmì .",
        wordChips = listOf("在全球化:Zàiquánqiúhuà", "背景:bèijǐng", "下:xià", "，:,", "各国:gèguó", "联系:liánxì", "日益:rìyì", "更加:gèngjiā", "紧密:jǐnmì", "。:."),
        correctAnswer = "在全球化,背景,下,，,各国,联系,日益,更加,紧密,。",
        audioToSpeak = "在全球化背景下，各国联系日益更加紧密。"
    ),

    Exercise(
        id = "u99_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s3_p2_m10_1", "各个", "gègè", "masing-masing"),
            MatchPairItem("u99_s3_p2_m10_2", "更加", "gèngjiā", "kian / bertambah"),
            MatchPairItem("u99_s3_p2_m10_3", "日益", "rìyì", "semakin hari makin"),
            MatchPairItem("u99_s3_p2_m10_4", "进步", "jìnbù", "kemajuan")
        )
    )
)
