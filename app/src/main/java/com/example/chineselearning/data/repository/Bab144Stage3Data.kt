package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 144 (New HSK 5) — Stage 3: 气球, 轻重, 事物, 特征
val bab144Stage3Part1Exercises = listOf(
    Exercise(
        id = "u144_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气球",
        targetPinyin = "qìqiú",
        targetTranslation = "balon",
        correctAnswer = "balon",
        audioToSpeak = "气球",
        pictureOptions = listOf(
            PictureOption("u144_s3_p1_q1_o_1", "balon", "", R.drawable.art_etq_gift, true),
            PictureOption("u144_s3_p1_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u144_s3_p1_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s3_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u144_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轻重",
        targetPinyin = "qīngzhòng",
        targetTranslation = "ringan-berat / bobot",
        correctAnswer = "ringan-berat / bobot",
        audioToSpeak = "轻重",
        pictureOptions = listOf(
            PictureOption("u144_s3_p1_q2_o_1", "ringan-berat / bobot", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u144_s3_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u144_s3_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s3_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u144_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s3_p1_q3_1", "气球", "qìqiú", "balon"),
            MatchPairItem("u144_s3_p1_q3_2", "轻重", "qīngzhòng", "ringan-berat / bobot"),
            MatchPairItem("u144_s3_p1_q3_3", "彩色", "cǎisè", "berwarna-warni"),
            MatchPairItem("u144_s3_p1_q3_4", "分量", "fènliàng", "takaran / bobot")
        )
    ),

    Exercise(
        id = "u144_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "balon",
        sentenceWithBlank = "气球 (________)",
        targetHanzi = "气球",
        targetPinyin = "qìqiú",
        correctAnswer = "qiqiu",
        keyboardKeys = listOf("q", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "气球"
    ),

    Exercise(
        id = "u144_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ringan-berat / bobot",
        sentenceWithBlank = "轻重 (________)",
        targetHanzi = "轻重",
        targetPinyin = "qīngzhòng",
        correctAnswer = "qingzhong",
        keyboardKeys = listOf("q", "i", "n", "g", "z", "h", "o", "a", "e", "u", "b", "d"),
        audioToSpeak = "轻重"
    ),

    Exercise(
        id = "u144_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节日 的 广场 上 飘着 许多 五彩缤纷 的 气球 十分 热闹",
        targetPinyin = "Jiérì de guǎngchǎng shàng piāozhe xǔduō wǔcǎibīnfēn de qìqiú shífēn rènao",
        targetTranslation = "Di alun-alun saat hari raya melayang banyak balon warna-warni, suasananya sangat meriah.",
        options = listOf(
            "Di alun-alun saat hari raya melayang banyak balon warna-warni, suasananya sangat meriah.",
            "Di perpustakaan kota pada hari kerja suasana sangat tenang dan nyaman untuk membaca.",
            "Di pelabuhan nelayan pagi ini banyak perahu baru saja pulang membawa ikan segar.",
            "Di kebun sayur belakang rumah banyak tomat merah mulai siap dipetik minggu ini."
        ),
        correctAnswer = "Di alun-alun saat hari raya melayang banyak balon warna-warni, suasananya sangat meriah.",
        audioToSpeak = "节日的广场上飘着许多五彩缤纷的气球十分热闹。"
    ),

    Exercise(
        id = "u144_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "安排 工作 要 分清 轻重 缓急 先 把 最 重要 的 事 做好",
        targetPinyin = "Ānpái gōngzuò yào fēnqīng qīngzhòng huǎnjí xiān bǎ zuì zhòngyào de shì zuòhǎo",
        targetTranslation = "Mengatur pekerjaan harus membedakan bobot prioritas, selesaikan hal paling penting lebih dulu.",
        options = listOf(
            "Mengatur pekerjaan harus membedakan bobot prioritas, selesaikan hal paling penting lebih dulu.",
            "Menanam bunga di pot harus rajin menyiram setiap pagi agar daunnya tetap segar.",
            "Memasak sup ayam harus memakai api kecil agar kuahnya harum dan meresap sempurna.",
            "Berolahraga di taman harus memakai sepatu yang nyaman agar kaki tidak cepat pegal."
        ),
        correctAnswer = "Mengatur pekerjaan harus membedakan bobot prioritas, selesaikan hal paling penting lebih dulu.",
        audioToSpeak = "安排工作要分清轻重缓急先把最重要的事做好。"
    ),

    Exercise(
        id = "u144_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "搬 东西 前 先 掂量 一下 轻重 免得 闪着 腰",
        targetPinyin = "Bān dōngxi qián xiān diānliang yíxià qīngzhòng miǎnde shǎnzhe yāo",
        targetTranslation = "Sebelum mengangkat barang, timbang dulu ringan-beratnya agar pinggang tidak terkilir.",
        sentenceWithBlank = "Sebelum mengangkat barang, timbang dulu ________ agar pinggang tidak terkilir.",
        options = listOf("ringan-beratnya", "balonnya", "bentuknya", "cirinya"),
        correctAnswer = "ringan-beratnya",
        audioToSpeak = "搬东西前先掂量一下轻重免得闪着腰。"
    ),

    Exercise(
        id = "u144_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Balon udara panas itu perlahan naik tinggi ke angkasa.",
        targetHanzi = "热 气球 缓缓 升 上 了 天空",
        targetPinyin = "Rè qìqiú huǎnhuǎn shēng shàng le tiānkōng",
        wordChips = listOf("热:Rè", "气球:qìqiú", "缓缓:huǎnhuǎn", "升:shēng", "上:shàng", "了:le", "天空:tiānkōng"),
        correctAnswer = "热,气球,缓缓,升,上,了,天空",
        illustrationRes = 0,
        audioToSpeak = "热气球缓缓升上了天空。"
    ),

    Exercise(
        id = "u144_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Coba bandingkan ringan-beratnya kedua kotak kayu ini.",
        targetHanzi = "你 拎 一下 这 两 个 箱子 的 轻重",
        targetPinyin = "Nǐ līn yíxià zhè liǎng gè xiāngzi de qīngzhòng",
        wordChips = listOf("你:Nǐ", "拎:līn", "一下:yíxià", "这:zhè", "两:liǎng", "个:gè", "箱子:xiāngzi", "的:de", "轻重:qīngzhòng"),
        correctAnswer = "你,拎,一下,这,两,个,箱子,的,轻重",
        audioToSpeak = "你拎一下这两个箱子的轻重。"
    )
)

val bab144Stage3Part2Exercises = listOf(
    Exercise(
        id = "u144_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事物",
        targetPinyin = "shìwù",
        targetTranslation = "segala sesuatu / benda & hal",
        correctAnswer = "segala sesuatu / benda & hal",
        audioToSpeak = "事物",
        pictureOptions = listOf(
            PictureOption("u144_s3_p2_q1_o_1", "segala sesuatu / benda & hal", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u144_s3_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u144_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s3_p2_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u144_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特征",
        targetPinyin = "tèzhēng",
        targetTranslation = "ciri khas / karakteristik",
        correctAnswer = "ciri khas / karakteristik",
        audioToSpeak = "特征",
        pictureOptions = listOf(
            PictureOption("u144_s3_p2_q2_o_1", "ciri khas / karakteristik", "", R.drawable.art_work_clipboard, true),
            PictureOption("u144_s3_p2_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s3_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s3_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u144_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s3_p2_q3_1", "事物", "shìwù", "segala sesuatu"),
            MatchPairItem("u144_s3_p2_q3_2", "特征", "tèzhēng", "ciri khas"),
            MatchPairItem("u144_s3_p2_q3_3", "新鲜", "xīnxiān", "baru / segar"),
            MatchPairItem("u144_s3_p2_q3_4", "明显", "míngxiǎn", "jelas / mencolok")
        )
    ),

    Exercise(
        id = "u144_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segala sesuatu / benda & hal",
        sentenceWithBlank = "事物 (________)",
        targetHanzi = "事物",
        targetPinyin = "shìwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "事物"
    ),

    Exercise(
        id = "u144_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ciri khas / karakteristik",
        sentenceWithBlank = "特征 (________)",
        targetHanzi = "特征",
        targetPinyin = "tèzhēng",
        correctAnswer = "tezheng",
        keyboardKeys = listOf("t", "e", "z", "h", "n", "g", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "特征"
    ),

    Exercise(
        id = "u144_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 好奇心 能 让 我们 不断 发现 新鲜 事物 的 乐趣",
        targetPinyin = "Bǎochí hàoqíxīn néng ràng wǒmen búduàn fāxiàn xīnxiān shìwù de lèqù",
        targetTranslation = "Menjaga rasa ingin tahu membuat kita terus menemukan keseruan dari hal-hal baru.",
        options = listOf(
            "Menjaga rasa ingin tahu membuat kita terus menemukan keseruan dari hal-hal baru.",
            "Menjaga kebersihan dapur membuat suasana memasak setiap hari terasa lebih nyaman.",
            "Menjaga pola tidur teratur membuat tubuh tetap bugar saat bangun di pagi hari.",
            "Menjaga sikap sopan santun membuat pergaulan di lingkungan kerja semakin harmonis."
        ),
        correctAnswer = "Menjaga rasa ingin tahu membuat kita terus menemukan keseruan dari hal-hal baru.",
        audioToSpeak = "保持好奇心能让我们不断发现新鲜事物的乐趣。"
    ),

    Exercise(
        id = "u144_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每种 岩石 都 有 自己 独特 的 纹理 颜色 和 物理 特征",
        targetPinyin = "Měizhǒng yánshí dōu yǒu zìjǐ dútè de wénlǐ yánsè hé wùlǐ tèzhēng",
        targetTranslation = "Setiap jenis batuan memiliki tekstur, warna, dan ciri fisik yang unik tersendiri.",
        options = listOf(
            "Setiap jenis batuan memiliki tekstur, warna, dan ciri fisik yang unik tersendiri.",
            "Setiap kamar hotel memiliki jendela besar yang menghadap langsung ke taman kota.",
            "Setiap peserta lomba menerima botol minum ramah lingkungan dan peta jalur lari.",
            "Setiap restoran di jalan kuliner ini menyajikan hidangan hangat hingga larut malam."
        ),
        correctAnswer = "Setiap jenis batuan memiliki tekstur, warna, dan ciri fisik yang unik tersendiri.",
        audioToSpeak = "每种岩石都有自己独特的纹理颜色和物理特征。"
    ),

    Exercise(
        id = "u144_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 种 热带 植物 最 明显 的 特征 就是 叶片 宽大 翠绿",
        targetPinyin = "Zhè zhǒng rèdài zhíwù zuì míngxiǎn de tèzhēng jiùshì yèpiàn kuāndà cuìlǜ",
        targetTranslation = "Ciri khas paling mencolok dari tanaman tropis ini adalah daunnya yang lebar dan hijau segar.",
        sentenceWithBlank = "________ paling mencolok dari tanaman tropis ini adalah daunnya yang lebar dan hijau segar.",
        options = listOf("Ciri khas", "Ketebalan", "Berat", "Balon"),
        correctAnswer = "Ciri khas",
        audioToSpeak = "这种热带植物最明显的特征就是叶片宽大翠绿。"
    ),

    Exercise(
        id = "u144_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Segala sesuatu di alam semesta ini selalu terus berubah dan berkembang.",
        targetHanzi = "自然界 的 一切 事物 都 在 发展 变化",
        targetPinyin = "Zìránjiè de yíqiè shìwù dōu zài fāzhǎn biànhuà",
        wordChips = listOf("自然界:Zìránjiè", "的:de", "一切:yíqiè", "事物:shìwù", "都:dōu", "在:zài", "发展:fāzhǎn", "变化:biànhuà"),
        correctAnswer = "自然界,的,一切,事物,都,在,发展,变化",
        illustrationRes = 0,
        audioToSpeak = "自然界的一切事物都在发展变化。"
    ),

    Exercise(
        id = "u144_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jelaskan ciri khas utama dari bentuk geografis daerah ini.",
        targetHanzi = "请 介绍 这里 的 主要 地理 特征",
        targetPinyin = "Qǐng jièshào zhèlǐ de zhǔyào dìlǐ tèzhēng",
        wordChips = listOf("请:Qǐng", "介绍:jièshào", "这里:zhèlǐ", "的:de", "主要:zhǔyào", "地理:dìlǐ", "特征:tèzhēng"),
        correctAnswer = "请,介绍,这里,的,主要,地理,特征",
        audioToSpeak = "请介绍这里的主要地理特征。"
    )
)
