package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 137 (New HSK 5) — Stage 3: 升温, 四处, 四周, 天空
val bab137Stage3Part1Exercises = listOf(
    Exercise(
        id = "u137_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升温",
        targetPinyin = "shēngwēn",
        targetTranslation = "suhu naik / menghangat",
        correctAnswer = "suhu naik / menghangat",
        audioToSpeak = "升温",
        pictureOptions = listOf(
            PictureOption("u137_s3_p1_q1_o_1", "suhu naik / menghangat", "", R.drawable.art_weather_hot, true),
            PictureOption("u137_s3_p1_q1_o_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u137_s3_p1_q1_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u137_s3_p1_q1_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u137_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四处",
        targetPinyin = "sìchù",
        targetTranslation = "ke mana-mana / di segala penjuru",
        correctAnswer = "ke mana-mana / di segala penjuru",
        audioToSpeak = "四处",
        pictureOptions = listOf(
            PictureOption("u137_s3_p1_q2_o_1", "ke mana-mana / di segala penjuru", "", R.drawable.art_tour_travel, true),
            PictureOption("u137_s3_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u137_s3_p1_q2_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u137_s3_p1_q2_o_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u137_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s3_p1_q3_1", "升温", "shēngwēn", "suhu menghangat"),
            MatchPairItem("u137_s3_p1_q3_2", "四处", "sìchù", "ke mana-mana"),
            MatchPairItem("u137_s3_p1_q3_3", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u137_s3_p1_q3_4", "寻找", "xúnzhǎo", "mencari")
        )
    ),

    Exercise(
        id = "u137_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu naik / menghangat",
        sentenceWithBlank = "升温 (________)",
        targetHanzi = "升温",
        targetPinyin = "shēngwēn",
        correctAnswer = "shengwen",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "w", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "升温"
    ),

    Exercise(
        id = "u137_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke mana-mana / di segala penjuru",
        sentenceWithBlank = "四处 (________)",
        targetHanzi = "四处",
        targetPinyin = "sìchù",
        correctAnswer = "sichu",
        keyboardKeys = listOf("s", "i", "c", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "四处"
    ),

    Exercise(
        id = "u137_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 预报 说 下周 开始 明显 升温 大家 可以 换 春装 了",
        targetPinyin = "Tiānqì yùbào shuō xiàzhōu kāishǐ míngxiǎn shēngwēn dàjiā kěyǐ huàn chūnzhuāng le",
        targetTranslation = "Prakiraan cuaca mengatakan minggu depan suhu naik cukup terasa, semua orang bisa ganti baju musim semi.",
        options = listOf(
            "Prakiraan cuaca mengatakan minggu depan suhu naik cukup terasa, semua orang bisa ganti baju musim semi.",
            "Pengumuman stasiun mengatakan kereta menuju selatan akan berangkat sepuluh menit lagi.",
            "Guru olahraga mengatakan latihan lari pagi besok dipindahkan ke lapangan dalam ruangan.",
            "Dokter gizi mengatakan sarapan berprotein tinggi membantu menjaga fokus hingga siang hari."
        ),
        correctAnswer = "Prakiraan cuaca mengatakan minggu depan suhu naik cukup terasa, semua orang bisa ganti baju musim semi.",
        audioToSpeak = "天气预报说下周开始明显升温大家可以换春装了。"
    ),

    Exercise(
        id = "u137_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 来 了 公园 里 四处 都 是 鸟语花香 的 景象",
        targetPinyin = "Chūntiān lái le gōngyuán lǐ sìchù dōu shì niǎoyǔhuāxiāng de jǐngxiàng",
        targetTranslation = "Musim semi telah tiba, di segala penjuru taman dipenuhi kicau burung dan harum bunga.",
        options = listOf(
            "Musim semi telah tiba, di segala penjuru taman dipenuhi kicau burung dan harum bunga.",
            "Jam istirahat telah tiba, para karyawan mulai makan siang bersama di kantin lantai satu.",
            "Akhir pekan telah tiba, jalan menuju kawasan wisata pantai mulai padat kendaraan.",
            "Malam hari telah tiba, lampu-lampu kota menyala terang memantul di permukaan sungai."
        ),
        correctAnswer = "Musim semi telah tiba, di segala penjuru taman dipenuhi kicau burung dan harum bunga.",
        audioToSpeak = "春天来了公园里四处都是鸟语花香的景象。"
    ),

    Exercise(
        id = "u137_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 几 天 持续 升温 河 面 上 的 冰 已经 全部 融化 了",
        targetPinyin = "Zhè jǐ tiān chíxù shēngwēn hé miàn shàng de bīng yǐjīng quánbù rónghuà le",
        targetTranslation = "Beberapa hari ini suhu terus menghangat, es di permukaan sungai sudah mencair seluruhnya.",
        sentenceWithBlank = "Beberapa hari ini suhu terus ________, es di permukaan sungai sudah mencair seluruhnya.",
        options = listOf("menghangat", "masuk angin", "menunggu", "menceritakan"),
        correctAnswer = "menghangat",
        audioToSpeak = "这几天持续升温河面上的冰已经全部融化了。"
    ),

    Exercise(
        id = "u137_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia berkeliling ke mana-mana mencari buku langka tersebut.",
        targetHanzi = "他 四处 寻找 那 本 珍贵 的 书",
        targetPinyin = "Tā sìchù xúnzhǎo nà běn zhēnguì de shū",
        wordChips = listOf("他:Tā", "四处:sìchù", "寻找:xúnzhǎo", "那:nà", "本:běn", "珍贵:zhēnguì", "的:de", "书:shū"),
        correctAnswer = "他,四处,寻找,那,本,珍贵,的,书",
        illustrationRes = 0,
        audioToSpeak = "他四处寻找那本珍贵的书。"
    ),

    Exercise(
        id = "u137_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok suhu udara akan naik sekitar lima derajat.",
        targetHanzi = "明天 白天 气温 会 明显 升温",
        targetPinyin = "Míngtiān báitiān qìwēn huì míngxiǎn shēngwēn",
        wordChips = listOf("明天:Míngtiān", "白天:báitiān", "气温:qìwēn", "会:huì", "明显:míngxiǎn", "升温:shēngwēn"),
        correctAnswer = "明天,白天,气温,会,明显,升温",
        audioToSpeak = "明天白天气温会明显升温。"
    )
)

val bab137Stage3Part2Exercises = listOf(
    Exercise(
        id = "u137_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四周",
        targetPinyin = "sìzhōu",
        targetTranslation = "sekeliling / sekitar",
        correctAnswer = "sekeliling / sekitar",
        audioToSpeak = "四周",
        pictureOptions = listOf(
            PictureOption("u137_s3_p2_q1_o_1", "sekeliling / sekitar", "", R.drawable.art_pos_out, true),
            PictureOption("u137_s3_p2_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s3_p2_q1_o_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u137_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天空",
        targetPinyin = "tiānkōng",
        targetTranslation = "langit",
        correctAnswer = "langit",
        audioToSpeak = "天空",
        pictureOptions = listOf(
            PictureOption("u137_s3_p2_q2_o_1", "langit", "", R.drawable.art_weather_sunny, true),
            PictureOption("u137_s3_p2_q2_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u137_s3_p2_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u137_s3_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u137_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s3_p2_q3_1", "四周", "sìzhōu", "sekeliling"),
            MatchPairItem("u137_s3_p2_q3_2", "天空", "tiānkōng", "langit"),
            MatchPairItem("u137_s3_p2_q3_3", "青山", "qīngshān", "gunung hijau"),
            MatchPairItem("u137_s3_p2_q3_4", "蓝天", "lántiān", "langit biru")
        )
    ),

    Exercise(
        id = "u137_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekeliling / sekitar",
        sentenceWithBlank = "四周 (________)",
        targetHanzi = "四周",
        targetPinyin = "sìzhōu",
        correctAnswer = "sizhou",
        keyboardKeys = listOf("s", "i", "z", "h", "o", "u", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "四周"
    ),

    Exercise(
        id = "u137_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langit",
        sentenceWithBlank = "天空 (________)",
        targetHanzi = "天空",
        targetPinyin = "tiānkōng",
        correctAnswer = "tiankong",
        keyboardKeys = listOf("t", "i", "a", "n", "k", "o", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "天空"
    ),

    Exercise(
        id = "u137_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 安静 的 小 村庄 四周 环绕 着 郁郁葱葱 的 青山",
        targetPinyin = "Zhè zuò ānjìng de xiǎo cūnzhuāng sìzhōu huánrào zhe yùyùcōngcōng de qīngshān",
        targetTranslation = "Desa kecil yang tenang ini dikelilingi pegunungan hijau yang rimbun di sekelilingnya.",
        options = listOf(
            "Desa kecil yang tenang ini dikelilingi pegunungan hijau yang rimbun di sekelilingnya.",
            "Toko roti yang harum ini menjual roti gandum hangat setiap pagi sejak pukul enam.",
            "Perpustakaan yang luas ini menyediakan ruang belajar kelompok di lantai tiga.",
            "Kereta cepat yang nyaman ini menempuh jarak antar kota dalam waktu kurang dari dua jam."
        ),
        correctAnswer = "Desa kecil yang tenang ini dikelilingi pegunungan hijau yang rimbun di sekelilingnya.",
        audioToSpeak = "这座安静的小村庄四周环绕着郁郁葱葱的青山。"
    ),

    Exercise(
        id = "u137_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暴雨 过后 天空 格外 蔚蓝 东边 还 挂着 一 道 彩虹",
        targetPinyin = "Bàoyǔ guòhòu tiānkōng géwài wèilán dōngbiān hái guàzhe yí dào cǎihóng",
        targetTranslation = "Setelah hujan badai, langit tampak luar biasa biru dan di timur terbentang sebuah pelangi.",
        options = listOf(
            "Setelah hujan badai, langit tampak luar biasa biru dan di timur terbentang sebuah pelangi.",
            "Setelah rapat tahunan, seluruh tim makan malam bersama merayakan pencapaian tahun ini.",
            "Setelah berlatih vokal, suara paduan suara sekolah terdengar semakin harmonis dan merdu.",
            "Setelah beristirahat cukup, tubuh terasa jauh lebih segar untuk memulai aktivitas pagi."
        ),
        correctAnswer = "Setelah hujan badai, langit tampak luar biasa biru dan di timur terbentang sebuah pelangi.",
        audioToSpeak = "暴雨过后天空格外蔚蓝东边还挂着一道彩虹。"
    ),

    Exercise(
        id = "u137_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晴朗 的 夏夜 抬头 仰望 天空 能 看到 满天 繁星",
        targetPinyin = "Qínglǎng de xiàyè táitóu yǎngwàng tiānkōng néng kàndào mǎntiān fánxīng",
        targetTranslation = "Di malam musim panas yang cerah, menengadah menatap langit bisa melihat ribuan bintang.",
        sentenceWithBlank = "Di malam musim panas yang cerah, menengadah menatap ________ bisa melihat ribuan bintang.",
        options = listOf("langit", "baterai", "kuartal", "es krim"),
        correctAnswer = "langit",
        audioToSpeak = "晴朗的夏夜抬头仰望天空能看到满天繁星。"
    ),

    Exercise(
        id = "u137_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sekeliling danau ditanami banyak pohon willow yang rindang.",
        targetHanzi = "湖 的 四周 种 满 了 绿树",
        targetPinyin = "Hú de sìzhōu zhòng mǎn le lǜshù",
        wordChips = listOf("湖:Hú", "的:de", "四周:sìzhōu", "种:zhòng", "满:mǎn", "了:le", "绿树:lǜshù"),
        correctAnswer = "湖,的,四周,种,满,了,绿树",
        illustrationRes = 0,
        audioToSpeak = "湖的四周种满了绿树。"
    ),

    Exercise(
        id = "u137_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awan putih melayang perlahan di langit yang biru cerah.",
        targetHanzi = "蔚蓝 的 天空 飘着 几 朵 白云",
        targetPinyin = "Wèilán de tiānkōng piāozhe jǐ duǒ báiyún",
        wordChips = listOf("蔚蓝:Wèilán", "的:de", "天空:tiānkōng", "飘着:piāozhe", "几:jǐ", "朵:duǒ", "白云:báiyún"),
        correctAnswer = "蔚蓝,的,天空,飘着,几,朵,白云",
        audioToSpeak = "蔚蓝的天空飘着几朵白云。"
    )
)
