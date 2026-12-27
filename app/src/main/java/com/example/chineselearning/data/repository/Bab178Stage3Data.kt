package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage3Part1Exercises = listOf(
    Exercise(
        id = "u178_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设立",
        targetPinyin = "shèlì",
        targetTranslation = "mendirikan / menetapkan",
        correctAnswer = "mendirikan / menetapkan",
        audioToSpeak = "设立",
        pictureOptions = listOf(
            PictureOption("u178_s3_p1_opt1_1", "mendirikan / menetapkan", "", R.drawable.art_edu_school, true),
            PictureOption("u178_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u178_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄影",
        targetPinyin = "shèyǐng",
        targetTranslation = "fotografi",
        correctAnswer = "fotografi",
        audioToSpeak = "摄影",
        pictureOptions = listOf(
            PictureOption("u178_s3_p1_opt2_1", "fotografi", "", R.drawable.art_digi_camera, true),
            PictureOption("u178_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u178_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u178_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s3_p1_m3_1", "设立", "shèlì", "mendirikan / menetapkan"),
            MatchPairItem("u178_s3_p1_m3_2", "摄影", "shèyǐng", "fotografi"),
            MatchPairItem("u178_s3_p1_m3_3", "设置", "shèzhì", "mengatur / memasang"),
            MatchPairItem("u178_s3_p1_m3_4", "使得", "shǐde", "membuat / mengakibatkan")
        )
    ),

    Exercise(
        id = "u178_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan / menetapkan",
        sentenceWithBlank = "设立 (________)",
        targetHanzi = "设立",
        targetPinyin = "shèlì",
        correctAnswer = "sheli",
        keyboardKeys = listOf("s", "h", "e", "l", "i", "a", "o", "u", "n", "g", "t", "m"),
        audioToSpeak = "设立"
    ),

    Exercise(
        id = "u178_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fotografi",
        sentenceWithBlank = "摄影 (________)",
        targetHanzi = "摄影",
        targetPinyin = "shèyǐng",
        correctAnswer = "sheying",
        keyboardKeys = listOf("s", "h", "e", "y", "i", "n", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "摄影"
    ),

    Exercise(
        id = "u178_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 为 成绩 优秀 的 学生 设立 了 奖学金 。",
        targetPinyin = "Xuéxiào wèi chéngjì yōuxiù de xuésheng shèlì le jiǎngxuéjīn .",
        targetTranslation = "Sekolah menyediakan beasiswa bagi siswa yang berprestasi.",
        correctAnswer = "Sekolah menyediakan beasiswa bagi siswa yang berprestasi.",
        audioToSpeak = "学校为成绩优秀的学生设立了奖学金。",
        options = listOf(
            "Sekolah menyediakan beasiswa bagi siswa yang berprestasi.",
            "Hobi barunya adalah fotografi pemandangan alam.",
            "Tolong atur alarm ponsel pukul enam pagi.",
            "Teknologi baru membuat komunikasi jarak jauh jauh lebih mudah."
        )
    ),

    Exercise(
        id = "u178_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 他 常 背 着 相机 去 公园 练习 摄影 。",
        targetPinyin = "Zhōumò tā cháng bēi zhe xiàngjī qù gōngyuán liànxí shèyǐng .",
        targetTranslation = "Akhir pekan ia sering membawa kamera ke taman berlatih fotografi.",
        correctAnswer = "Akhir pekan ia sering membawa kamera ke taman berlatih fotografi.",
        illustrationRes = 0,
        audioToSpeak = "周末他常背着相机去公园练习摄影。",
        options = listOf(
            "Akhir pekan ia sering membawa kamera ke taman berlatih fotografi.",
            "Perusahaan mendirikan cabang baru di kota pelabuhan.",
            "Jangan lupa mengatur kata sandi yang kuat.",
            "Hujan deras membuat pertandingan sepak bola ditunda."
        )
    ),

    Exercise(
        id = "u178_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunitas mendirikan sebuah meja informasi layanan di pintu masuk.",
        targetHanzi = "社区 在 入口 处 设立 了 一 个 服务 咨询台 。",
        targetPinyin = "Shèqū zài rùkǒu chù shèlì le yí ge fúwù zīxúntái .",
        wordChips = listOf("社区:Shèqū", "在:zài", "入口:rùkǒu", "处:chù", "设立:shèlì", "了:le", "一:yí", "个:ge", "服务:fúwù", "咨询台:zīxúntái", "。:."),
        correctAnswer = "社区,在,入口,处,设立,了,一,个,服务,咨询台,。",
        illustrationRes = 0,
        audioToSpeak = "社区在入口处设立了一个服务咨询台。"
    ),

    Exercise(
        id = "u178_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya fotografi pemandangan yang ia ambil meraih juara pertama.",
        targetHanzi = "她 拍摄 的 风景 摄影 作品 获 了 一等奖 。",
        targetPinyin = "Tā pāishè de fēngjǐng shèyǐng zuòpǐn huò le yīděngjiǎng .",
        wordChips = listOf("她:Tā", "拍摄:pāishè", "的:de", "风景:fēngjǐng", "摄影:shèyǐng", "作品:zuòpǐn", "获:huò", "了:le", "一等奖:yīděngjiǎng", "。:."),
        correctAnswer = "她,拍摄,的,风景,摄影,作品,获,了,一等奖,。",
        audioToSpeak = "她拍摄的风景摄影作品获了一等奖。"
    ),

    Exercise(
        id = "u178_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dana ini didirikan khusus bagi wirausahawan muda.",
        targetHanzi = "这 家 基金 专门 为 青年 创业者 设立 。",
        targetPinyin = "Zhè jiā jījīn zhuānmén wèi qīngnián chuàngyèzhě shèlì .",
        wordChips = listOf("这:Zhè", "家:jiā", "基金:jījīn", "专门:zhuānmén", "为:wèi", "青年:qīngnián", "创业者:chuàngyèzhě", "设立:shèlì", "。:."),
        correctAnswer = "这,家,基金,专门,为,青年,创业者,设立,。",
        audioToSpeak = "这家基金专门为青年创业者设立。"
    )
)

val bab178Stage3Part2Exercises = listOf(
    Exercise(
        id = "u178_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "设置",
        targetPinyin = "shèzhì",
        targetTranslation = "mengatur / memasang",
        correctAnswer = "mengatur / memasang",
        audioToSpeak = "设置",
        pictureOptions = listOf(
            PictureOption("u178_s3_p2_opt1_1", "mengatur / memasang", "", R.drawable.art_digi_internet, true),
            PictureOption("u178_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u178_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使得",
        targetPinyin = "shǐde",
        targetTranslation = "membuat / mengakibatkan",
        correctAnswer = "membuat / mengakibatkan",
        audioToSpeak = "使得",
        pictureOptions = listOf(
            PictureOption("u178_s3_p2_opt2_1", "membuat / mengakibatkan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u178_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u178_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s3_p2_m3_1", "设立", "shèlì", "mendirikan / menetapkan"),
            MatchPairItem("u178_s3_p2_m3_2", "摄影", "shèyǐng", "fotografi"),
            MatchPairItem("u178_s3_p2_m3_3", "设置", "shèzhì", "mengatur / memasang"),
            MatchPairItem("u178_s3_p2_m3_4", "使得", "shǐde", "membuat / mengakibatkan")
        )
    ),

    Exercise(
        id = "u178_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatur / memasang",
        sentenceWithBlank = "设置 (________)",
        targetHanzi = "设置",
        targetPinyin = "shèzhì",
        correctAnswer = "shezhi",
        keyboardKeys = listOf("s", "h", "e", "z", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "设置"
    ),

    Exercise(
        id = "u178_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuat / mengakibatkan",
        sentenceWithBlank = "使得 (________)",
        targetHanzi = "使得",
        targetPinyin = "shǐde",
        correctAnswer = "shide",
        keyboardKeys = listOf("s", "h", "i", "d", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "使得"
    ),

    Exercise(
        id = "u178_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 方便 乘客 ， 车站 设置 了 清晰 的 指示牌 。",
        targetPinyin = "Wèile fāngbiàn chéngkè , chēzhàn shèzhì le qīngxī de zhǐshìpái .",
        targetTranslation = "Demi memudahkan penumpang, stasiun memasang papan petunjuk yang jelas.",
        correctAnswer = "Demi memudahkan penumpang, stasiun memasang papan petunjuk yang jelas.",
        audioToSpeak = "为了方便乘客，车站设置了清晰的指示牌。",
        options = listOf(
            "Demi memudahkan penumpang, stasiun memasang papan petunjuk yang jelas.",
            "Pengalaman kerja itu membuatnya menjadi jauh lebih dewasa.",
            "Klub fotografi kampus mengadakan pameran foto minggu depan.",
            "Pemerintah menetapkan cagar alam baru di pegunungan."
        )
    ),

    Exercise(
        id = "u178_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 场 大雪 使得 原本 忙碌 的 城市 安静 了 下来 。",
        targetPinyin = "Zhè chǎng dàxuě shǐde yuánběn mánglù de chéngshì ānjìng le xiàlái .",
        targetTranslation = "Salju lebat ini membuat kota yang tadinya sibuk menjadi tenang.",
        correctAnswer = "Salju lebat ini membuat kota yang tadinya sibuk menjadi tenang.",
        illustrationRes = 0,
        audioToSpeak = "这场大雪使得原本忙碌的城市安静了下来。",
        options = listOf(
            "Salju lebat ini membuat kota yang tadinya sibuk menjadi tenang.",
            "Anda bisa mengubah bahasa di menu pengaturan aplikasi.",
            "Ia sangat menyukai fotografi jalanan saat sore hari.",
            "Universitas mendirikan pusat penelitian energi bersih."
        )
    ),

    Exercise(
        id = "u178_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong nyalakan Wi-Fi di menu pengaturan ponsel.",
        targetHanzi = "请 在 手机 设置 里 打开 无线 网络 。",
        targetPinyin = "Qǐng zài shǒujī shèzhì lǐ dǎkāi wúxiàn wǎngluò .",
        wordChips = listOf("请:Qǐng", "在:zài", "手机:shǒujī", "设置:shèzhì", "里:lǐ", "打开:dǎkāi", "无线:wúxiàn", "网络:wǎngluò", "。:."),
        correctAnswer = "请,在,手机,设置,里,打开,无线,网络,。",
        illustrationRes = 0,
        audioToSpeak = "请在手机设置里打开无线网络。"
    ),

    Exercise(
        id = "u178_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Latihan yang konsisten membuat kemampuan bicaranya maju sangat cepat.",
        targetHanzi = "持续 的 练习 使得 她 的 口语 进步 很 快 。",
        targetPinyin = "Chíxù de liànxí shǐde tā de kǒuyǔ jìnbù hěn kuài .",
        wordChips = listOf("持续:Chíxù", "的:de", "练习:liànxí", "使得:shǐde", "她:tā", "的:de", "口语:kǒuyǔ", "进步:jìnbù", "很:hěn", "快:kuài", "。:."),
        correctAnswer = "持续,的,练习,使得,她,的,口语,进步,很,快,。",
        audioToSpeak = "持续的练习使得她的口语进步很快。"
    ),

    Exercise(
        id = "u178_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dibukanya jalur kereta bawah tanah baru membuat berangkat kerja jauh lebih praktis.",
        targetHanzi = "新 地铁 的 开通 使得 上班 方便 多 了 。",
        targetPinyin = "Xīn dìtiě de kāitōng shǐde shàngbān fāngbiàn duō le .",
        wordChips = listOf("新:Xīn", "地铁:dìtiě", "的:de", "开通:kāitōng", "使得:shǐde", "上班:shàngbān", "方便:fāngbiàn", "多:duō", "了:le", "。:."),
        correctAnswer = "新,地铁,的,开通,使得,上班,方便,多,了,。",
        audioToSpeak = "新地铁的开通使得上班方便多了。"
    )
)
