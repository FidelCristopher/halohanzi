package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage4Part1Exercises = listOf(
    Exercise(
        id = "u166_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建筑",
        targetPinyin = "jiànzhù",
        targetTranslation = "bangunan / arsitektur",
        correctAnswer = "bangunan / arsitektur",
        audioToSpeak = "建筑",
        pictureOptions = listOf(
            PictureOption("u166_s4_p1_opt1_1", "bangunan / arsitektur", "", R.drawable.art_tour_hotel, true),
            PictureOption("u166_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u166_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u166_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u166_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路人",
        targetPinyin = "lùrén",
        targetTranslation = "pejalan kaki",
        correctAnswer = "pejalan kaki",
        audioToSpeak = "路人",
        pictureOptions = listOf(
            PictureOption("u166_s4_p1_opt2_1", "pejalan kaki", "", R.drawable.art_person_single, true),
            PictureOption("u166_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u166_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u166_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u166_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s4_p1_m3_1", "建筑", "jiànzhù", "bangunan / arsitektur"),
            MatchPairItem("u166_s4_p1_m3_2", "路人", "lùrén", "pejalan kaki"),
            MatchPairItem("u166_s4_p1_m3_3", "迷路", "mílù", "tersesat"),
            MatchPairItem("u166_s4_p1_m3_4", "区域", "qūyù", "kawasan / wilayah")
        )
    ),

    Exercise(
        id = "u166_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangunan / arsitektur",
        sentenceWithBlank = "建筑 (________)",
        targetHanzi = "建筑",
        targetPinyin = "jiànzhù",
        correctAnswer = "jianzhu",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "h", "u", "l", "r", "e", "m", "q"),
        audioToSpeak = "建筑"
    ),

    Exercise(
        id = "u166_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pejalan kaki",
        sentenceWithBlank = "路人 (________)",
        targetHanzi = "路人",
        targetPinyin = "lùrén",
        correctAnswer = "luren",
        keyboardKeys = listOf("l", "u", "r", "e", "n", "j", "i", "a", "z", "h", "m", "q"),
        audioToSpeak = "路人"
    ),

    Exercise(
        id = "u166_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 历史 建筑 融合 了 东方 与 西方 的 艺术 风格 。",
        targetPinyin = "Zhè zuò lìshǐ jiànzhù rónghé le dōngfāng yǔ xīfāng de yìshù fēnggé .",
        targetTranslation = "Bangunan bersejarah ini memadukan gaya seni Timur dan Barat.",
        correctAnswer = "Zhè zuò lìshǐ jiànzhù rónghé le dōngfāng yǔ xīfāng de yìshù fēnggé .\n这 座 历史 建筑 融合 了 东方 与 西方 的 艺术 风格 。",
        options = listOf(
            "Zhè zuò lìshǐ jiànzhù rónghé le dōngfāng yǔ xīfāng de yìshù fēnggé .\n这 座 历史 建筑 融合 了 东方 与 西方 的 艺术 风格 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "这座历史建筑融合了东方与西方的艺术风格。"
    ),

    Exercise(
        id = "u166_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "一 位 热心 的 路人 主动 为 游客 指明 了 地铁站 方向 。",
        targetPinyin = "Yí wèi rèxīn de lùrén zhǔdòng wèi yóukè zhǐmíng le dìtiězhàn fāngxiàng .",
        targetTranslation = "Seorang pejalan kaki yang ramah dengan sukarela menunjukkan arah stasiun metro kepada wisatawan.",
        correctAnswer = "Yí wèi rèxīn de lùrén zhǔdòng wèi yóukè zhǐmíng le dìtiězhàn fāngxiàng .\n一 位 热心 的 路人 主动 为 游客 指明 了 地铁站 方向 。",
        options = listOf(
            "Yí wèi rèxīn de lùrén zhǔdòng wèi yóukè zhǐmíng le dìtiězhàn fāngxiàng .\n一 位 热心 的 路人 主动 为 游客 指明 了 地铁站 方向 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "一位热心的路人主动为游客指明了地铁站方向。"
    ),

    Exercise(
        id = "u166_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Arsitektur kayu kuno ini telah berdiri kokoh selama lebih dari tiga ratus tahun.",
        targetHanzi = "这 座 古代 木 建筑 已 有 三百 年 历史 。",
        targetPinyin = "Zhè zuò gǔdài mù jiànzhù yǐ yǒu sānbǎi nián lìshǐ .",
        wordChips = listOf("这:Zhè", "座:zuò", "古代:gǔdài", "木:mù", "建筑:jiànzhù", "已:yǐ", "有:yǒu", "三百:sānbǎi", "年:nián", "历史:lìshǐ", "。:."),
        correctAnswer = "这,座,古代,木,建筑,已,有,三百,年,历史,。",
        illustrationRes = 0,
        audioToSpeak = "这座古代木建筑已有三百年历史。"
    ),

    Exercise(
        id = "u166_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mahasiswa jurusan arsitektur itu sedang menggambar sketsa gedung budaya.",
        targetHanzi = "建筑 专业 的 学生 正在 画 场馆 草图 。",
        targetPinyin = "Jiànzhù zhuānyè de xuésheng zhèngzài huà chǎngguǎn cǎotú .",
        wordChips = listOf("建筑:Jiànzhù", "专业:zhuānyè", "的:de", "学生:xuésheng", "正在:zhèngzài", "画:huà", "场馆:chǎngguǎn", "草图:cǎotú", "。:."),
        correctAnswer = "建筑,专业,的,学生,正在,画,场馆,草图,。",
        audioToSpeak = "建筑专业的学生正在画场馆草图。"
    ),

    Exercise(
        id = "u166_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lampu jalan yang terang membuat para pejalan kaki merasa aman di malam hari.",
        targetHanzi = "明亮 的 路灯 让 夜间 路人 倍感 安心 。",
        targetPinyin = "Míngliàng de lùdēng ràng yèjiān lùrén bèigǎn ānxīn .",
        wordChips = listOf("明亮:Míngliàng", "的:de", "路灯:lùdēng", "让:ràng", "夜间:yèjiān", "路人:lùrén", "倍感:bèigǎn", "安心:ānxīn", "。:."),
        correctAnswer = "明亮,的,路灯,让,夜间,路人,倍感,安心,。",
        audioToSpeak = "明亮的路灯让夜间路人倍感安心。"
    )
)

val bab166Stage4Part2Exercises = listOf(
    Exercise(
        id = "u166_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷路",
        targetPinyin = "mílù",
        targetTranslation = "tersesat",
        correctAnswer = "tersesat",
        audioToSpeak = "迷路",
        pictureOptions = listOf(
            PictureOption("u166_s4_p2_opt1_1", "tersesat", "", R.drawable.art_log_question, true),
            PictureOption("u166_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u166_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u166_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u166_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区域",
        targetPinyin = "qūyù",
        targetTranslation = "kawasan / wilayah",
        correctAnswer = "kawasan / wilayah",
        audioToSpeak = "区域",
        pictureOptions = listOf(
            PictureOption("u166_s4_p2_opt2_1", "kawasan / wilayah", "", R.drawable.art_tour_travel, true),
            PictureOption("u166_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u166_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u166_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u166_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s4_p2_m3_1", "迷路", "mílù", "tersesat"),
            MatchPairItem("u166_s4_p2_m3_2", "区域", "qūyù", "kawasan / wilayah"),
            MatchPairItem("u166_s4_p2_m3_3", "建筑", "jiànzhù", "bangunan / arsitektur"),
            MatchPairItem("u166_s4_p2_m3_4", "路人", "lùrén", "pejalan kaki")
        )
    ),

    Exercise(
        id = "u166_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersesat",
        sentenceWithBlank = "迷路 (________)",
        targetHanzi = "迷路",
        targetPinyin = "mílù",
        correctAnswer = "milu",
        keyboardKeys = listOf("m", "i", "l", "u", "q", "y", "j", "a", "n", "z", "h", "r"),
        audioToSpeak = "迷路"
    ),

    Exercise(
        id = "u166_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kawasan / wilayah",
        sentenceWithBlank = "区域 (________)",
        targetHanzi = "区域",
        targetPinyin = "qūyù",
        correctAnswer = "quyu",
        keyboardKeys = listOf("q", "u", "y", "m", "i", "l", "j", "a", "n", "z", "h", "r"),
        audioToSpeak = "区域"
    ),

    Exercise(
        id = "u166_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 有 清晰 的 地图 导航 ， 游客 很 少 会 迷路 。",
        targetPinyin = "Yīnwèi yǒu qīngxī de dìtú dǎoháng , yóukè hěn shǎo huì mílù .",
        targetTranslation = "Karena ada navigasi peta yang jelas, wisatawan jarang sekali tersesat.",
        correctAnswer = "Yīnwèi yǒu qīngxī de dìtú dǎoháng , yóukè hěn shǎo huì mílù .\n因为 有 清晰 的 地图 导航 ， 游客 很 少 会 迷路 。",
        options = listOf(
            "Yīnwèi yǒu qīngxī de dìtú dǎoháng , yóukè hěn shǎo huì mílù .\n因为 有 清晰 的 地图 导航 ， 游客 很 少 会 迷路 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "因为有清晰的地图导航，游客很少会迷路。"
    ),

    Exercise(
        id = "u166_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 片 生态 保护 区域 禁止 任何 工业 污染 排放 。",
        targetPinyin = "Zhè piàn shēngtài bǎohù qūyù jìnzhǐ rènhé gōngyè wūrǎn páifàng .",
        targetTranslation = "Kawasan konservasi ekologi ini melarang segala bentuk pembuangan limbah industri.",
        correctAnswer = "Zhè piàn shēngtài bǎohù qūyù jìnzhǐ rènhé gōngyè wūrǎn páifàng .\n这 片 生态 保护 区域 禁止 任何 工业 污染 排放 。",
        options = listOf(
            "Zhè piàn shēngtài bǎohù qūyù jìnzhǐ rènhé gōngyè wūrǎn páifàng .\n这 片 生态 保护 区域 禁止 任何 工业 污染 排放 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这片生态保护区域禁止任何工业污染排放。"
    ),

    Exercise(
        id = "u166_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika tersesat di dalam taman besar, Anda bisa melihat papan petunjuk di persimpangan.",
        targetHanzi = "在 公园 里 迷路 时 可以 查看 路牌 。",
        targetPinyin = "Zài gōngyuán lǐ mílù shí kěyǐ chákàn lùpái .",
        wordChips = listOf("在:Zài", "公园:gōngyuán", "里:lǐ", "迷路:mílù", "时:shí", "可以:kěyǐ", "查看:chákàn", "路牌:lùpái", "。:."),
        correctAnswer = "在,公园,里,迷路,时,可以,查看,路牌,。",
        illustrationRes = 0,
        audioToSpeak = "在公园里迷路时可以查看路牌。"
    ),

    Exercise(
        id = "u166_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berjalan di hutan pegunungan berkabut sangat mudah tersesat jika tidak berhati-hati.",
        targetHanzi = "大雾 天 在 山林 行走 很 容易 迷路 。",
        targetPinyin = "Dàwù tiān zài shānlín xíngzǒu hěn róngyì mílù .",
        wordChips = listOf("大雾:Dàwù", "天:tiān", "在:zài", "山林:shānlín", "行走:xíngzǒu", "很:hěn", "容易:róngyì", "迷路:mílù", "。:."),
        correctAnswer = "大雾,天,在,山林,行走,很,容易,迷路,。",
        audioToSpeak = "大雾天在山林行走很容易迷路。"
    ),

    Exercise(
        id = "u166_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawasan ini direncanakan menjadi pusat budaya dan taman bacaan warga.",
        targetHanzi = "这 个 区域 规划 为 市民 文化 公园 。",
        targetPinyin = "Zhè ge qūyù guīhuà wéi shìmín wénhuà gōngyuán .",
        wordChips = listOf("这:Zhè", "个:ge", "区域:qūyù", "规划:guīhuà", "为:wéi", "市民:shìmín", "文化:wénhuà", "公园:gōngyuán", "。:."),
        correctAnswer = "这,个,区域,规划,为,市民,文化,公园,。",
        audioToSpeak = "这个区域规划为市民文化公园。"
    )
)
