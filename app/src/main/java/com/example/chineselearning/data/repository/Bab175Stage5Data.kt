package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage5Part1Exercises = listOf(
    Exercise(
        id = "u175_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外观",
        targetPinyin = "wàiguān",
        targetTranslation = "tampilan luar",
        correctAnswer = "tampilan luar",
        audioToSpeak = "外观",
        pictureOptions = listOf(
            PictureOption("u175_s5_p1_opt1_1", "tampilan luar", "", R.drawable.art_fam_home, true),
            PictureOption("u175_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u175_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u175_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u175_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外婆",
        targetPinyin = "wàipó",
        targetTranslation = "nenek (dari ibu)",
        correctAnswer = "nenek (dari ibu)",
        audioToSpeak = "外婆",
        pictureOptions = listOf(
            PictureOption("u175_s5_p1_opt2_1", "nenek (dari ibu)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u175_s5_p1_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u175_s5_p1_opt2_3", "ayah", "", R.drawable.art_fam_father, false),
            PictureOption("u175_s5_p1_opt2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    Exercise(
        id = "u175_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s5_p1_m3_1", "外观", "wàiguān", "tampilan luar"),
            MatchPairItem("u175_s5_p1_m3_2", "外婆", "wàipó", "nenek (dari ibu)"),
            MatchPairItem("u175_s5_p1_m3_3", "游览", "yóulǎn", "berwisata / jalan-jalan"),
            MatchPairItem("u175_s5_p1_m3_4", "中外", "zhōngwài", "Tiongkok dan luar negeri")
        )
    ),

    Exercise(
        id = "u175_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampilan luar",
        sentenceWithBlank = "外观 (________)",
        targetHanzi = "外观",
        targetPinyin = "wàiguān",
        correctAnswer = "waiguan",
        keyboardKeys = listOf("w", "a", "i", "g", "u", "n", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "外观"
    ),

    Exercise(
        id = "u175_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nenek (dari ibu)",
        sentenceWithBlank = "外婆 (________)",
        targetHanzi = "外婆",
        targetPinyin = "wàipó",
        correctAnswer = "waipo",
        keyboardKeys = listOf("w", "a", "i", "p", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "外婆"
    ),

    Exercise(
        id = "u175_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 款 新 相机 的 外观 设计 既 复古 又 时尚 。",
        targetPinyin = "Zhè kuǎn xīn xiàngjī de wàiguān shèjì jì fùgǔ yòu shíshàng .",
        targetTranslation = "Desain tampilan luar kamera baru ini klasik sekaligus modis.",
        correctAnswer = "Desain tampilan luar kamera baru ini klasik sekaligus modis.",
        audioToSpeak = "这款新相机的外观设计既复古又时尚。",
        options = listOf(
            "Desain tampilan luar kamera baru ini klasik sekaligus modis.",
            "Masakan buatan nenek selalu membuat saya rindu rumah.",
            "Hari ini kami berkeliling melihat taman kota yang indah.",
            "Festival ini memperkuat persahabatan Tiongkok dan luar negeri."
        )
    ),

    Exercise(
        id = "u175_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "外婆 做 的 家常菜 是 我 最 喜欢 的 味道 。",
        targetPinyin = "Wàipó zuò de jiāchángcài shì wǒ zuì xǐhuan de wèidào .",
        targetTranslation = "Masakan rumahan buatan nenek adalah rasa yang paling saya sukai.",
        correctAnswer = "Masakan rumahan buatan nenek adalah rasa yang paling saya sukai.",
        illustrationRes = 0,
        audioToSpeak = "外婆做的家常菜是我最喜欢的味道。",
        options = listOf(
            "Masakan rumahan buatan nenek adalah rasa yang paling saya sukai.",
            "Tampilan luar hotel ini terlihat seperti kastil tua.",
            "Banyak turis datang berwisata ke danau saat musim semi.",
            "Pertunjukan ini memadukan musik Tiongkok dan luar negeri."
        )
    ),

    Exercise(
        id = "u175_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat membeli barang tidak boleh hanya melihat tampilan luar, harus lihat kualitasnya juga.",
        targetHanzi = "买 东西 时 不能 只 看 外观 ， 还要 看 质量 。",
        targetPinyin = "Mǎi dōngxi shí bùnéng zhǐ kàn wàiguān , háiyào kàn zhìliàng .",
        wordChips = listOf("买:Mǎi", "东西:dōngxi", "时:shí", "不能:bùnéng", "只:zhǐ", "看:kàn", "外观:wàiguān", "，:,", "还要:háiyào", "看:kàn", "质量:zhìliàng", "。:."),
        correctAnswer = "买,东西,时,不能,只,看,外观,，,还要,看,质量,。",
        illustrationRes = 0,
        audioToSpeak = "买东西时不能只看外观，还要看质量。"
    ),

    Exercise(
        id = "u175_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap tahun baru, saya selalu membelikan hadiah untuk nenek.",
        targetHanzi = "每逢 过年 ， 我 都 会 给 外婆 买 礼物 。",
        targetPinyin = "Měiféng guònián , wǒ dōu huì gěi wàipó mǎi lǐwù .",
        wordChips = listOf("每逢:Měiféng", "过年:guònián", "，:,", "我:wǒ", "都:dōu", "会:huì", "给:gěi", "外婆:wàipó", "买:mǎi", "礼物:lǐwù", "。:."),
        correctAnswer = "每逢,过年,，,我,都,会,给,外婆,买,礼物,。",
        audioToSpeak = "每逢过年，我都会给外婆买礼物。"
    ),

    Exercise(
        id = "u175_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tampilan luar bangunan ini mempertahankan ciri khas tradisional.",
        targetHanzi = "这 栋 建筑 的 外观 保留 了 传统 特色 。",
        targetPinyin = "Zhè dòng jiànzhù de wàiguān bǎoliú le chuántǒng tèsè .",
        wordChips = listOf("这:Zhè", "栋:dòng", "建筑:jiànzhù", "的:de", "外观:wàiguān", "保留:bǎoliú", "了:le", "传统:chuántǒng", "特色:tèsè", "。:."),
        correctAnswer = "这,栋,建筑,的,外观,保留,了,传统,特色,。",
        audioToSpeak = "这栋建筑的外观保留了传统特色。"
    )
)

val bab175Stage5Part2Exercises = listOf(
    Exercise(
        id = "u175_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游览",
        targetPinyin = "yóulǎn",
        targetTranslation = "berwisata / jalan-jalan",
        correctAnswer = "berwisata / jalan-jalan",
        audioToSpeak = "游览",
        pictureOptions = listOf(
            PictureOption("u175_s5_p2_opt1_1", "berwisata / jalan-jalan", "", R.drawable.art_digi_camera, true),
            PictureOption("u175_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u175_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u175_s5_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u175_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中外",
        targetPinyin = "zhōngwài",
        targetTranslation = "Tiongkok dan luar negeri",
        correctAnswer = "Tiongkok dan luar negeri",
        audioToSpeak = "中外",
        pictureOptions = listOf(
            PictureOption("u175_s5_p2_opt2_1", "Tiongkok dan luar negeri", "", R.drawable.art_digi_internet, true),
            PictureOption("u175_s5_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s5_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u175_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u175_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s5_p2_m3_1", "外观", "wàiguān", "tampilan luar"),
            MatchPairItem("u175_s5_p2_m3_2", "外婆", "wàipó", "nenek (dari ibu)"),
            MatchPairItem("u175_s5_p2_m3_3", "游览", "yóulǎn", "berwisata / jalan-jalan"),
            MatchPairItem("u175_s5_p2_m3_4", "中外", "zhōngwài", "Tiongkok dan luar negeri")
        )
    ),

    Exercise(
        id = "u175_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berwisata / jalan-jalan",
        sentenceWithBlank = "游览 (________)",
        targetHanzi = "游览",
        targetPinyin = "yóulǎn",
        correctAnswer = "youlan",
        keyboardKeys = listOf("y", "o", "u", "l", "a", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "游览"
    ),

    Exercise(
        id = "u175_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiongkok dan luar negeri",
        sentenceWithBlank = "中外 (________)",
        targetHanzi = "中外",
        targetPinyin = "zhōngwài",
        correctAnswer = "zhongwai",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "w", "a", "i", "e", "u", "s", "t"),
        audioToSpeak = "中外"
    ),

    Exercise(
        id = "u175_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 花 了 一 整天 时间 游览 这 座 古城 。",
        targetPinyin = "Wǒmen huā le yì zhěngtiān shíjiān yóulǎn zhè zuò gǔchéng .",
        targetTranslation = "Kami menghabiskan waktu seharian penuh berkeliling melihat kota tua ini.",
        correctAnswer = "Kami menghabiskan waktu seharian penuh berkeliling melihat kota tua ini.",
        audioToSpeak = "我们花了一整天时间游览这座古城。",
        options = listOf(
            "Kami menghabiskan waktu seharian penuh berkeliling melihat kota tua ini.",
            "Pameran ini menarik perhatian seniman Tiongkok dan luar negeri.",
            "Tampilan luar mobil listrik ini sangat ramping.",
            "Nenek tinggal di sebuah kota kecil yang tenang."
        )
    ),

    Exercise(
        id = "u175_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 次 文化节 促进 了 中外 青年 的 交流 。",
        targetPinyin = "Zhè cì wénhuàjié cùjìn le zhōngwài qīngnián de jiāoliú .",
        targetTranslation = "Festival budaya ini mendorong pertukaran pemuda Tiongkok dan luar negeri.",
        correctAnswer = "Festival budaya ini mendorong pertukaran pemuda Tiongkok dan luar negeri.",
        illustrationRes = 0,
        audioToSpeak = "这次文化节促进了中外青年的交流。",
        options = listOf(
            "Festival budaya ini mendorong pertukaran pemuda Tiongkok dan luar negeri.",
            "Besok pagi pemandu wisata akan mengajak kita berkeliling museum.",
            "Warna tampilan luar bangunan ini sangat cerah.",
            "Saya sering menelepon nenek setiap akhir pekan."
        )
    ),

    Exercise(
        id = "u175_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi adalah musim terbaik untuk berwisata ke kota air Jiangnan.",
        targetHanzi = "春天 是 游览 江南 水乡 的 最 佳 季节 。",
        targetPinyin = "Chūntiān shì yóulǎn Jiāngnán shuǐxiāng de zuì jiā jìjié .",
        wordChips = listOf("春天:Chūntiān", "是:shì", "游览:yóulǎn", "江南:Jiāngnán", "水乡:shuǐxiāng", "的:de", "最:zuì", "佳:jiā", "季节:jìjié", "。:."),
        correctAnswer = "春天,是,游览,江南,水乡,的,最,佳,季节,。",
        illustrationRes = 0,
        audioToSpeak = "春天是游览江南水乡的最佳季节。"
    ),

    Exercise(
        id = "u175_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film ini mendapat pujian serempak dari penonton Tiongkok dan luar negeri.",
        targetHanzi = "这 部 电影 受到 了 中外 观众 的 一致 好评 。",
        targetPinyin = "Zhè bù diànyǐng shòudào le zhōngwài guānzhòng de yízhì hǎopíng .",
        wordChips = listOf("这:Zhè", "部:bù", "电影:diànyǐng", "受到:shòudào", "了:le", "中外:zhōngwài", "观众:guānzhòng", "的:de", "一致:yízhì", "好评:hǎopíng", "。:."),
        correctAnswer = "这,部,电影,受到,了,中外,观众,的,一致,好评,。",
        audioToSpeak = "这部电影受到了中外观众的一致好评。"
    ),

    Exercise(
        id = "u175_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berwisata di objek wisata harap jaga lingkungan, jangan buang sampah sembarangan.",
        targetHanzi = "游览 景区 时 请 爱护 环境 ， 不要 乱扔 垃圾 。",
        targetPinyin = "Yóulǎn jǐngqū shí qǐng àihù huánjìng , búyào luànrēng lājī .",
        wordChips = listOf("游览:Yóulǎn", "景区:jǐngqū", "时:shí", "请:qǐng", "爱护:àihù", "环境:huánjìng", "，:,", "不要:búyào", "乱扔:luànrēng", "垃圾:lājī", "。:."),
        correctAnswer = "游览,景区,时,请,爱护,环境,，,不要,乱扔,垃圾,。",
        audioToSpeak = "游览景区时请爱护环境，不要乱扔垃圾。"
    )
)
