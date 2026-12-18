package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage3Part1Exercises = listOf(
    Exercise(
        id = "u84_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大量",
        targetPinyin = "dàliàng",
        targetTranslation = "jumlah besar",
        correctAnswer = "jumlah besar",
        audioToSpeak = "大量",
        pictureOptions = listOf(
            PictureOption("u84_s3_p1_opt1_1", "jumlah besar", "", R.drawable.art_yuan_currency, true),
            PictureOption("u84_s3_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u84_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota ini menanam pepohonan dalam jumlah besar di sepanjang jalan.",
        targetHanzi = "这座 城市 在 路边 种 了 大量 树木 。",
        targetPinyin = "Zhèzuò chéngshì zài lùbiān zhòng le dàliàng shùmù .",
        wordChips = listOf("这座:Zhèzuò", "城市:chéngshì", "在:zài", "路边:lùbiān", "种:zhòng", "了:le", "大量:dàliàng", "树木:shùmù", "。:."),
        correctAnswer = "这座,城市,在,路边,种,了,大量,树木,。",
        audioToSpeak = "这座城市在路边种了大量树木。"
    ),

    Exercise(
        id = "u84_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s3_p1_m3_1", "大量", "dàliàng", "jumlah besar"),
            MatchPairItem("u84_s3_p1_m3_2", "房东", "fángdōng", "pemilik rumah"),
            MatchPairItem("u84_s3_p1_m3_3", "合同", "hétong", "kontrak sewa"),
            MatchPairItem("u84_s3_p1_m3_4", "树木", "shùmù", "pepohonan")
        )
    ),

    Exercise(
        id = "u84_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah besar",
        sentenceWithBlank = "大量 (________)",
        targetHanzi = "大量",
        targetPinyin = "dàliàng",
        correctAnswer = "daliang",
        keyboardKeys = listOf("d", "a", "l", "i", "n", "g", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "大量"
    ),

    Exercise(
        id = "u84_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemilik rumah kami sangat ramah dan selalu membantu saat ada kendala.",
        targetHanzi = "我们 的 房东 非常 热情 ， 经常 帮助 我们 。",
        targetPinyin = "Wǒmen de fángdōng fēicháng rèqíng , jīngcháng bāngzhù wǒmen .",
        wordChips = listOf("我们:Wǒmen", "的:de", "房东:fángdōng", "非常:fēicháng", "热情:rèqíng", "，:,", "经常:jīngcháng", "帮助:bāngzhù", "我们:wǒmen", "。:."),
        correctAnswer = "我们,的,房东,非常,热情,，,经常,帮助,我们,。",
        illustrationRes = 0,
        audioToSpeak = "我们的房东非常热情，经常帮助我们。"
    ),

    Exercise(
        id = "u84_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "装修 这 套 新房 花费 了 大量 时间 和 精力 。",
        targetPinyin = "Zhuāngxiū zhè tào xīnfáng huāfèi le dàliàng shíjiān hé jīnglì .",
        targetTranslation = "Merenovasi rumah baru ini menghabiskan banyak waktu dan tenaga.",
        correctAnswer = "Zhuāngxiū zhè tào xīnfáng huāfèi le dàliàng shíjiān hé jīnglì .\n装修 这 套 新房 花费 了 大量 时间 和 精力 。",
        options = listOf(
            "Zhuāngxiū zhè tào xīnfáng huāfèi le dàliàng shíjiān hé jīnglì .\n装修 这 套 新房 花费 了 大量 时间 和 精力 。",
            "Gēge měi gè xīngqītiān dōu qù yóuyǒngguǎn duànliàn shēntǐ .\n哥哥 每 个 星期天 都 去 游泳馆 锻炼 身体 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu érqiě tòuqì .\n这 件 衬衫 的 面料 非常 舒服 而且 透气 。"
        ),
        audioToSpeak = "装修这套新房花费了大量时间和精力。"
    ),

    Exercise(
        id = "u84_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房东",
        targetPinyin = "fángdōng",
        targetTranslation = "pemilik rumah",
        correctAnswer = "pemilik rumah",
        audioToSpeak = "房东",
        pictureOptions = listOf(
            PictureOption("u84_s3_p1_opt7_1", "pemilik rumah", "", R.drawable.art_work_gentleman, true),
            PictureOption("u84_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u84_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u84_s3_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u84_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemilik rumah",
        sentenceWithBlank = "房东 (________)",
        targetHanzi = "房东",
        targetPinyin = "fángdōng",
        correctAnswer = "fangdong",
        keyboardKeys = listOf("f", "a", "n", "g", "d", "o", "e", "i", "u", "b", "c", "h"),
        audioToSpeak = "房东"
    ),

    Exercise(
        id = "u84_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah menandatangani kontrak sewa satu tahun dengan pemilik rumah.",
        targetHanzi = "我 跟 房东 签 了 一 年 的 租房 合同 。",
        targetPinyin = "Wǒ gēn fángdōng qiān le yì nián de zūfáng hétong .",
        wordChips = listOf("我:Wǒ", "跟:gēn", "房东:fángdōng", "签:qiān", "了:le", "一:yì", "年:nián", "的:de", "租房:zūfáng", "合同:hétong", "。:."),
        correctAnswer = "我,跟,房东,签,了,一,年,的,租房,合同,。",
        audioToSpeak = "我跟房东签了一年的租房合同。"
    ),

    Exercise(
        id = "u84_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s3_p1_m10_1", "大量", "dàliàng", "sangat banyak"),
            MatchPairItem("u84_s3_p1_m10_2", "房东", "fángdōng", "tuan rumah"),
            MatchPairItem("u84_s3_p1_m10_3", "精力", "jīnglì", "tenaga / energi"),
            MatchPairItem("u84_s3_p1_m10_4", "签", "qiān", "menandatangani")
        )
    )
)

val bab84Stage3Part2Exercises = listOf(
    Exercise(
        id = "u84_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房租",
        targetPinyin = "fángzū",
        targetTranslation = "uang sewa rumah",
        correctAnswer = "uang sewa rumah",
        audioToSpeak = "房租",
        pictureOptions = listOf(
            PictureOption("u84_s3_p2_opt1_1", "uang sewa rumah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u84_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u84_s3_p2_opt1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s3_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u84_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap awal bulan saya membayar uang sewa apartemen tepat waktu.",
        targetHanzi = "每个 月初 我 都 按时 交 房租 。",
        targetPinyin = "Měigè yuèchū wǒ dōu ànshí jiāo fángzū .",
        wordChips = listOf("每个:Měigè", "月初:yuèchū", "我:wǒ", "都:dōu", "按时:ànshí", "交:jiāo", "房租:fángzū", "。:."),
        correctAnswer = "每个,月初,我,都,按时,交,房租,。",
        audioToSpeak = "每个月初我都按时交房租。"
    ),

    Exercise(
        id = "u84_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s3_p2_m3_1", "房租", "fángzū", "uang sewa rumah"),
            MatchPairItem("u84_s3_p2_m3_2", "郊区", "jiāoqū", "pinggiran kota"),
            MatchPairItem("u84_s3_p2_m3_3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u84_s3_p2_m3_4", "绿化", "lǜhuà", "penghijauan")
        )
    ),

    Exercise(
        id = "u84_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang sewa rumah",
        sentenceWithBlank = "房租 (________)",
        targetHanzi = "房租",
        targetPinyin = "fángzū",
        correctAnswer = "fangzu",
        keyboardKeys = listOf("f", "a", "n", "g", "z", "u", "e", "i", "o", "b", "c", "h"),
        audioToSpeak = "房租"
    ),

    Exercise(
        id = "u84_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pinggiran kota udaranya bersih dan biaya sewa rumah lebih murah.",
        targetHanzi = "郊区 空气 很 好 ， 房租 也 比 市中心 便宜 。",
        targetPinyin = "Jiāoqū kōngqì hěn hǎo , fángzū yě bǐ shìzhōngxīn piányi .",
        wordChips = listOf("郊区:Jiāoqū", "空气:kōngqì", "很:hěn", "好:hǎo", "，:,", "房租:fángzū", "也:yě", "比:bǐ", "市中心:shìzhōngxīn", "便宜:piányi", "。:."),
        correctAnswer = "郊区,空气,很,好,，,房租,也,比,市中心,便宜,。",
        illustrationRes = 0,
        audioToSpeak = "郊区空气很好，房租也比市中心便宜。"
    ),

    Exercise(
        id = "u84_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 郊区 离 公司 远 一点 ， 但是 环境 很 舒适 。",
        targetPinyin = "Suīrán jiāoqū lí gōngsī yuǎn yìdiǎn , dànshì huánjìng hěn shūshì .",
        targetTranslation = "Meskipun pinggiran kota sedikit jauh dari kantor, lingkungannya sangat nyaman.",
        correctAnswer = "Suīrán jiāoqū lí gōngsī yuǎn yìdiǎn , dànshì huánjìng hěn shūshì .\n虽然 郊区 离 公司 远 一点 ， 但是 环境 很 舒适 。",
        options = listOf(
            "Suīrán jiāoqū lí gōngsī yuǎn yìdiǎn , dànshì huánjìng hěn shūshì .\n虽然 郊区 离 公司 远 一点 ， 但是 环境 很 舒适 。",
            "Māma zài chúfáng lǐ zuò le yì guō rèhūhū de niúròutāng .\n妈妈 在 厨房 里 做 了 一 锅 热乎乎 的 牛肉汤 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi le xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 了 新 词典 。"
        ),
        audioToSpeak = "虽然郊区离公司远一点，但是环境很舒适。"
    ),

    Exercise(
        id = "u84_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "郊区",
        targetPinyin = "jiāoqū",
        targetTranslation = "pinggiran kota",
        correctAnswer = "pinggiran kota",
        audioToSpeak = "郊区",
        pictureOptions = listOf(
            PictureOption("u84_s3_p2_opt7_1", "pinggiran kota", "", R.drawable.art_nature_flower, true),
            PictureOption("u84_s3_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u84_s3_p2_opt7_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u84_s3_p2_opt7_4", "bibi", "", R.drawable.art_rel_aunt, false)
        )
    ),

    Exercise(
        id = "u84_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggiran kota",
        sentenceWithBlank = "郊区 (________)",
        targetHanzi = "郊区",
        targetPinyin = "jiāoqū",
        correctAnswer = "jiaoqu",
        keyboardKeys = listOf("j", "i", "a", "o", "q", "u", "e", "n", "g", "b", "c", "h"),
        audioToSpeak = "郊区"
    ),

    Exercise(
        id = "u84_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak jalur kereta baru dibuka, tinggal di pinggiran kota semakin praktis.",
        targetHanzi = "新 地铁 开通 后 ， 住 在 郊区 也 很 方便 。",
        targetPinyin = "Xīn dìtiě kāitōng hòu , zhù zài jiāoqū yě hěn fāngbiàn .",
        wordChips = listOf("新:Xīn", "地铁:dìtiě", "开通:kāitōng", "后:hòu", "，:,", "住:zhù", "在:zài", "郊区:jiāoqū", "也:yě", "很:hěn", "方便:fāngbiàn", "。:."),
        correctAnswer = "新,地铁,开通,后,，,住,在,郊区,也,很,方便,。",
        audioToSpeak = "新地铁开通后，住在郊区也很方便。"
    ),

    Exercise(
        id = "u84_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s3_p2_m10_1", "房租", "fángzū", "biaya sewa"),
            MatchPairItem("u84_s3_p2_m10_2", "郊区", "jiāoqū", "wilayah pinggiran"),
            MatchPairItem("u84_s3_p2_m10_3", "开通", "kāitōng", "dibuka / beroperasi"),
            MatchPairItem("u84_s3_p2_m10_4", "便宜", "piányi", "murah")
        )
    )
)
