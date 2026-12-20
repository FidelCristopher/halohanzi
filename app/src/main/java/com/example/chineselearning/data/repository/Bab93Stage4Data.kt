package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage4Part1Exercises = listOf(
    Exercise(
        id = "u93_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "末",
        targetPinyin = "mò",
        targetTranslation = "akhir / penghujung",
        correctAnswer = "akhir / penghujung",
        audioToSpeak = "末",
        pictureOptions = listOf(
            PictureOption("u93_s4_p1_opt1_1", "akhir / penghujung", "", R.drawable.art_calendar_clock, true),
            PictureOption("u93_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u93_s4_p1_opt1_3", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u93_s4_p1_opt1_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u93_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap akhir tahun, keluarga kami membersihkan rumah dan menempelkan kuplet musim semi.",
        targetHanzi = "每年 年末 我们 家 都 会 大扫除 并 贴 春联 。",
        targetPinyin = "Měinián niánmò wǒmen jiā dōu huì dàsǎochú bìng tiē chūnlián .",
        wordChips = listOf("每年:Měinián", "年末:niánmò", "我们:wǒmen", "家:jiā", "都:dōu", "会:huì", "大扫除:dàsǎochú", "并:bìng", "贴:tiē", "春联:chūnlián", "。:."),
        correctAnswer = "每年,年末,我们,家,都,会,大扫除,并,贴,春联,。",
        audioToSpeak = "每年年末我们家都会大扫除并贴春联。"
    ),

    Exercise(
        id = "u93_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s4_p1_m3_1", "末", "mò", "akhir / penghujung"),
            MatchPairItem("u93_s4_p1_m3_2", "庆祝", "qìngzhù", "merayakan"),
            MatchPairItem("u93_s4_p1_m3_3", "春联", "chūnlián", "kuplet musim semi"),
            MatchPairItem("u93_s4_p1_m3_4", "象征", "xiàngzhēng", "melambangkan")
        )
    ),

    Exercise(
        id = "u93_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir / penghujung",
        sentenceWithBlank = "末 (________)",
        targetHanzi = "末",
        targetPinyin = "mò",
        correctAnswer = "mo",
        keyboardKeys = listOf("m", "o", "a", "e", "i", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "末"
    ),

    Exercise(
        id = "u93_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh warga berkumpul di alun-alun untuk merayakan festival tradisional musim semi.",
        targetHanzi = "大家 聚集 在 广场 上 一起 庆祝 传统 佳节 。",
        targetPinyin = "Dàjiā jùjí zài guǎngchǎng shàng yìqǐ qìngzhù chuántǒng jiājié .",
        wordChips = listOf("大家:Dàjiā", "聚集:jùjí", "在:zài", "广场:guǎngchǎng", "上:shàng", "一起:yìqǐ", "庆祝:qìngzhù", "传统:chuántǒng", "佳节:jiājié", "。:."),
        correctAnswer = "大家,聚集,在,广场,上,一起,庆祝,传统,佳节,。",
        illustrationRes = 0,
        audioToSpeak = "大家聚集在广场上一起庆祝传统佳节。"
    ),

    Exercise(
        id = "u93_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 古桥 建 于 十九 世纪 末 ， 历史 悠久 。",
        targetPinyin = "Zhè zuò gǔqiáo jiàn yú shíjiǔ shìjì mò , lìshǐ yōujiǔ .",
        targetTranslation = "Jembatan kuno ini dibangun pada akhir abad ke-19 dan memiliki sejarah panjang.",
        correctAnswer = "Zhè zuò gǔqiáo jiàn yú shíjiǔ shìjì mò , lìshǐ yōujiǔ .\n这 座 古桥 建 于 十九 世纪 末 ， 历史 悠久 。",
        options = listOf(
            "Zhè zuò gǔqiáo jiàn yú shíjiǔ shìjì mò , lìshǐ yōujiǔ .\n这 座 古桥 建 于 十九 世纪 末 ， 历史 悠久 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "这座古桥建于十九世纪末，历史悠久。"
    ),

    Exercise(
        id = "u93_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "庆祝",
        targetPinyin = "qìngzhù",
        targetTranslation = "merayakan",
        correctAnswer = "merayakan",
        audioToSpeak = "庆祝",
        pictureOptions = listOf(
            PictureOption("u93_s4_p1_opt7_1", "merayakan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u93_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u93_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u93_s4_p1_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u93_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merayakan",
        sentenceWithBlank = "庆祝 (________)",
        targetHanzi = "庆祝",
        targetPinyin = "qìngzhù",
        correctAnswer = "qingzhu",
        keyboardKeys = listOf("q", "i", "n", "g", "z", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "庆祝"
    ),

    Exercise(
        id = "u93_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masyarakat menari tarian singa dan menyalakan lentera untuk merayakan Tahun Baru.",
        targetHanzi = "人们 通过 舞狮 和 点灯 来 庆祝 新春 佳节 。",
        targetPinyin = "Rénmen tōngguò wǔshī hé diǎndēng lái qìngzhù xīnchūn jiājié .",
        wordChips = listOf("人们:Rénmen", "通过:tōngguò", "舞狮:wǔshī", "和:hé", "点灯:diǎndēng", "来:lái", "庆祝:qìngzhù", "新春:xīnchūn", "佳节:jiājié", "。:."),
        correctAnswer = "人们,通过,舞狮,和,点灯,来,庆祝,新春,佳节,。",
        audioToSpeak = "人们通过舞狮和点灯来庆祝新春佳节。"
    ),

    Exercise(
        id = "u93_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s4_p1_m10_1", "末", "mò", "penghujung"),
            MatchPairItem("u93_s4_p1_m10_2", "庆祝", "qìngzhù", "merayakan festival"),
            MatchPairItem("u93_s4_p1_m10_3", "舞狮", "wǔshī", "barongsai / tari singa"),
            MatchPairItem("u93_s4_p1_m10_4", "佳节", "jiājié", "hari raya indah")
        )
    )
)

val bab93Stage4Part2Exercises = listOf(
    Exercise(
        id = "u93_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少数",
        targetPinyin = "shǎoshù",
        targetTranslation = "minoritas / sebagian kecil",
        correctAnswer = "minoritas / sebagian kecil",
        audioToSpeak = "少数",
        pictureOptions = listOf(
            PictureOption("u93_s4_p2_opt1_1", "minoritas / sebagian kecil", "", R.drawable.art_person_single, true),
            PictureOption("u93_s4_p2_opt1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u93_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u93_s4_p2_opt1_4", "anak laki-laki", "", R.drawable.art_child_boy, false)
        )
    ),

    Exercise(
        id = "u93_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerajinan sulam tangan etnis minoritas ini memiliki warna cerah dan pola khas.",
        targetHanzi = "这 种 少数 民族 刺绣 具有 鲜明 的 艺术 特色 。",
        targetPinyin = "Zhè zhǒng shǎoshù mínzú cìxiù jùyǒu xiānmíng de yìshù tèsè .",
        wordChips = listOf("这:Zhè", "种:zhǒng", "少数:shǎoshù", "民族:mínzú", "刺绣:cìxiù", "具有:jùyǒu", "鲜明:xiānmíng", "的:de", "艺术:yìshù", "特色:tèsè", "。:."),
        correctAnswer = "这,种,少数,民族,刺绣,具有,鲜明,的,艺术,特色,。",
        audioToSpeak = "这种少数民族刺绣具有鲜明的艺术特色。"
    ),

    Exercise(
        id = "u93_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s4_p2_m3_1", "少数", "shǎoshù", "minoritas / sedikit"),
            MatchPairItem("u93_s4_p2_m3_2", "首先", "shǒuxiān", "pertama-tama"),
            MatchPairItem("u93_s4_p2_m3_3", "刺绣", "cìxiù", "seni sulam"),
            MatchPairItem("u93_s4_p2_m3_4", "手艺", "shǒuyì", "kerajinan tangan")
        )
    ),

    Exercise(
        id = "u93_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minoritas / sebagian kecil",
        sentenceWithBlank = "少数 (________)",
        targetHanzi = "少数",
        targetPinyin = "shǎoshù",
        correctAnswer = "shaoshu",
        keyboardKeys = listOf("s", "h", "a", "o", "u", "e", "i", "n", "g", "b", "d", "t"),
        audioToSpeak = "少数"
    ),

    Exercise(
        id = "u93_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk melindungi warisan budaya, pertama-tama kita harus memahami sejarahnya.",
        targetHanzi = "保护 文化 遗产 ， 首先 要 了解 它 的 历史 背景 。",
        targetPinyin = "Bǎohù wénhuà yíchǎn , shǒuxiān yào liǎojiě tā de lìshǐ bèijǐng .",
        wordChips = listOf("保护:Bǎohù", "文化:wénhuà", "遗产:yíchǎn", "，:,", "首先:shǒuxiān", "要:yào", "了解:liǎojiě", "它:tā", "的:de", "历史:lìshǐ", "背景:bèijǐng", "。:."),
        correctAnswer = "保护,文化,遗产,，,首先,要,了解,它,的,历史,背景,。",
        illustrationRes = 0,
        audioToSpeak = "保护文化遗产，首先要了解它的历史背景。"
    ),

    Exercise(
        id = "u93_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如今 只 剩下 少数 老 匠人 还 会 这 门 古老 手艺 。",
        targetPinyin = "Rújīn zhǐ shèngxia shǎoshù lǎo jiàngrén hái huì zhè mén gǔlǎo shǒuyì .",
        targetTranslation = "Kini hanya tersisa segelintir pengrajin senior yang masih menguasai kerajinan kuno ini.",
        correctAnswer = "Rújīn zhǐ shèngxia shǎoshù lǎo jiàngrén hái huì zhè mén gǔlǎo shǒuyì .\n如今 只 剩下 少数 老 匠人 还 会 这 门 古老 手艺 。",
        options = listOf(
            "Rújīn zhǐ shèngxia shǎoshù lǎo jiàngrén hái huì zhè mén gǔlǎo shǒuyì .\n如今 只 剩下 少数 老 匠人 还 会 这 门 古老 手艺 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "如今只剩下少数老匠人还会这门古老手艺。"
    ),

    Exercise(
        id = "u93_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首先",
        targetPinyin = "shǒuxiān",
        targetTranslation = "pertama-tama",
        correctAnswer = "pertama-tama",
        audioToSpeak = "首先",
        pictureOptions = listOf(
            PictureOption("u93_s4_p2_opt7_1", "pertama-tama", "", R.drawable.art_cal_today, true),
            PictureOption("u93_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u93_s4_p2_opt7_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u93_s4_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u93_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertama-tama",
        sentenceWithBlank = "首先 (________)",
        targetHanzi = "首先",
        targetPinyin = "shǒuxiān",
        correctAnswer = "shouxian",
        keyboardKeys = listOf("s", "h", "o", "u", "x", "i", "a", "n", "e", "g", "b", "d"),
        audioToSpeak = "首先"
    ),

    Exercise(
        id = "u93_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bertamu ke rumah tradisi, pertama-tama kita memberi salam kepada para sesepuh.",
        targetHanzi = "做客 时 首先 要 礼貌 地 向 长辈 问好 。",
        targetPinyin = "Zuòkè shí shǒuxiān yào lǐmào de xiàng zhǎngbèi wènhǎo .",
        wordChips = listOf("做客:Zuòkè", "时:shí", "首先:shǒuxiān", "要:yào", "礼貌:lǐmào", "地:de", "向:xiàng", "长辈:zhǎngbèi", "问好:wènhǎo", "。:."),
        correctAnswer = "做客,时,首先,要,礼貌,地,向,长辈,问好,。",
        audioToSpeak = "做客时首先要礼貌地向长辈问好。"
    ),

    Exercise(
        id = "u93_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s4_p2_m10_1", "少数", "shǎoshù", "sebagian kecil"),
            MatchPairItem("u93_s4_p2_m10_2", "首先", "shǒuxiān", "langkah pertama"),
            MatchPairItem("u93_s4_p2_m10_3", "匠人", "jiàngrén", "pengrajin ahli"),
            MatchPairItem("u93_s4_p2_m10_4", "长辈", "zhǎngbèi", "orang tua / sesepuh")
        )
    )
)
