package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 134 (New HSK 5) — Stage 2: 成长, 冲, 代, 浇
val bab134Stage2Part1Exercises = listOf(
    Exercise(
        id = "u134_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成长",
        targetPinyin = "chéngzhǎng",
        targetTranslation = "tumbuh dewasa / berkembang",
        correctAnswer = "tumbuh dewasa / berkembang",
        audioToSpeak = "成长",
        pictureOptions = listOf(
            PictureOption("u134_s2_p1_q1_o_1", "tumbuh dewasa / berkembang", "", R.drawable.art_body_height, true),
            PictureOption("u134_s2_p1_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s2_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s2_p1_q1_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u134_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        targetTranslation = "menyeduh / membilas / menerjang",
        correctAnswer = "menyeduh / membilas / menerjang",
        audioToSpeak = "冲",
        pictureOptions = listOf(
            PictureOption("u134_s2_p1_q2_o_1", "menyeduh / membilas / menerjang", "", R.drawable.art_food_water, true),
            PictureOption("u134_s2_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u134_s2_p1_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u134_s2_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u134_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s2_p1_q3_1", "成长", "chéngzhǎng", "tumbuh berkembang"),
            MatchPairItem("u134_s2_p1_q3_2", "冲", "chōng", "menyeduh / membilas"),
            MatchPairItem("u134_s2_p1_q3_3", "过程", "guòchéng", "proses"),
            MatchPairItem("u134_s2_p1_q3_4", "咖啡", "kāfēi", "kopi")
        )
    ),

    Exercise(
        id = "u134_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh dewasa / berkembang",
        sentenceWithBlank = "成长 (________)",
        targetHanzi = "成长",
        targetPinyin = "chéngzhǎng",
        correctAnswer = "chengzhang",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "成长"
    ),

    Exercise(
        id = "u134_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeduh / membilas / menerjang",
        sentenceWithBlank = "冲 (________)",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        correctAnswer = "chong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "冲"
    ),

    Exercise(
        id = "u134_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 在 充满 爱 的 环境 里 能够 健康 快乐 地 成长",
        targetPinyin = "Háizi zài chōngmǎn ài de huánjìng lǐ nénggòu jiànkāng kuàilè de chéngzhǎng",
        targetTranslation = "Anak-anak dapat tumbuh sehat dan bahagia di lingkungan yang penuh kasih sayang.",
        options = listOf(
            "Anak-anak dapat tumbuh sehat dan bahagia di lingkungan yang penuh kasih sayang.",
            "Wisatawan dapat menikmati pemandangan laut yang indah dari balkon hotel ini.",
            "Pelajar dapat meminjam berbagai buku referensi gratis di perpustakaan kota.",
            "Warga dapat menggunakan jalur pejalan kaki baru untuk menuju stasiun kereta."
        ),
        correctAnswer = "Anak-anak dapat tumbuh sehat dan bahagia di lingkungan yang penuh kasih sayang.",
        audioToSpeak = "孩子在充满爱的环境里能够健康快乐地成长。"
    ),

    Exercise(
        id = "u134_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 起床 后 我 习惯 先 冲 一 杯 热 咖啡 提神",
        targetPinyin = "Zǎoshang qǐchuáng hòu wǒ xíguàn xiān chōng yì bēi rè kāfēi tíshén",
        targetTranslation = "Setelah bangun pagi, saya terbiasa menyeduh secangkir kopi panas dulu agar segar.",
        options = listOf(
            "Setelah bangun pagi, saya terbiasa menyeduh secangkir kopi panas dulu agar segar.",
            "Setelah pulang kerja, ia terbiasa berjalan kaki setengah jam mengelilingi taman.",
            "Setelah makan malam, keluarga kami terbiasa berbincang santai di ruang tamu.",
            "Setelah selesai berolahraga, dokter menyarankan minum air hangat secukupnya."
        ),
        correctAnswer = "Setelah bangun pagi, saya terbiasa menyeduh secangkir kopi panas dulu agar segar.",
        audioToSpeak = "早上起床后我习惯先冲一杯热咖啡提神。"
    ),

    Exercise(
        id = "u134_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "挫折 虽然 令人 难过 但 也 能 加速 我们 的 成长",
        targetPinyin = "Cuòzhé suīrán lìngrén nánguò dàn yě néng jiāsù wǒmen de chéngzhǎng",
        targetTranslation = "Kegagalan memang membuat sedih, tetapi juga bisa mempercepat pertumbuhan kita.",
        sentenceWithBlank = "Kegagalan memang membuat sedih, tetapi juga bisa mempercepat ________ kita.",
        options = listOf("pertumbuhan", "generasi", "usia", "nasib"),
        correctAnswer = "pertumbuhan",
        audioToSpeak = "挫折虽然令人难过但也能加速我们的成长。"
    ),

    Exercise(
        id = "u134_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bilas piring-piring ini sekali lagi dengan air bersih.",
        targetHanzi = "请 用 清水 把 盘子 再 冲 一遍",
        targetPinyin = "Qǐng yòng qīngshuǐ bǎ pánzi zài chōng yíbiàn",
        wordChips = listOf("请:Qǐng", "用:yòng", "清水:qīngshuǐ", "把:bǎ", "盘子:pánzi", "再:zài", "冲:chōng", "一遍:yíbiàn"),
        correctAnswer = "请,用,清水,把,盘子,再,冲,一遍",
        illustrationRes = 0,
        audioToSpeak = "请用清水把盘子再冲一遍。"
    ),

    Exercise(
        id = "u134_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap pengalaman baru membantu kita terus bertumbuh.",
        targetHanzi = "每 一 次 经历 都 让 我们 不断 成长",
        targetPinyin = "Měi yí cì jīnglì dōu ràng wǒmen búduàn chéngzhǎng",
        wordChips = listOf("每:Měi", "一:yí", "次:cì", "经历:jīnglì", "都:dōu", "让:ràng", "我们:wǒmen", "不断:búduàn", "成长:chéngzhǎng"),
        correctAnswer = "每,一,次,经历,都,让,我们,不断,成长",
        audioToSpeak = "每一次经历都让我们不断成长。"
    )
)

val bab134Stage2Part2Exercises = listOf(
    Exercise(
        id = "u134_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代",
        targetPinyin = "dài",
        targetTranslation = "generasi / menggantikan",
        correctAnswer = "generasi / menggantikan",
        audioToSpeak = "代",
        pictureOptions = listOf(
            PictureOption("u134_s2_p2_q1_o_1", "generasi / menggantikan", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u134_s2_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s2_p2_q1_o_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u134_s2_p2_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u134_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浇",
        targetPinyin = "jiāo",
        targetTranslation = "menyiram",
        correctAnswer = "menyiram",
        audioToSpeak = "浇",
        pictureOptions = listOf(
            PictureOption("u134_s2_p2_q2_o_1", "menyiram", "", R.drawable.art_nature_flower, true),
            PictureOption("u134_s2_p2_q2_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s2_p2_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u134_s2_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u134_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s2_p2_q3_1", "代", "dài", "generasi / mewakili"),
            MatchPairItem("u134_s2_p2_q3_2", "浇", "jiāo", "menyiram"),
            MatchPairItem("u134_s2_p2_q3_3", "花草", "huācǎo", "tanaman hias"),
            MatchPairItem("u134_s2_p2_q3_4", "问候", "wènhòu", "salam")
        )
    ),

    Exercise(
        id = "u134_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "generasi / menggantikan",
        sentenceWithBlank = "代 (________)",
        targetHanzi = "代",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "代"
    ),

    Exercise(
        id = "u134_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyiram",
        sentenceWithBlank = "浇 (________)",
        targetHanzi = "浇",
        targetPinyin = "jiāo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "浇"
    ),

    Exercise(
        id = "u134_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 代 我 向 你 父母 转达 诚挚 的 节日 问候",
        targetPinyin = "Qǐng dài wǒ xiàng nǐ fùmǔ zhuǎndá chéngzhì de jiérì wènhòu",
        targetTranslation = "Tolong sampaikan salam hari raya yang tulus dariku kepada kedua orang tuamu.",
        options = listOf(
            "Tolong sampaikan salam hari raya yang tulus dariku kepada kedua orang tuamu.",
            "Tolong letakkan paket buku ini di atas meja kerja sebelum rapat dimulai.",
            "Tolong periksa kembali jadwal penerbangan besok pagi agar tidak ketinggalan.",
            "Tolong matikan lampu ruang tamu sebelum pergi tidur malam ini."
        ),
        correctAnswer = "Tolong sampaikan salam hari raya yang tulus dariku kepada kedua orang tuamu.",
        audioToSpeak = "请代我向你父母转达诚挚的节日问候。"
    ),

    Exercise(
        id = "u134_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 每天 清晨 都 会 给 阳台 上 的 盆栽 浇 水",
        targetPinyin = "Nǎinai měitiān qīngchén dōu huì gěi yángtái shàng de pénzāi jiāo shuǐ",
        targetTranslation = "Nenek setiap pagi buta selalu menyiram tanaman pot di balkon.",
        options = listOf(
            "Nenek setiap pagi buta selalu menyiram tanaman pot di balkon.",
            "Kakek setiap sore selalu membaca koran sambil minum teh di teras.",
            "Adik setiap akhir pekan selalu berlatih menggambar pemandangan di kamarnya.",
            "Ibu setiap hari Minggu selalu memasak sup hangat kesukaan seluruh keluarga."
        ),
        correctAnswer = "Nenek setiap pagi buta selalu menyiram tanaman pot di balkon.",
        audioToSpeak = "奶奶每天清晨都会给阳台上的盆栽浇水。"
    ),

    Exercise(
        id = "u134_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天气 干燥 记着 隔 两 天 给 院子 里 的 花 浇 水",
        targetPinyin = "Tiānqì gānzào jìzhe gé liǎng tiān gěi yuànzi lǐ de huā jiāo shuǐ",
        targetTranslation = "Cuaca sedang kering, ingatlah menyiram bunga di halaman setiap dua hari sekali.",
        sentenceWithBlank = "Cuaca sedang kering, ingatlah ________ bunga di halaman setiap dua hari sekali.",
        options = listOf("menyiram", "memperpanjang", "membilas", "tumbuh"),
        correctAnswer = "menyiram",
        audioToSpeak = "天气干燥记着隔两天给院子里的花浇水。"
    ),

    Exercise(
        id = "u134_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap generasi memiliki tantangan dan impiannya masing-masing.",
        targetHanzi = "每 一 代 人 都 有 自己 的 梦想",
        targetPinyin = "Měi yí dài rén dōu yǒu zìjǐ de mèngxiǎng",
        wordChips = listOf("每:Měi", "一:yí", "代:dài", "人:rén", "都:dōu", "有:yǒu", "自己:zìjǐ", "的:de", "梦想:mèngxiǎng"),
        correctAnswer = "每,一,代,人,都,有,自己,的,梦想",
        illustrationRes = 0,
        audioToSpeak = "每一代人都有自己的梦想。"
    ),

    Exercise(
        id = "u134_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat saya pergi dinas, tetangga membantu menyiram tanaman.",
        targetHanzi = "我 出差 时 邻居 帮忙 给 花 浇 水",
        targetPinyin = "Wǒ chūchāi shí línjū bāngmáng gěi huā jiāo shuǐ",
        wordChips = listOf("我:Wǒ", "出差:chūchāi", "时:shí", "邻居:línjū", "帮忙:bāngmáng", "给:gěi", "花:huā", "浇:jiāo", "水:shuǐ"),
        correctAnswer = "我,出差,时,邻居,帮忙,给,花,浇,水",
        audioToSpeak = "我出差时邻居帮忙给花浇水。"
    )
)
