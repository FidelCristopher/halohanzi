package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage2Part1Exercises = listOf(
    Exercise(
        id = "u91_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钢琴",
        targetPinyin = "gāngqín",
        targetTranslation = "piano",
        correctAnswer = "piano",
        audioToSpeak = "钢琴",
        pictureOptions = listOf(
            PictureOption("u91_s2_p1_opt1_1", "piano", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u91_s2_p1_opt1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u91_s2_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u91_s2_p1_opt1_4", "renang", "", R.drawable.art_sport_swim, false)
        )
    ),

    Exercise(
        id = "u91_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan sangat menyukai musik dan berlatih piano setiap hari.",
        targetHanzi = "妹妹 对 音乐 充满 兴趣 ， 每天 练习 弹 钢琴 。",
        targetPinyin = "Mèimei duì yīnyuè chōngmǎn xìngqù , měitiān liànxí tán gāngqín .",
        wordChips = listOf("妹妹:Mèimei", "对:duì", "音乐:yīnyuè", "充满:chōngmǎn", "兴趣:xìngqù", "，:,", "每天:měitiān", "练习:liànxí", "弹:tán", "钢琴:gāngqín", "。:."),
        correctAnswer = "妹妹,对,音乐,充满,兴趣,，,每天,练习,弹,钢琴,。",
        audioToSpeak = "妹妹对音乐充满兴趣，每天练习弹钢琴。"
    ),

    Exercise(
        id = "u91_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s2_p1_m3_1", "钢琴", "gāngqín", "piano"),
            MatchPairItem("u91_s2_p1_m3_2", "歌声", "gēshēng", "suara nyanyian"),
            MatchPairItem("u91_s2_p1_m3_3", "演奏", "yǎnzòu", "memainkan musik"),
            MatchPairItem("u91_s2_p1_m3_4", "首", "shǒu", "satuan lagu")
        )
    ),

    Exercise(
        id = "u91_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "piano",
        sentenceWithBlank = "钢琴 (________)",
        targetHanzi = "钢琴",
        targetPinyin = "gāngqín",
        correctAnswer = "gangqin",
        keyboardKeys = listOf("g", "a", "n", "q", "i", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "钢琴"
    ),

    Exercise(
        id = "u91_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suara nyanyiannya merdu dan jernih, sangat disukai oleh para pendengar.",
        targetHanzi = "她 的 歌声 优美 动听 ， 深受 听众 喜爱 。",
        targetPinyin = "Tā de gēshēng yōuměi dòngtīng , shēnshòu tīngzhòng xǐ’ài .",
        wordChips = listOf("她:Tā", "的:de", "歌声:gēshēng", "优美:yōuměi", "动听:dòngtīng", "，:,", "深受:shēnshòu", "听众:tīngzhòng", "喜爱:xǐ’ài", "。:."),
        correctAnswer = "她,的,歌声,优美,动听,，,深受,听众,喜爱,。",
        illustrationRes = 0,
        audioToSpeak = "她的歌声优美动听，深受听众喜爱。"
    ),

    Exercise(
        id = "u91_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "舞台 上 传来 悠扬 的 钢琴 声 和 美妙 的 歌声 。",
        targetPinyin = "Wǔtái shàng chuánlái yōuyáng de gāngqín shēng hé měimiào de gēshēng .",
        targetTranslation = "Dari atas panggung terdengar alunan piano yang merdu dan suara nyanyian indah.",
        correctAnswer = "Wǔtái shàng chuánlái yōuyáng de gāngqín shēng hé měimiào de gēshēng .\n舞台 上 传来 悠扬 的 钢琴 声 和 美妙 的 歌声 。",
        options = listOf(
            "Wǔtái shàng chuánlái yōuyáng de gāngqín shēng hé měimiào de gēshēng .\n舞台 上 传来 悠扬 的 钢琴 声 和 美妙 的 歌声 。",
            "Zhè běn lìshǐ shū jièshào le gǔdài de jiànzhù yìshù .\n这 本 历史 书 介绍 了 古代 的 建筑 艺术 。",
            "Wǒ zài túshūguǎn jiè le sān běn hànyǔ yuèdú kèběn .\n我 在 图书馆 借 了 三 本 汉语 阅读 课本 。"
        ),
        audioToSpeak = "舞台上传来悠扬的钢琴声和美妙的歌声。"
    ),

    Exercise(
        id = "u91_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌声",
        targetPinyin = "gēshēng",
        targetTranslation = "suara nyanyian",
        correctAnswer = "suara nyanyian",
        audioToSpeak = "歌声",
        pictureOptions = listOf(
            PictureOption("u91_s2_p1_opt7_1", "suara nyanyian", "", R.drawable.art_body_ear, true),
            PictureOption("u91_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u91_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u91_s2_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u91_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suara nyanyian",
        sentenceWithBlank = "歌声 (________)",
        targetHanzi = "歌声",
        targetPinyin = "gēshēng",
        correctAnswer = "gesheng",
        keyboardKeys = listOf("g", "e", "s", "h", "n", "a", "i", "o", "u", "b", "c", "d"),
        audioToSpeak = "歌声"
    ),

    Exercise(
        id = "u91_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di ruang tamu rumah kami diletakkan sebuah piano hitam.",
        targetHanzi = "我们 家 客厅 里 摆 着 一 架 黑色 钢琴 。",
        targetPinyin = "Wǒmen jiā kètīng lǐ bǎi zhe yí jià hēisè gāngqín .",
        wordChips = listOf("我们:Wǒmen", "家:jiā", "客厅:kètīng", "里:lǐ", "摆:bǎi", "着:zhe", "一:yí", "架:jià", "黑色:hēisè", "钢琴:gāngqín", "。:."),
        correctAnswer = "我们,家,客厅,里,摆,着,一,架,黑色,钢琴,。",
        audioToSpeak = "我们家客厅里摆着一架黑色钢琴。"
    ),

    Exercise(
        id = "u91_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s2_p1_m10_1", "钢琴", "gāngqín", "alat musik piano"),
            MatchPairItem("u91_s2_p1_m10_2", "歌声", "gēshēng", "alunan vokal"),
            MatchPairItem("u91_s2_p1_m10_3", "动听", "dòngtīng", "merdu didengar"),
            MatchPairItem("u91_s2_p1_m10_4", "舞台", "wǔtái", "panggung pentas")
        )
    )
)

