package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 139 (New HSK 5) — Stage 5: 相册, 愿, 早已, 猪
val bab139Stage5Part1Exercises = listOf(
    Exercise(
        id = "u139_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相册",
        targetPinyin = "xiàngcè",
        targetTranslation = "album foto",
        correctAnswer = "album foto",
        audioToSpeak = "相册",
        pictureOptions = listOf(
            PictureOption("u139_s5_p1_q1_o_1", "album foto", "", R.drawable.art_digi_camera, true),
            PictureOption("u139_s5_p1_q1_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s5_p1_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s5_p1_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u139_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿",
        targetPinyin = "yuàn",
        targetTranslation = "berharap / rela / bersedia",
        correctAnswer = "berharap / rela / bersedia",
        audioToSpeak = "愿",
        pictureOptions = listOf(
            PictureOption("u139_s5_p1_q2_o_1", "berharap / rela / bersedia", "", R.drawable.art_etq_gift, true),
            PictureOption("u139_s5_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s5_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s5_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u139_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s5_p1_q3_1", "相册", "xiàngcè", "album foto"),
            MatchPairItem("u139_s5_p1_q3_2", "愿", "yuàn", "berharap / bersedia"),
            MatchPairItem("u139_s5_p1_q3_3", "照片", "zhàopiàn", "foto"),
            MatchPairItem("u139_s5_p1_q3_4", "美好", "měihǎo", "indah")
        )
    ),

    Exercise(
        id = "u139_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "album foto",
        sentenceWithBlank = "相册 (________)",
        targetHanzi = "相册",
        targetPinyin = "xiàngcè",
        correctAnswer = "xiangce",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "相册"
    ),

    Exercise(
        id = "u139_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berharap / rela / bersedia",
        sentenceWithBlank = "愿 (________)",
        targetHanzi = "愿",
        targetPinyin = "yuàn",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "愿"
    ),

    Exercise(
        id = "u139_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 相册 里 存满 了 我 和 宠物 小狗 一起 散步 的 照片",
        targetPinyin = "Shǒujī xiàngcè lǐ cúnmǎn le wǒ hé chǒngwù xiǎogǒu yìqǐ sànbù de zhàopiàn",
        targetTranslation = "Album foto di ponselku penuh dengan foto saat aku dan anjing peliharaanku berjalan santai bersama.",
        options = listOf(
            "Album foto di ponselku penuh dengan foto saat aku dan anjing peliharaanku berjalan santai bersama.",
            "Rak buku di ruang tamuku penuh dengan novel sejarah dan kamus bahasa asing.",
            "Lemari es di dapurku penuh dengan sayuran segar dan buah lokal dari pasar pagi.",
            "Tas ransel di kamarku penuh dengan perlengkapan mendaki dan botol air minum."
        ),
        correctAnswer = "Album foto di ponselku penuh dengan foto saat aku dan anjing peliharaanku berjalan santai bersama.",
        audioToSpeak = "手机相册里存满了我与宠物小狗一起散步的照片。"
    ),

    Exercise(
        id = "u139_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "愿 人类 与 所有 野生 动物 都 能 在 地球 上 和谐 共处",
        targetPinyin = "Yuàn rénlèi yǔ suǒyǒu yěshēng dòngwù dōu néng zài dìqiú shàng héxié gòngchǔ",
        targetTranslation = "Semoga manusia dan seluruh satwa liar dapat hidup berdampingan secara harmonis di bumi.",
        options = listOf(
            "Semoga manusia dan seluruh satwa liar dapat hidup berdampingan secara harmonis di bumi.",
            "Setiap pagi warga kompleks berolahraga ringan di lapangan basket dekat gerbang.",
            "Menjelang liburan musim panas banyak keluarga memesan tiket kereta ke kota pantai.",
            "Setelah menyelesaikan proyek besar ini seluruh anggota tim beristirahat akhir pekan."
        ),
        correctAnswer = "Semoga manusia dan seluruh satwa liar dapat hidup berdampingan secara harmonis di bumi.",
        audioToSpeak = "愿人类与所有野生动物都能在地球上和谐共处。"
    ),

    Exercise(
        id = "u139_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "翻开 这 本 旧 相册 童年 的 快乐 瞬间 立刻 浮现 在 眼前",
        targetPinyin = "Fānkāi zhè běn jiù xiàngcè tóngnián de kuàilè shùnjiān lìkè fúxiàn zài yǎnqián",
        targetTranslation = "Membuka album foto lama ini, momen-momen bahagia masa kecil langsung terbayang di depan mata.",
        sentenceWithBlank = "Membuka ________ lama ini, momen-momen bahagia masa kecil langsung terbayang di depan mata.",
        options = listOf("album foto", "celana jins", "fenomena", "serangga"),
        correctAnswer = "album foto",
        audioToSpeak = "翻开这本旧相册童年的快乐瞬间立刻浮现在眼前。"
    ),

    Exercise(
        id = "u139_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga perjalanan wisatamu kali ini berjalan lancar dan menyenangkan.",
        targetHanzi = "愿 你 这 次 旅行 顺利 又 愉快",
        targetPinyin = "Yuàn nǐ zhè cì lǚxíng shùnlì yòu yúkuài",
        wordChips = listOf("愿:Yuàn", "你:nǐ", "这:zhè", "次:cì", "旅行:lǚxíng", "顺利:shùnlì", "又:yòu", "愉快:yúkuài"),
        correctAnswer = "愿,你,这,次,旅行,顺利,又,愉快",
        illustrationRes = 0,
        audioToSpeak = "愿你这次旅行顺利又愉快。"
    ),

    Exercise(
        id = "u139_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu menyimpan semua foto keluarga kami dengan rapi di album foto.",
        targetHanzi = "妈妈 把 全家福 整齐 放 进 相册 里",
        targetPinyin = "Māma bǎ quánjiāfú zhěngqí fàng jìn xiàngcè lǐ",
        wordChips = listOf("妈妈:Māma", "把:bǎ", "全家福:quánjiāfú", "整齐:zhěngqí", "放:fàng", "进:jìn", "相册:xiàngcè", "里:lǐ"),
        correctAnswer = "妈妈,把,全家福,整齐,放,进,相册,里",
        audioToSpeak = "妈妈把全家福整齐放进相册里。"
    )
)

val bab139Stage5Part2Exercises = listOf(
    Exercise(
        id = "u139_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早已",
        targetPinyin = "zǎoyǐ",
        targetTranslation = "sudah sejak lama",
        correctAnswer = "sudah sejak lama",
        audioToSpeak = "早已",
        pictureOptions = listOf(
            PictureOption("u139_s5_p2_q1_o_1", "sudah sejak lama", "", R.drawable.art_time_clock, true),
            PictureOption("u139_s5_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u139_s5_p2_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s5_p2_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u139_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猪",
        targetPinyin = "zhū",
        targetTranslation = "babi",
        correctAnswer = "babi",
        audioToSpeak = "猪",
        pictureOptions = listOf(
            PictureOption("u139_s5_p2_q2_o_1", "babi", "", R.drawable.art_fam_home, true),
            PictureOption("u139_s5_p2_q2_o_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u139_s5_p2_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u139_s5_p2_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u139_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s5_p2_q3_1", "早已", "zǎoyǐ", "sudah sejak lama"),
            MatchPairItem("u139_s5_p2_q3_2", "猪", "zhū", "babi"),
            MatchPairItem("u139_s5_p2_q3_3", "习惯", "xíguàn", "terbiasa"),
            MatchPairItem("u139_s5_p2_q3_4", "农场", "nóngchǎng", "peternakan")
        )
    ),

    Exercise(
        id = "u139_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sudah sejak lama",
        sentenceWithBlank = "早已 (________)",
        targetHanzi = "早已",
        targetPinyin = "zǎoyǐ",
        correctAnswer = "zaoyi",
        keyboardKeys = listOf("z", "a", "o", "y", "i", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "早已"
    ),

    Exercise(
        id = "u139_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "babi",
        sentenceWithBlank = "猪 (________)",
        targetHanzi = "猪",
        targetPinyin = "zhū",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "猪"
    ),

    Exercise(
        id = "u139_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 只 聪明 的 小狗 早已 把 这 个 温暖 的 家 当成 了 乐园",
        targetPinyin = "Nà zhī cōngming de xiǎogǒu zǎoyǐ bǎ zhè gè wēnnuǎn de jiā dàngchéng le lèyuán",
        targetTranslation = "Anak anjing yang pintar itu sudah sejak lama menganggap rumah hangat ini sebagai taman bermainnya.",
        options = listOf(
            "Anak anjing yang pintar itu sudah sejak lama menganggap rumah hangat ini sebagai taman bermainnya.",
            "Perpustakaan kota yang baru itu memiliki ruang baca anak yang sangat nyaman dan terang.",
            "Restoran keluarga di sudut jalan itu selalu ramai pengunjung setiap akhir pekan.",
            "Jalur sepeda di sepanjang tepi sungai itu sangat aman bagi pesepeda pemula."
        ),
        correctAnswer = "Anak anjing yang pintar itu sudah sejak lama menganggap rumah hangat ini sebagai taman bermainnya.",
        audioToSpeak = "那只聪明的小狗早已把这个温暖的家当成了乐园。"
    ),

    Exercise(
        id = "u139_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "乡下 生态 农场 里 养 了 许多 健壮 的 黑 猪 和 山羊",
        targetPinyin = "Xiāngxià shēngtài nóngchǎng lǐ yǎng le xǔduō jiànzhuàng de hēi zhū hé shānyáng",
        targetTranslation = "Di peternakan ekologi pedesaan dipelihara banyak babi hitam dan kambing yang sehat.",
        options = listOf(
            "Di peternakan ekologi pedesaan dipelihara banyak babi hitam dan kambing yang sehat.",
            "Di kebun raya pusat kota ditanam ratusan jenis anggrek langka dari berbagai daerah.",
            "Di museum sejarah daerah dipamerkan koleksi keramik kuno yang terawat dengan baik.",
            "Di stadion utama kota diadakan pertandingan persahabatan sepak bola antar sekolah."
        ),
        correctAnswer = "Di peternakan ekologi pedesaan dipelihara banyak babi hitam dan kambing yang sehat.",
        audioToSpeak = "乡下生态农场里养了许多健壮的黑猪和山羊。"
    ),

    Exercise(
        id = "u139_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多年 的 悉心 照料 让 饲养员 和 大象 早已 成为 好 朋友",
        targetPinyin = "Duōnián de xīxīn zhàoliào ràng sìyǎngyuán hé dàxiàng zǎoyǐ chéngwéi hǎo péngyou",
        targetTranslation = "Perawatan penuh kasih bertahun-tahun membuat pawang dan gajah sudah sejak lama menjadi sahabat.",
        sentenceWithBlank = "Perawatan penuh kasih bertahun-tahun membuat pawang dan gajah ________ menjadi sahabat.",
        options = listOf("sudah sejak lama", "sangat lebar", "tak tahan", "sangat lincah"),
        correctAnswer = "sudah sejak lama",
        audioToSpeak = "多年的悉心照料让饲养员和大象早已成为好朋友。"
    ),

    Exercise(
        id = "u139_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebenarnya babi adalah hewan yang sangat cerdas dan ramah.",
        targetHanzi = "其实 猪 是 一种 非常 聪明 的 动物",
        targetPinyin = "Qíshí zhū shì yìzhǒng fēicháng cōngming de dòngwù",
        wordChips = listOf("其实:Qíshí", "猪:zhū", "是:shì", "一种:yìzhǒng", "非常:fēicháng", "聪明:cōngming", "的:de", "动物:dòngwù"),
        correctAnswer = "其实,猪,是,一种,非常,聪明,的,动物",
        illustrationRes = 0,
        audioToSpeak = "其实猪是一种非常聪明的动物。"
    ),

    Exercise(
        id = "u139_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah sejak lama terbiasa bangun pagi untuk berolahraga.",
        targetHanzi = "我 早已 习惯 每天 早起 锻炼 身体",
        targetPinyin = "Wǒ zǎoyǐ xíguàn měitiān zǎoqǐ duànliàn shēntǐ",
        wordChips = listOf("我:Wǒ", "早已:zǎoyǐ", "习惯:xíguàn", "每天:měitiān", "早起:zǎoqǐ", "锻炼:duànliàn", "身体:shēntǐ"),
        correctAnswer = "我,早已,习惯,每天,早起,锻炼,身体",
        audioToSpeak = "我早已习惯每天早起锻炼身体。"
    )
)
