package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage4Part1Exercises = listOf(
    Exercise(
        id = "u159_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未来",
        targetPinyin = "wèilái",
        targetTranslation = "masa depan",
        correctAnswer = "masa depan",
        audioToSpeak = "未来",
        pictureOptions = listOf(
            PictureOption("u159_s4_p1_opt1_1", "masa depan", "", R.drawable.art_gram_future, true),
            PictureOption("u159_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u159_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u159_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u159_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "限制",
        targetPinyin = "xiànzhì",
        targetTranslation = "membatasi / batasan",
        correctAnswer = "membatasi / batasan",
        audioToSpeak = "限制",
        pictureOptions = listOf(
            PictureOption("u159_s4_p1_opt2_1", "membatasi / batasan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u159_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u159_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u159_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u159_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s4_p1_m3_1", "未来", "wèilái", "masa depan"),
            MatchPairItem("u159_s4_p1_m3_2", "限制", "xiànzhì", "membatasi / batasan"),
            MatchPairItem("u159_s4_p1_m3_3", "优质", "yōuzhì", "bermutu tinggi"),
            MatchPairItem("u159_s4_p1_m3_4", "造", "zào", "membuat / membangun")
        )
    ),

    Exercise(
        id = "u159_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa depan",
        sentenceWithBlank = "未来 (________)",
        targetHanzi = "未来",
        targetPinyin = "wèilái",
        correctAnswer = "weilai",
        keyboardKeys = listOf("w", "e", "i", "l", "a", "x", "n", "z", "h", "y", "o", "u"),
        audioToSpeak = "未来"
    ),

    Exercise(
        id = "u159_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membatasi / batasan",
        sentenceWithBlank = "限制 (________)",
        targetHanzi = "限制",
        targetPinyin = "xiànzhì",
        correctAnswer = "xianzhi",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "h", "w", "e", "l", "y", "o", "u"),
        audioToSpeak = "限制"
    ),

    Exercise(
        id = "u159_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 对 这 项 新 技术 的 未来 前景 充满 信心 。",
        targetPinyin = "Dàjiā duì zhè xiàng xīn jìshù de wèilái qiánjǐng chōngmǎn xìnxīn .",
        targetTranslation = "Semua orang penuh keyakinan terhadap prospek masa depan teknologi baru ini.",
        correctAnswer = "Dàjiā duì zhè xiàng xīn jìshù de wèilái qiánjǐng chōngmǎn xìnxīn .\n大家 对 这 项 新 技术 的 未来 前景 充满 信心 。",
        options = listOf(
            "Dàjiā duì zhè xiàng xīn jìshù de wèilái qiánjǐng chōngmǎn xìnxīn .\n大家 对 这 项 新 技术 的 未来 前景 充满 信心 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "大家对这项新技术的未来前景充满信心。"
    ),

    Exercise(
        id = "u159_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在线 学习 打破 了 时间 和 空间 的 限制 。",
        targetPinyin = "Zàixiàn xuéxí dǎpò le shíjiān hé kōngjiān de xiànzhì .",
        targetTranslation = "Belajar daring mendobrak batasan waktu dan ruang.",
        correctAnswer = "Zàixiàn xuéxí dǎpò le shíjiān hé kōngjiān de xiànzhì .\n在线 学习 打破 了 时间 和 空间 的 限制 。",
        options = listOf(
            "Zàixiàn xuéxí dǎpò le shíjiān hé kōngjiān de xiànzhì .\n在线 学习 打破 了 时间 和 空间 的 限制 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "在线学习打破了时间和空间的限制。"
    ),

    Exercise(
        id = "u159_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam lima tahun ke depan, energi bersih akan semakin populer.",
        targetHanzi = "未来 五 年 清洁 能源 将 更加 普及 。",
        targetPinyin = "Wèilái wǔ nián qīngjié néngyuán jiāng gèngjiā pǔjí .",
        wordChips = listOf("未来:Wèilái", "五:wǔ", "年:nián", "清洁:qīngjié", "能源:néngyuán", "将:jiāng", "更加:gèngjiā", "普及:pǔjí", "。:."),
        correctAnswer = "未来,五,年,清洁,能源,将,更加,普及,。",
        illustrationRes = 0,
        audioToSpeak = "未来五年清洁能源将更加普及。"
    ),

    Exercise(
        id = "u159_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan merancang strategi pembangunan jangka panjang demi masa depan cerah.",
        targetHanzi = "我们 正在 为 企业 未来 发展 制定 蓝图 。",
        targetPinyin = "Wǒmen zhèngzài wèi qǐyè wèilái fāzhǎn zhìdìng lántú .",
        wordChips = listOf("我们:Wǒmen", "正在:zhèngzài", "为:wèi", "企业:qǐyè", "未来:wèilái", "发展:fāzhǎn", "制定:zhìdìng", "蓝图:lántú", "。:."),
        correctAnswer = "我们,正在,为,企业,未来,发展,制定,蓝图,。",
        audioToSpeak = "我们正在为企业未来发展制定蓝图。"
    ),

    Exercise(
        id = "u159_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi keselamatan lalu lintas, jalan ini membatasi kecepatan kendaraan.",
        targetHanzi = "为了 安全 ， 这 条 路 限制 车辆 速度 。",
        targetPinyin = "Wèile ānquán , zhè tiáo lù xiànzhì chēliàng sùdù .",
        wordChips = listOf("为了:Wèile", "安全:ānquán", "，:,", "这:zhè", "条:tiáo", "路:lù", "限制:xiànzhì", "车辆:chēliàng", "速度:sùdù", "。:."),
        correctAnswer = "为了,安全,，,这,条,路,限制,车辆,速度,。",
        audioToSpeak = "为了安全，这条路限制车辆速度。"
    )
)

val bab159Stage4Part2Exercises = listOf(
    Exercise(
        id = "u159_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优质",
        targetPinyin = "yōuzhì",
        targetTranslation = "bermutu tinggi",
        correctAnswer = "bermutu tinggi",
        audioToSpeak = "优质",
        pictureOptions = listOf(
            PictureOption("u159_s4_p2_opt1_1", "bermutu tinggi", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u159_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u159_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u159_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u159_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造",
        targetPinyin = "zào",
        targetTranslation = "membuat / membangun",
        correctAnswer = "membuat / membangun",
        audioToSpeak = "造",
        pictureOptions = listOf(
            PictureOption("u159_s4_p2_opt2_1", "membuat / membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u159_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u159_s4_p2_opt2_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u159_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u159_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s4_p2_m3_1", "优质", "yōuzhì", "bermutu tinggi"),
            MatchPairItem("u159_s4_p2_m3_2", "造", "zào", "membuat / membangun"),
            MatchPairItem("u159_s4_p2_m3_3", "未来", "wèilái", "masa depan"),
            MatchPairItem("u159_s4_p2_m3_4", "限制", "xiànzhì", "membatasi / batasan")
        )
    ),

    Exercise(
        id = "u159_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermutu tinggi",
        sentenceWithBlank = "优质 (________)",
        targetHanzi = "优质",
        targetPinyin = "yōuzhì",
        correctAnswer = "youzhi",
        keyboardKeys = listOf("y", "o", "u", "z", "h", "i", "a", "w", "e", "l", "x", "n"),
        audioToSpeak = "优质"
    ),

    Exercise(
        id = "u159_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat / membangun",
        sentenceWithBlank = "造 (________)",
        targetHanzi = "造",
        targetPinyin = "zào",
        correctAnswer = "zao",
        keyboardKeys = listOf("z", "a", "o", "y", "u", "h", "i", "w", "e", "l", "x", "n"),
        audioToSpeak = "造"
    ),

    Exercise(
        id = "u159_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 品牌 坚持 选用 优质 原料 生产 每 一 件 商品 。",
        targetPinyin = "Zhè jiā pǐnpái jiānchí xuǎnyòng yōuzhì yuánliào shēngchǎn měi yí jiàn shāngpǐn .",
        targetTranslation = "Merek ini teguh memilih bahan baku bermutu tinggi untuk memproduksi setiap barang.",
        correctAnswer = "Zhè jiā pǐnpái jiānchí xuǎnyòng yōuzhì yuánliào shēngchǎn měi yí jiàn shāngpǐn .\n这 家 品牌 坚持 选用 优质 原料 生产 每 一 件 商品 。",
        options = listOf(
            "Zhè jiā pǐnpái jiānchí xuǎnyòng yōuzhì yuánliào shēngchǎn měi yí jiàn shāngpǐn .\n这 家 品牌 坚持 选用 优质 原料 生产 每 一 件 商品 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "这家品牌坚持选用优质原料生产每一件商品。"
    ),

    Exercise(
        id = "u159_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工程师 们 在 河 上 造 了 一 座 现代化 大桥 。",
        targetPinyin = "Gōngchéngshī men zài hé shàng zào le yí zuò xiàndàihuà dàqiáo .",
        targetTranslation = "Para insinyur membangun sebuah jembatan besar modern di atas sungai.",
        correctAnswer = "Gōngchéngshī men zài hé shàng zào le yí zuò xiàndàihuà dàqiáo .\n工程师 们 在 河 上 造 了 一 座 现代化 大桥 。",
        options = listOf(
            "Gōngchéngshī men zài hé shàng zào le yí zuò xiàndàihuà dàqiáo .\n工程师 们 在 河 上 造 了 一 座 现代化 大桥 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "工程师们在河上造了一座现代化大桥。"
    ),

    Exercise(
        id = "u159_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Layanan bermutu tinggi membuat pelanggan terus kembali menggunakan produk kami.",
        targetHanzi = "优质 的 服务 赢得 了 客户 的 好评 。",
        targetPinyin = "Yōuzhì de fúwù yíngdé le kèhù de hǎopíng .",
        wordChips = listOf("优质:Yōuzhì", "的:de", "服务:fúwù", "赢得:yíngdé", "了:le", "客户:kèhù", "的:de", "好评:hǎopíng", "。:."),
        correctAnswer = "优质,的,服务,赢得,了,客户,的,好评,。",
        illustrationRes = 0,
        audioToSpeak = "优质的服务赢得了客户的好评。"
    ),

    Exercise(
        id = "u159_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Platform pendidikan ini menyediakan sumber belajar bermutu tinggi bagi semua siswa.",
        targetHanzi = "这 个 平台 提供 丰富 的 优质 课程 。",
        targetPinyin = "Zhè ge píngtái tígōng fēngfù de yōuzhì kèchéng .",
        wordChips = listOf("这:Zhè", "个:ge", "平台:píngtái", "提供:tígōng", "丰富:fēngfù", "的:de", "优质:yōuzhì", "课程:kèchéng", "。:."),
        correctAnswer = "这,个,平台,提供,丰富,的,优质,课程,。",
        audioToSpeak = "这个平台提供丰富的优质课程。"
    ),

    Exercise(
        id = "u159_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Galangan kapal itu sedang membangun sebuah kapal riset laut dalam baru.",
        targetHanzi = "船厂 正在 造 一 艘 新 的 科考 船 。",
        targetPinyin = "Chuánchǎng zhèngzài zào yì sōu xīn de kēkǎo chuán .",
        wordChips = listOf("船厂:Chuánchǎng", "正在:zhèngzài", "造:zào", "一:yì", "艘:sōu", "新:xīn", "的:de", "科考:kēkǎo", "船:chuán", "。:."),
        correctAnswer = "船厂,正在,造,一,艘,新,的,科考,船,。",
        audioToSpeak = "船厂正在造一艘新的科考船。"
    )
)