val bab91Stage2Part2Exercises = listOf(
    Exercise(
        id = "u91_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话剧",
        targetPinyin = "huàjù",
        targetTranslation = "drama panggung",
        correctAnswer = "drama panggung",
        audioToSpeak = "话剧",
        pictureOptions = listOf(
            PictureOption("u91_s2_p2_opt1_1", "drama panggung", "", R.drawable.art_two_friends, true),
            PictureOption("u91_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u91_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u91_s2_p2_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u91_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini saya dan teman pergi menonton pertunjukan drama panggung klasik.",
        targetHanzi = "周末 我 和 朋友 去 看 了 一 场 经典 话剧 。",
        targetPinyin = "Zhōumò wǒ hé péngyou qù kàn le yì chǎng jīngdiǎn huàjù .",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "和:hé", "朋友:péngyou", "去:qù", "看:kàn", "了:le", "一:yì", "场:chǎng", "经典:jīngdiǎn", "话剧:huàjù", "。:."),
        correctAnswer = "周末,我,和,朋友,去,看,了,一,场,经典,话剧,。",
        audioToSpeak = "周末我和朋友去看了一场经典话剧。"
    ),

    Exercise(
        id = "u91_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s2_p2_m3_1", "话剧", "huàjù", "drama panggung"),
            MatchPairItem("u91_s2_p2_m3_2", "京剧", "jīngjù", "opera Peking"),
            MatchPairItem("u91_s2_p2_m3_3", "场", "chǎng", "satuan pertunjukan"),
            MatchPairItem("u91_s2_p2_m3_4", "国粹", "guócuì", "warisan budaya")
        )
    ),

    Exercise(
        id = "u91_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "drama panggung",
        sentenceWithBlank = "话剧 (________)",
        targetHanzi = "话剧",
        targetPinyin = "huàjù",
        correctAnswer = "huaju",
        keyboardKeys = listOf("h", "u", "a", "j", "e", "i", "o", "n", "g", "b", "c", "d"),
        audioToSpeak = "话剧"
    ),

    Exercise(
        id = "u91_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Opera Peking adalah seni pertunjukan tradisional Tiongkok yang penuh pesona.",
        targetHanzi = "京剧 是 中国 传统 艺术 ， 具有 独特 魅力 。",
        targetPinyin = "Jīngjù shì Zhōngguó chuántǒng yìshù , jùyǒu dútè mèilì .",
        wordChips = listOf("京剧:Jīngjù", "是:shì", "中国:Zhōngguó", "传统:chuántǒng", "艺术:yìshù", "，:,", "具有:jùyǒu", "独特:dútè", "魅力:mèilì", "。:."),
        correctAnswer = "京剧,是,中国,传统,艺术,，,具有,独特,魅力,。",
        illustrationRes = 0,
        audioToSpeak = "京剧是中国传统艺术，具有独特魅力。"
    ),

    Exercise(
        id = "u91_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 非常 喜欢 听 京剧 ， 常常 跟着 哼唱 几 段 。",
        targetPinyin = "Yéye fēicháng xǐhuan tīng jīngjù , chángcháng gēnzhe hēngchàng jǐ duàn .",
        targetTranslation = "Kakek sangat suka mendengarkan opera Peking dan sering ikut bersenandung beberapa bagian.",
        correctAnswer = "Yéye fēicháng xǐhuan tīng jīngjù , chángcháng gēnzhe hēngchàng jǐ duàn .\n爷爷 非常 喜欢 听 京剧 ， 常常 跟着 哼唱 几 段 。",
        options = listOf(
            "Yéye fēicháng xǐhuan tīng jīngjù , chángcháng gēnzhe hēngchàng jǐ duàn .\n爷爷 非常 喜欢 听 京剧 ， 常常 跟着 哼唱 几 段 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù shāngchǎng mǎi xīn zhuōzi hé yǐzi .\n明天 下午 我们 去 商场 买 新 桌子 和 椅子 。"
        ),
        audioToSpeak = "爷爷非常喜欢听京剧，常常跟着哼唱几段。"
    ),

    Exercise(
        id = "u91_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "京剧",
        targetPinyin = "jīngjù",
        targetTranslation = "opera Peking",
        correctAnswer = "opera Peking",
        audioToSpeak = "京剧",
        pictureOptions = listOf(
            PictureOption("u91_s2_p2_opt7_1", "opera Peking", "", R.drawable.art_body_face, true),
            PictureOption("u91_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u91_s2_p2_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u91_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u91_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "opera Peking",
        sentenceWithBlank = "京剧 (________)",
        targetHanzi = "京剧",
        targetPinyin = "jīngjù",
        correctAnswer = "jingju",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "a", "e", "o", "b", "c", "d", "h"),
        audioToSpeak = "京剧"
    ),

    Exercise(
        id = "u91_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dialog para aktor dalam drama panggung ini sangat alami dan menyentuh.",
        targetHanzi = "这 出 话剧 的 演员 台词 非常 自然 生动 。",
        targetPinyin = "Zhè chū huàjù de yǎnyuán táicí fēicháng zìrán shēngdòng .",
        wordChips = listOf("这:Zhè", "出:chū", "话剧:huàjù", "的:de", "演员:yǎnyuán", "台词:táicí", "非常:fēicháng", "自然:zìrán", "生动:shēngdòng", "。:."),
        correctAnswer = "这,出,话剧,的,演员,台词,非常,自然,生动,。",
        audioToSpeak = "这出话剧的演员台词非常自然生动。"
    ),

    Exercise(
        id = "u91_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s2_p2_m10_1", "话剧", "huàjù", "teater drama"),
            MatchPairItem("u91_s2_p2_m10_2", "京剧", "jīngjù", "opera tradisional"),
            MatchPairItem("u91_s2_p2_m10_3", "魅力", "mèilì", "pesona / daya tarik"),
            MatchPairItem("u91_s2_p2_m10_4", "出", "chū", "satuan lakon")
        )
    )
)
