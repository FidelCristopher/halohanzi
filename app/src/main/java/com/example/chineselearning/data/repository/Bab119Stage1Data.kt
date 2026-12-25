package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 119 (New HSK 5) — Stage 1: 餐饮, 炒, 点心, 盒饭
val bab119Stage1Part1Exercises = listOf(
    Exercise(
        id = "u119_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "餐饮",
        targetPinyin = "cānyǐn",
        targetTranslation = "kuliner / katering",
        correctAnswer = "kuliner / katering",
        audioToSpeak = "餐饮",
        pictureOptions = listOf(
            PictureOption("u119_s1_p1_q1_o_1", "kuliner / katering", "", R.drawable.art_food_restaurant, true),
            PictureOption("u119_s1_p1_q1_o_2", "hotel kota", "", R.drawable.art_tour_hotel, false),
            PictureOption("u119_s1_p1_q1_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u119_s1_p1_q1_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u119_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炒",
        targetPinyin = "chǎo",
        targetTranslation = "menumis",
        correctAnswer = "menumis",
        audioToSpeak = "炒",
        pictureOptions = listOf(
            PictureOption("u119_s1_p1_q2_o_1", "menumis", "", R.drawable.art_action_eat, true),
            PictureOption("u119_s1_p1_q2_o_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u119_s1_p1_q2_o_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u119_s1_p1_q2_o_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),

    Exercise(
        id = "u119_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s1_p1_q3_1", "餐饮", "cānyǐn", "kuliner / katering"),
            MatchPairItem("u119_s1_p1_q3_2", "炒", "chǎo", "menumis"),
            MatchPairItem("u119_s1_p1_q3_3", "厨房", "chúfáng", "dapur"),
            MatchPairItem("u119_s1_p1_q3_4", "火候", "huǒhòu", "pengaturan api")
        )
    ),

    Exercise(
        id = "u119_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuliner / katering",
        sentenceWithBlank = "餐饮 (________)",
        targetHanzi = "餐饮",
        targetPinyin = "cānyǐn",
        correctAnswer = "canyin",
        keyboardKeys = listOf("c", "a", "n", "y", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "餐饮"
    ),

    Exercise(
        id = "u119_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menumis",
        sentenceWithBlank = "炒 (________)",
        targetHanzi = "炒",
        targetPinyin = "chǎo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "炒"
    ),

    Exercise(
        id = "u119_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 商业街 的 特色 餐饮 行业 非常 发达",
        targetPinyin = "Zhè tiáo shāngyèjiē de tèsè cānyǐn hángyè fēicháng fādá",
        targetTranslation = "Industri kuliner khas di jalan perbelanjaan ini berkembang sangat pesat.",
        options = listOf(
            "Industri kuliner khas di jalan perbelanjaan ini berkembang sangat pesat.",
            "Layanan kereta cepat di wilayah timur ini beroperasi sangat tepat waktu.",
            "Fasilitas perpustakaan di kampus baru ini sangat lengkap dan nyaman.",
            "Taman rekreasi di tepi danau ini ramai dikunjungi keluarga setiap akhir pekan."
        ),
        correctAnswer = "Industri kuliner khas di jalan perbelanjaan ini berkembang sangat pesat.",
        audioToSpeak = "这条商业街的特色餐饮行业非常发达。"
    ),

    Exercise(
        id = "u119_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 用 蒜蓉 炒 的 青菜 清脆 爽口",
        targetPinyin = "Māma yòng suànróng chǎo de qīngcài qīngcuì shuǎngkǒu",
        targetTranslation = "Sayur hijau yang ditumis ibu dengan bawang putih terasa renyah dan segar.",
        options = listOf(
            "Sayur hijau yang ditumis ibu dengan bawang putih terasa renyah dan segar.",
            "Kue cokelat yang dipanggang kakak di oven terasa manis dan lembut.",
            "Teh melati yang diseduh kakek di teras terasa harum dan menenangkan.",
            "Sup ikan yang dimasak ayah di dapur terasa gurih dan menghangatkan."
        ),
        correctAnswer = "Sayur hijau yang ditumis ibu dengan bawang putih terasa renyah dan segar.",
        audioToSpeak = "妈妈用蒜蓉炒的青菜清脆爽口。"
    ),

    Exercise(
        id = "u119_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 大学 毕业 后 创业 开 了 一 家 餐饮 店",
        targetPinyin = "Tā dàxué bìyè hòu chuàngyè kāi le yì jiā cānyǐn diàn",
        targetTranslation = "Setelah lulus kuliah, ia berwirausaha membuka sebuah usaha kuliner.",
        sentenceWithBlank = "Setelah lulus kuliah, ia berwirausaha membuka sebuah usaha ________.",
        options = listOf("kuliner", "bunga mawar", "ketua", "koper"),
        correctAnswer = "kuliner",
        audioToSpeak = "他大学毕业后创业开了一家餐饮店。"
    ),

    Exercise(
        id = "u119_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Koki itu menumis nasi goreng telur dengan aroma yang sangat harum.",
        targetHanzi = "厨师 正在 炒 香喷喷 的 蛋炒饭",
        targetPinyin = "Chúshī zhèngzài chǎo xiāngpēnpēn de dànchǎofàn",
        wordChips = listOf("厨师:Chúshī", "正在:zhèngzài", "炒:chǎo", "香喷喷:xiāngpēnpēn", "的:de", "蛋炒饭:dànchǎofàn"),
        correctAnswer = "厨师,正在,炒,香喷喷,的,蛋炒饭",
        illustrationRes = 0,
        audioToSpeak = "厨师正在炒香喷喷的蛋炒饭。"
    ),

    Exercise(
        id = "u119_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hidangan sayur tumis ini sederhana tetapi sangat lezat.",
        targetHanzi = "这道 炒 青菜 清淡 又 美味",
        targetPinyin = "Zhèdào chǎo qīngcài qīngdàn yòu měiwèi",
        wordChips = listOf("这道:Zhèdào", "炒:chǎo", "青菜:qīngcài", "清淡:qīngdàn", "又:yòu", "美味:měiwèi"),
        correctAnswer = "这道,炒,青菜,清淡,又,美味",
        audioToSpeak = "这道炒青菜清淡又美味。"
    )
)

val bab119Stage1Part2Exercises = listOf(
    Exercise(
        id = "u119_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点心",
        targetPinyin = "diǎnxin",
        targetTranslation = "kudapan / dimsum",
        correctAnswer = "kudapan / dimsum",
        audioToSpeak = "点心",
        pictureOptions = listOf(
            PictureOption("u119_s1_p2_q1_o_1", "kudapan / dimsum", "", R.drawable.art_food_cake, true),
            PictureOption("u119_s1_p2_q1_o_2", "sepiring nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u119_s1_p2_q1_o_3", "semangkuk mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u119_s1_p2_q1_o_4", "air putih", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u119_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盒饭",
        targetPinyin = "héfàn",
        targetTranslation = "nasi kotak",
        correctAnswer = "nasi kotak",
        audioToSpeak = "盒饭",
        pictureOptions = listOf(
            PictureOption("u119_s1_p2_q2_o_1", "nasi kotak", "", R.drawable.art_food_bread, true),
            PictureOption("u119_s1_p2_q2_o_2", "teh hijau", "", R.drawable.art_food_tea, false),
            PictureOption("u119_s1_p2_q2_o_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s1_p2_q2_o_4", "tas punggung", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u119_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s1_p2_q3_1", "点心", "diǎnxin", "kudapan / dimsum"),
            MatchPairItem("u119_s1_p2_q3_2", "盒饭", "héfàn", "nasi kotak"),
            MatchPairItem("u119_s1_p2_q3_3", "精致", "jīngzhì", "halus & cantik"),
            MatchPairItem("u119_s1_p2_q3_4", "方便", "fāngbiàn", "praktis")
        )
    ),

    Exercise(
        id = "u119_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kudapan / dimsum",
        sentenceWithBlank = "点心 (________)",
        targetHanzi = "点心",
        targetPinyin = "diǎnxin",
        correctAnswer = "dianxin",
        keyboardKeys = listOf("d", "i", "a", "n", "x", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "点心"
    ),

    Exercise(
        id = "u119_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nasi kotak",
        sentenceWithBlank = "盒饭 (________)",
        targetHanzi = "盒饭",
        targetPinyin = "héfàn",
        correctAnswer = "hefan",
        keyboardKeys = listOf("h", "e", "f", "a", "n", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "盒饭"
    ),

    Exercise(
        id = "u119_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午茶 时间 我们 品尝 了 几 款 精致 的 中式 点心",
        targetPinyin = "Xiàwǔchá shíjiān wǒmen pǐncháng le jǐ kuǎn jīngzhì de Zhōngshì diǎnxin",
        targetTranslation = "Saat waktu teh sore kami mencicipi beberapa jenis kudapan Tionghoa yang cantik.",
        options = listOf(
            "Saat waktu teh sore kami mencicipi beberapa jenis kudapan Tionghoa yang cantik.",
            "Saat makan siang kantor kami memesan sup sayuran hangat di kantin.",
            "Saat akhir pekan kami berkunjung ke kebun buah bersama teman sekelas.",
            "Saat pagi hari kami mendengarkan siaran berita sambil menyiapkan sarapan."
        ),
        correctAnswer = "Saat waktu teh sore kami mencicipi beberapa jenis kudapan Tionghoa yang cantik.",
        audioToSpeak = "下午茶时间我们品尝了几款精致的中式点心。"
    ),

    Exercise(
        id = "u119_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中午 工作 太 忙 时 许多 上班族 会 买 一 份 盒饭",
        targetPinyin = "Zhōngwǔ gōngzuò tài máng shí xǔduō shàngbānzú huì mǎi yí fèn héfàn",
        targetTranslation = "Saat pekerjaan siang terlalu sibuk, banyak pekerja kantoran membeli seporsi nasi kotak.",
        options = listOf(
            "Saat pekerjaan siang terlalu sibuk, banyak pekerja kantoran membeli seporsi nasi kotak.",
            "Saat cuaca sore terlalu panas, banyak pengunjung membeli segelas jus segar.",
            "Saat musim hujan tiba, banyak penumpang membawa payung lipat di dalam tas.",
            "Saat libur panjang tiba, banyak keluarga memesan tiket kereta jauh-jauh hari."
        ),
        correctAnswer = "Saat pekerjaan siang terlalu sibuk, banyak pekerja kantoran membeli seporsi nasi kotak.",
        audioToSpeak = "中午工作太忙时许多上班族会买一份盒饭。"
    ),

    Exercise(
        id = "u119_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "剧组 为 现场 所有 工作 人员 准备 了 热腾腾 的 盒饭",
        targetPinyin = "Jùzǔ wèi xiànchǎng suǒyǒu gōngzuò rényuán zhǔnbèi le rèténgténg de héfàn",
        targetTranslation = "Kru produksi menyiapkan nasi kotak hangat untuk seluruh staf di lokasi.",
        sentenceWithBlank = "Kru produksi menyiapkan ________ hangat untuk seluruh staf di lokasi.",
        options = listOf("nasi kotak", "bunga mawar", "ketua", "kantor pos"),
        correctAnswer = "nasi kotak",
        audioToSpeak = "剧组为现场所有工作人员准备了热腾腾的盒饭。"
    ),

    Exercise(
        id = "u119_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kudapan tradisional toko tua ini sangat digemari warga sekitar.",
        targetHanzi = "这家 老店 的 点心 很 好吃",
        targetPinyin = "Zhèjiā lǎodiàn de diǎnxin hěn hǎochī",
        wordChips = listOf("这家:Zhèjiā", "老店:lǎodiàn", "的:de", "点心:diǎnxin", "很:hěn", "好吃:hǎochī"),
        correctAnswer = "这家,老店,的,点心,很,好吃",
        illustrationRes = 0,
        audioToSpeak = "这家老店的点心很好吃。"
    ),

    Exercise(
        id = "u119_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kudapan ini tidak terlalu manis dan sangat cocok diminum bersama teh.",
        targetHanzi = "这 款 点心 配 茶 正 合适",
        targetPinyin = "Zhè kuǎn diǎnxin pèi chá zhèng héshì",
        wordChips = listOf("这:Zhè", "款:kuǎn", "点心:diǎnxin", "配:pèi", "茶:chá", "正:zhèng", "合适:héshì"),
        correctAnswer = "这,款,点心,配,茶,正,合适",
        audioToSpeak = "这款点心配茶正合适。"
    )
)
