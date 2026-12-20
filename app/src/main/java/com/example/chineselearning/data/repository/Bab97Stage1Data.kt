package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage1Part1Exercises = listOf(
    Exercise(
        id = "u97_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱歉",
        targetPinyin = "bàoqiàn",
        targetTranslation = "mohon maaf",
        correctAnswer = "mohon maaf",
        audioToSpeak = "抱歉",
        pictureOptions = listOf(
            PictureOption("u97_s1_p1_opt1_1", "mohon maaf", "", R.drawable.art_rel_care, true),
            PictureOption("u97_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u97_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u97_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u97_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon maaf atas keterlambatan perbaikan fasilitas komunitas akibat hujan deras.",
        targetHanzi = "非常 抱歉 ， 社区 设施 维修 因 暴雨 推迟 了 。",
        targetPinyin = "Fēicháng bàoqiàn , shèqū shèshī wéixiū yīn bàoyǔ tuīchí le .",
        wordChips = listOf("非常:Fēicháng", "抱歉:bàoqiàn", "，:,", "社区:shèqū", "设施:shèshī", "维修:wéixiū", "因:yīn", "暴雨:bàoyǔ", "推迟:tuīchí", "了:le", "。:."),
        correctAnswer = "非常,抱歉,，,社区,设施,维修,因,暴雨,推迟,了,。",
        audioToSpeak = "非常抱歉，社区设施维修因暴雨推迟了。"
    ),

    Exercise(
        id = "u97_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s1_p1_m3_1", "抱歉", "bàoqiàn", "mohon maaf"),
            MatchPairItem("u97_s1_p1_m3_2", "公共", "gōnggòng", "umum / publik"),
            MatchPairItem("u97_s1_p1_m3_3", "社区", "shèqū", "komunitas / lingkungan"),
            MatchPairItem("u97_s1_p1_m3_4", "公益", "gōngyì", "kegiatan sosial")
        )
    ),

    Exercise(
        id = "u97_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mohon maaf",
        sentenceWithBlank = "抱歉 (________)",
        targetHanzi = "抱歉",
        targetPinyin = "bàoqiàn",
        correctAnswer = "baoqian",
        keyboardKeys = listOf("b", "a", "o", "q", "i", "n", "e", "u", "g", "d", "h", "s"),
        audioToSpeak = "抱歉"
    ),

    Exercise(
        id = "u97_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebagai anggota komunitas, kita semua harus bersama-sama menjaga fasilitas umum.",
        targetHanzi = "作为 社区 一员 ， 大家 要 共同 爱护 公共 设施 。",
        targetPinyin = "Zuòwéi shèqū yìyuán , dàjiā yào gòngtóng àihù gōnggòng shèshī .",
        wordChips = listOf("作为:Zuòwéi", "社区:shèqū", "一员:yìyuán", "，:,", "大家:dàjiā", "要:yào", "共同:gòngtóng", "爱护:àihù", "公共:gōnggòng", "设施:shèshī", "。:."),
        correctAnswer = "作为,社区,一员,，,大家,要,共同,爱护,公共,设施,。",
        illustrationRes = 0,
        audioToSpeak = "作为社区一员，大家要共同爱护公共设施。"
    ),

    Exercise(
        id = "u97_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很 抱歉 今天 没 能 参加 社区 志愿 服务 活动 。",
        targetPinyin = "Hěn bàoqiàn jīntiān méi néng cānjiā shèqū zhìyuàn fúwù huódòng .",
        targetTranslation = "Mohon maaf hari ini tidak dapat mengikuti kegiatan layanan sukarelawan komunitas.",
        correctAnswer = "Hěn bàoqiàn jīntiān méi néng cānjiā shèqū zhìyuàn fúwù huódòng .\n很 抱歉 今天 没 能 参加 社区 志愿 服务 活动 。",
        options = listOf(
            "Hěn bàoqiàn jīntiān méi néng cānjiā shèqū zhìyuàn fúwù huódòng .\n很 抱歉 今天 没 能 参加 社区 志愿 服务 活动 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "很抱歉今天没能参加社区志愿服务活动。"
    ),

    Exercise(
        id = "u97_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公共",
        targetPinyin = "gōnggòng",
        targetTranslation = "umum / publik",
        correctAnswer = "umum / publik",
        audioToSpeak = "公共",
        pictureOptions = listOf(
            PictureOption("u97_s1_p1_opt7_1", "umum / publik", "", R.drawable.art_edu_school, true),
            PictureOption("u97_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u97_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u97_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u97_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umum / publik",
        sentenceWithBlank = "公共 (________)",
        targetHanzi = "公共",
        targetPinyin = "gōnggòng",
        correctAnswer = "gonggong",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "b", "d", "h", "s", "t"),
        audioToSpeak = "公共"
    ),

    Exercise(
        id = "u97_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah menambah anggaran untuk meningkatkan layanan kesehatan dan ruang publik.",
        targetHanzi = "政府 加大 投入 改善 社区 的 公共 服务 水平 。",
        targetPinyin = "Zhèngfǔ jiādà tóurù gǎishàn shèqū de gōnggòng fúwù shuǐpíng .",
        wordChips = listOf("政府:Zhèngfǔ", "加大:jiādà", "投入:tóurù", "改善:gǎishàn", "社区:shèqū", "的:de", "公共:gōnggòng", "服务:fúwù", "水平:shuǐpíng", "。:."),
        correctAnswer = "政府,加大,投入,改善,社区,的,公共,服务,水平,。",
        audioToSpeak = "政府加大投入改善社区的公共服务水平。"
    ),

    Exercise(
        id = "u97_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s1_p1_m10_1", "抱歉", "bàoqiàn", "merasa menyesal"),
            MatchPairItem("u97_s1_p1_m10_2", "公共", "gōnggòng", "milik bersama"),
            MatchPairItem("u97_s1_p1_m10_3", "设施", "shèshī", "fasilitas"),
            MatchPairItem("u97_s1_p1_m10_4", "志愿", "zhìyuàn", "sukarela")
        )
    )
)

