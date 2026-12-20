package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage4Part1Exercises = listOf(
    Exercise(
        id = "u97_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少年",
        targetPinyin = "shàonián",
        targetTranslation = "remaja",
        correctAnswer = "remaja",
        audioToSpeak = "少年",
        pictureOptions = listOf(
            PictureOption("u97_s4_p1_opt1_1", "remaja", "", R.drawable.art_child_boy, true),
            PictureOption("u97_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u97_s4_p1_opt1_3", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u97_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u97_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Balai remaja kota membuka beragam kelas seni dan sains gratis pada akhir pekan.",
        targetHanzi = "市 少年宫 周末 开设 了 丰富 的 公益 课程 。",
        targetPinyin = "Shì shàoniángōng zhōumò kāishè le fēngfù de gōngyì kèchéng .",
        wordChips = listOf("市:Shì", "少年宫:shàoniángōng", "周末:zhōumò", "开设:kāishè", "了:le", "丰富:fēngfù", "的:de", "公益:gōngyì", "课程:kèchéng", "。:."),
        correctAnswer = "市,少年宫,周末,开设,了,丰富,的,公益,课程,。",
        audioToSpeak = "市少年宫周末开设了丰富的公益课程。"
    ),

    Exercise(
        id = "u97_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s4_p1_m3_1", "少年", "shàonián", "remaja"),
            MatchPairItem("u97_s4_p1_m3_2", "社会", "shèhuì", "masyarakat / sosial"),
            MatchPairItem("u97_s4_p1_m3_3", "和谐", "héxié", "harmonis"),
            MatchPairItem("u97_s4_p1_m3_4", "成长", "chéngzhǎng", "tumbuh kembang")
        )
    ),

    Exercise(
        id = "u97_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "remaja",
        sentenceWithBlank = "少年 (________)",
        targetHanzi = "少年",
        targetPinyin = "shàonián",
        correctAnswer = "shaonian",
        keyboardKeys = listOf("s", "h", "a", "o", "n", "i", "e", "u", "g", "b", "d", "t"),
        audioToSpeak = "少年"
    ),

    Exercise(
        id = "u97_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Program pendidikan sosial ini memberikan dampak yang sangat mendalam bagi masyarakat.",
        targetHanzi = "这 项 教育 公益 项目 对 社会 产生 了 深远 影响 。",
        targetPinyin = "Zhè xiàng jiàoyù gōngyì xiàngmù duì shèhuì chǎnshēng le shēnyuǎn yǐngxiǎng .",
        wordChips = listOf("这:Zhè", "项:xiàng", "教育:jiàoyù", "公益:gōngyì", "项目:xiàngmù", "对:duì", "社会:shèhuì", "产生:chǎnshēng", "了:le", "深远:shēnyuǎn", "影响:yǐngxiǎng", "。:."),
        correctAnswer = "这,项,教育,公益,项目,对,社会,产生,了,深远,影响,。",
        illustrationRes = 0,
        audioToSpeak = "这项教育公益项目对社会产生了深远影响。"
    ),

    Exercise(
        id = "u97_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全 社会 都 应该 关心 少年 儿童 的 健康 成长 。",
        targetPinyin = "Quán shèhuì dōu yīnggāi guānxīn shàonián értóng de jiànkāng chéngzhǎng .",
        targetTranslation = "Seluruh masyarakat seharusnya peduli pada tumbuh kembang sehat anak-anak dan remaja.",
        correctAnswer = "Quán shèhuì dōu yīnggāi guānxīn shàonián értóng de jiànkāng chéngzhǎng .\n全 社会 都 应该 关心 少年 儿童 的 健康 成长 。",
        options = listOf(
            "Quán shèhuì dōu yīnggāi guānxīn shàonián értóng de jiànkāng chéngzhǎng .\n全 社会 都 应该 关心 少年 儿童 的 健康 成长 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "全社会都应该关心少年儿童的健康成长。"
    ),

    Exercise(
        id = "u97_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "社会",
        targetPinyin = "shèhuì",
        targetTranslation = "masyarakat / sosial",
        correctAnswer = "masyarakat / sosial",
        audioToSpeak = "社会",
        pictureOptions = listOf(
            PictureOption("u97_s4_p1_opt7_1", "masyarakat / sosial", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u97_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u97_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u97_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u97_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masyarakat / sosial",
        sentenceWithBlank = "社会 (________)",
        targetHanzi = "社会",
        targetPinyin = "shèhuì",
        correctAnswer = "shehui",
        keyboardKeys = listOf("s", "h", "e", "u", "i", "a", "o", "n", "g", "b", "d", "t"),
        audioToSpeak = "社会"
    ),

    Exercise(
        id = "u97_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membangun masyarakat yang harmonis membutuhkan kepedulian dan kerja sama semua pihak.",
        targetHanzi = "建设 和谐 社会 需要 我们 每个 人 的 共同 努力 。",
        targetPinyin = "Jiànshè héxié shèhuì xūyào wǒmen měigè rén de gòngtóng nǔlì .",
        wordChips = listOf("建设:Jiànshè", "和谐:héxié", "社会:shèhuì", "需要:xūyào", "我们:wǒmen", "每个:měigè", "人:rén", "的:de", "共同:gòngtóng", "努力:nǔlì", "。:."),
        correctAnswer = "建设,和谐,社会,需要,我们,每个,人,的,共同,努力,。",
        audioToSpeak = "建设和谐社会需要我们每个人的共同努力。"
    ),

    Exercise(
        id = "u97_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s4_p1_m10_1", "少年", "shàonián", "usia remaja"),
            MatchPairItem("u97_s4_p1_m10_2", "社会", "shèhuì", "komunitas luas"),
            MatchPairItem("u97_s4_p1_m10_3", "建设", "jiànshè", "membangun"),
            MatchPairItem("u97_s4_p1_m10_4", "课程", "kèchéng", "kelas / kursus")
        )
    )
)

val bab97Stage4Part2Exercises = listOf(
    Exercise(
        id = "u97_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脱",
        targetPinyin = "tuō",
        targetTranslation = "melepas (pakaian/sepatu)",
        correctAnswer = "melepas (pakaian/sepatu)",
        audioToSpeak = "脱",
        pictureOptions = listOf(
            PictureOption("u97_s4_p2_opt1_1", "melepas (pakaian/sepatu)", "", R.drawable.art_cloth_coat, true),
            PictureOption("u97_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u97_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u97_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u97_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat memasuki ruang baca anak di komunitas, harap melepas sepatu dan menjaga kebersihan.",
        targetHanzi = "进入 社区 亲子 阅览室 请 先 脱 鞋 保持 干净 。",
        targetPinyin = "Jìnrù shèqū qīnzǐ yuèlǎnshì qǐng xiān tuō xié bǎochí gānjìng .",
        wordChips = listOf("进入:Jìnrù", "社区:shèqū", "亲子:qīnzǐ", "阅览室:yuèlǎnshì", "请:qǐng", "先:xiān", "脱:tuō", "鞋:xié", "保持:bǎochí", "干净:gānjìng", "。:."),
        correctAnswer = "进入,社区,亲子,阅览室,请,先,脱,鞋,保持,干净,。",
        audioToSpeak = "进入社区亲子阅览室请先脱鞋保持干净。"
    ),

    Exercise(
        id = "u97_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s4_p2_m3_1", "脱", "tuō", "melepas pakaian/sepatu"),
            MatchPairItem("u97_s4_p2_m3_2", "响", "xiǎng", "berbunyi / nyaring"),
            MatchPairItem("u97_s4_p2_m3_3", "掌声", "zhǎngshēng", "tepuk tangan"),
            MatchPairItem("u97_s4_p2_m3_4", "脱贫", "tuōpín", "keluar dari kemiskinan")
        )
    ),

    Exercise(
        id = "u97_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melepas (pakaian/sepatu)",
        sentenceWithBlank = "脱 (________)",
        targetHanzi = "脱",
        targetPinyin = "tuō",
        correctAnswer = "tuo",
        keyboardKeys = listOf("t", "u", "o", "a", "e", "i", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "脱"
    ),

    Exercise(
        id = "u97_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketika pidato relawan selesai, aula langsung bergemuruh dengan tepuk tangan yang nyaring.",
        targetHanzi = "演讲 结束 后 ， 礼堂 里 响 起 了 热烈 的 掌声 。",
        targetPinyin = "Yǎnjiǎng jiéshù hòu , lǐtáng lǐ xiǎng qǐ le rèliè de zhǎngshēng .",
        wordChips = listOf("演讲:Yǎnjiǎng", "结束:jiéshù", "后:hòu", "，:,", "礼堂:lǐtáng", "里:lǐ", "响:xiǎng", "起:qǐ", "了:le", "热烈:rèliè", "的:de", "掌声:zhǎngshēng", "。:."),
        correctAnswer = "演讲,结束,后,，,礼堂,里,响,起,了,热烈,的,掌声,。",
        illustrationRes = 0,
        audioToSpeak = "演讲结束后，礼堂里响起了热烈的掌声。"
    ),

    Exercise(
        id = "u97_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 大家 帮扶 下 ， 这个 村庄 成功 脱 贫 致富 了 。",
        targetPinyin = "Zài dàjiā bāngfú xià , zhège cūnzhuāng chénggōng tuō pín zhìfù le .",
        targetTranslation = "Berkat bantuan bersama, desa ini berhasil bangkit keluar dari kemiskinan menuju sejahtera.",
        correctAnswer = "Zài dàjiā bāngfú xià , zhège cūnzhuāng chénggōng tuō pín zhìfù le .\n在 大家 帮扶 下 ， 这个 村庄 成功 脱 贫 致富 了 。",
        options = listOf(
            "Zài dàjiā bāngfú xià , zhège cūnzhuāng chénggōng tuō pín zhìfù le .\n在 大家 帮扶 下 ， 这个 村庄 成功 脱 贫 致富 了 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "在大家帮扶下，这个村庄成功脱贫致富了。"
    ),

    Exercise(
        id = "u97_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "响",
        targetPinyin = "xiǎng",
        targetTranslation = "berbunyi / nyaring",
        correctAnswer = "berbunyi / nyaring",
        audioToSpeak = "响",
        pictureOptions = listOf(
            PictureOption("u97_s4_p2_opt7_1", "berbunyi / nyaring", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u97_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u97_s4_p2_opt7_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u97_s4_p2_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u97_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbunyi / nyaring",
        sentenceWithBlank = "响 (________)",
        targetHanzi = "响",
        targetPinyin = "xiǎng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "响"
    ),

    Exercise(
        id = "u97_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari di lingkungan perumahan jangan memutar musik terlalu nyaring agar tidak mengganggu tetangga.",
        targetHanzi = "晚上 在 小区 里 别 把 音响 开 得 太 响 。",
        targetPinyin = "Wǎnshang zài xiǎoqū lǐ bié bǎ yīnxiǎng kāi de tài xiǎng .",
        wordChips = listOf("晚上:Wǎnshang", "在:zài", "小区:xiǎoqū", "里:lǐ", "别:bié", "把:bǎ", "音响:yīnxiǎng", "开:kāi", "得:de", "太:tài", "响:xiǎng", "。:."),
        correctAnswer = "晚上,在,小区,里,别,把,音响,开,得,太,响,。",
        audioToSpeak = "晚上在小区里别把音响开得太响。"
    ),

    Exercise(
        id = "u97_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s4_p2_m10_1", "脱", "tuō", "melepaskan"),
            MatchPairItem("u97_s4_p2_m10_2", "响", "xiǎng", "keras / bergema"),
            MatchPairItem("u97_s4_p2_m10_3", "小区", "xiǎoqū", "kompleks perumahan"),
            MatchPairItem("u97_s4_p2_m10_4", "礼堂", "lǐtáng", "aula pertemuan")
        )
    )
)