val bab97Stage1Part2Exercises = listOf(
    Exercise(
        id = "u97_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共",
        targetPinyin = "gòng",
        targetTranslation = "total / bersama",
        correctAnswer = "total / bersama",
        audioToSpeak = "共",
        pictureOptions = listOf(
            PictureOption("u97_s1_p2_opt1_1", "total / bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u97_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u97_s1_p2_opt1_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u97_s1_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u97_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aksi sosial kali ini secara total mengumpulkan dua ribu buku bacaan bagi desa terpencil.",
        targetHanzi = "这次 公益 募捐 共 筹集 了 两千 本 爱心 图书 。",
        targetPinyin = "Zhècì gōngyì mùjuān gòng chóují le liǎngqiān běn àixīn túshū .",
        wordChips = listOf("这次:Zhècì", "公益:gōngyì", "募捐:mùjuān", "共:gòng", "筹集:chóují", "了:le", "两千:liǎngqiān", "本:běn", "爱心:àixīn", "图书:túshū", "。:."),
        correctAnswer = "这次,公益,募捐,共,筹集,了,两千,本,爱心,图书,。",
        audioToSpeak = "这次公益募捐共筹集了两千本爱心图书。"
    ),

    Exercise(
        id = "u97_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s1_p2_m3_1", "共", "gòng", "total / bersama"),
            MatchPairItem("u97_s1_p2_m3_2", "老年", "lǎonián", "lansia / usia lanjut"),
            MatchPairItem("u97_s1_p2_m3_3", "爱心", "àixīn", "kepedulian / kasih"),
            MatchPairItem("u97_s1_p2_m3_4", "福利", "fúlì", "kesejahteraan")
        )
    ),

    Exercise(
        id = "u97_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "total / bersama",
        sentenceWithBlank = "共 (________)",
        targetHanzi = "共",
        targetPinyin = "gòng",
        correctAnswer = "gong",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "b", "d", "h", "s", "t"),
        audioToSpeak = "共"
    ),

    Exercise(
        id = "u97_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pusat kegiatan lansia menyediakan layanan makan siang hangat dan cek kesehatan gratis.",
        targetHanzi = "社区 老年 活动 中心 为 老人 提供 免费 体检 。",
        targetPinyin = "Shèqū lǎonián huódòng zhōngxīn wèi lǎorén tígōng miǎnfèi tǐjiǎn .",
        wordChips = listOf("社区:Shèqū", "老年:lǎonián", "活动:huódòng", "中心:zhōngxīn", "为:wèi", "老人:lǎorén", "提供:tígōng", "免费:miǎnfèi", "体检:tǐjiǎn", "。:."),
        correctAnswer = "社区,老年,活动,中心,为,老人,提供,免费,体检,。",
        illustrationRes = 0,
        audioToSpeak = "社区老年活动中心为老人提供免费体检。"
    ),

    Exercise(
        id = "u97_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全 街道 共 有 五百 多 位 居民 报名 当 志愿者 。",
        targetPinyin = "Quán jiēdào gòng yǒu wǔbǎi duō wèi jūmín bàomíng dāng zhìyuànzhě .",
        targetTranslation = "Di seluruh kelurahan secara total terdapat lebih dari 500 warga mendaftar jadi sukarelawan.",
        correctAnswer = "Quán jiēdào gòng yǒu wǔbǎi duō wèi jūmín bàomíng dāng zhìyuànzhě .\n全 街道 共 有 五百 多 位 居民 报名 当 志愿者 。",
        options = listOf(
            "Quán jiēdào gòng yǒu wǔbǎi duō wèi jūmín bàomíng dāng zhìyuànzhě .\n全 街道 共 有 五百 多 位 居民 报名 当 志愿者 。",
            "Jīntiān tiānqì hěn lěng , qǐng duō chuān yì jiàn wàitào .\n今天 天气 很 冷 ， 请 多 穿 一 件 外套 。",
            "Tā zhèngzài chúfáng lǐ gěi jiārén zuò wǎnfàn .\n他 正在 厨房 里 给 家人 做 晚饭 。"
        ),
        audioToSpeak = "全街道共有五百多位居民报名当志愿者。"
    ),

    Exercise(
        id = "u97_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老年",
        targetPinyin = "lǎonián",
        targetTranslation = "lansia / usia lanjut",
        correctAnswer = "lansia / usia lanjut",
        audioToSpeak = "老年",
        pictureOptions = listOf(
            PictureOption("u97_s1_p2_opt7_1", "lansia / usia lanjut", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u97_s1_p2_opt7_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u97_s1_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u97_s1_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u97_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lansia / usia lanjut",
        sentenceWithBlank = "老年 (________)",
        targetHanzi = "老年",
        targetPinyin = "lǎonián",
        correctAnswer = "laonian",
        keyboardKeys = listOf("l", "a", "o", "n", "i", "e", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "老年"
    ),

    Exercise(
        id = "u97_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak warga peduli pada peningkatan kesejahteraan dan kesehatan kaum lansia.",
        targetHanzi = "越来越多 的 人 开始 关注 老年 群体 的 养老 福利 。",
        targetPinyin = "Yuèláiyuèduō de rén kāishǐ guānzhù lǎonián qúntǐ de yǎnglǎo fúlì .",
        wordChips = listOf("越来越多:Yuèláiyuèduō", "的:de", "人:rén", "开始:kāishǐ", "关注:guānzhù", "老年:lǎonián", "群体:qúntǐ", "的:de", "养老:yǎnglǎo", "福利:fúlì", "。:."),
        correctAnswer = "越来越多,的,人,开始,关注,老年,群体,的,养老,福利,。",
        audioToSpeak = "越来越多的人开始关注老年群体的养老福利。"
    ),

    Exercise(
        id = "u97_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s1_p2_m10_1", "共", "gòng", "keseluruhan"),
            MatchPairItem("u97_s1_p2_m10_2", "老年", "lǎonián", "warga lanjut usia"),
            MatchPairItem("u97_s1_p2_m10_3", "募捐", "mùjuān", "penggalangan dana"),
            MatchPairItem("u97_s1_p2_m10_4", "养老", "yǎnglǎo", "perawatan lansia")
        )
    )
)
