package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 76: Internet, Aplikasi & Komunikasi Digital - STAGE 5
// =========================================================================

val bab76Stage5Part1Exercises = listOf(
    Exercise(
        id = "u76_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信号",
        targetPinyin = "xìnhào",
        targetTranslation = "sinyal",
        correctAnswer = "sinyal",
        audioToSpeak = "信号",
        pictureOptions = listOf(
            PictureOption("u76_s5_p1_opt1_1", "sinyal", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u76_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u76_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u76_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u76_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam lift sinyal ponsel agak lemah sehingga suara terputus.",
        targetHanzi = "电梯 里 手机 信号 不 太 好 声音 有点 断续",
        targetPinyin = "Diàntī li shǒujī xìnhào bú tài hǎo shēngyīn yǒudiǎn duànxù",
        wordChips = listOf("电梯:Diàntī", "里:li", "手机:shǒujī", "信号:xìnhào", "不:bú", "太:tài", "好:hǎo", "声音:shēngyīn", "有点:yǒudiǎn", "断续:duànxù"),
        correctAnswer = "电梯,里,手机,信号,不,太,好,声音,有点,断续",
        audioToSpeak = "电梯里手机信号不太好，声音有点断续。"
    ),

    Exercise(
        id = "u76_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s5_p1_m3_1", "信号", "xìnhào", "sinyal"),
            MatchPairItem("u76_s5_p1_m3_2", "信息", "xìnxī", "informasi / pesan"),
            MatchPairItem("u76_s5_p1_m3_3", "保护", "bǎohù", "melindungi"),
            MatchPairItem("u76_s5_p1_m3_4", "隐私", "yǐnsī", "privasi")
        )
    ),

    Exercise(
        id = "u76_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sinyal",
        sentenceWithBlank = "信号 (________)",
        targetHanzi = "信号",
        targetPinyin = "xìnhào",
        correctAnswer = "xinhao",
        keyboardKeys = listOf("x", "i", "n", "h", "a", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "信号"
    ),

    Exercise(
        id = "u76_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berselancar di internet kita wajib melindungi informasi pribadi dengan baik.",
        targetHanzi = "上网 时 我们 务必 保护 好 个人 隐私 信息",
        targetPinyin = "Shàngwǎng shí wǒmen wùbì bǎohù hǎo gèrén yǐnsī xìnxī",
        wordChips = listOf("上网:Shàngwǎng", "时:shí", "我们:wǒmen", "务必:wùbì", "保护:bǎohù", "好:hǎo", "个人:gèrén", "隐私:yǐnsī", "信息:xìnxī"),
        correctAnswer = "上网,时,我们,务必,保护,好,个人,隐私,信息",
        illustrationRes = 0,
        audioToSpeak = "上网时我们务必保护好个人隐私信息。"
    ),

    Exercise(
        id = "u76_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这片 办公区 的 网络 信号 非常 稳定 流畅 。",
        targetPinyin = "Zhèpiàn bàngōngqū de wǎngluò xìnhào fēicháng wěndìng liúchàng .",
        targetTranslation = "Jaringan sinyal di kawasan perkantoran ini sangat cepat dan stabil.",
        correctAnswer = "Zhèpiàn bàngōngqū de wǎngluò xìnhào fēicháng wěndìng liúchàng .\n这片 办公区 的 网络 信号 非常 稳定 流畅 。",
        options = listOf(
            "Zhèpiàn bàngōngqū de wǎngluò xìnhào fēicháng wěndìng liúchàng .\n这片 办公区 的 网络 信号 非常 稳定 流畅 。",
            "Zhèjiā chuántǒng shūdiàn de yuèdú fēnwéi fēicháng ānjìng shūshì .\n这家 传统 书店 的 阅读 氛围 非常 安静 舒适 。",
            "Zhètiáo hǎi'àn gōnglù de rìluò jǐngsè fēicháng zhuànglì mírén .\n这条 海岸 公路 的 日落 景色 非常 壮丽 迷人 。"
        ),
        audioToSpeak = "这片办公区的网络信号非常稳定流畅。"
    ),

    Exercise(
        id = "u76_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信息",
        targetPinyin = "xìnxī",
        targetTranslation = "informasi",
        correctAnswer = "informasi",
        audioToSpeak = "信息",
        pictureOptions = listOf(
            PictureOption("u76_s5_p1_opt7_1", "informasi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u76_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u76_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u76_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u76_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "informasi / pesan",
        sentenceWithBlank = "信息 (________)",
        targetHanzi = "信息",
        targetPinyin = "xìnxī",
        correctAnswer = "xinxi",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "信息"
    ),

    Exercise(
        id = "u76_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Situs web resmi menyediakan informasi pendaftaran yang akurat dan lengkap.",
        targetHanzi = "官方 网站 提供 准确 全面 的 报名 信息",
        targetPinyin = "Guānfāng wǎngzhàn tígōng zhǔnquè quánmiàn de bàomíng xìnxī",
        wordChips = listOf("官方:Guānfāng", "网站:wǎngzhàn", "提供:tígōng", "准确:zhǔnquè", "全面:quánmiàn", "的:de", "报名:bàomíng", "信息:xìnxī"),
        correctAnswer = "官方,网站,提供,准确,全面,的,报名,信息",
        audioToSpeak = "官方网站提供准确全面的报名信息。"
    ),

    Exercise(
        id = "u76_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s5_p1_m10_1", "信号", "xìnhào", "sinyal"),
            MatchPairItem("u76_s5_p1_m10_2", "信息", "xìnxī", "informasi"),
            MatchPairItem("u76_s5_p1_m10_3", "稳定", "wěndìng", "stabil"),
            MatchPairItem("u76_s5_p1_m10_4", "网站", "wǎngzhàn", "situs web")
        )
    )
)

val bab76Stage5Part2Exercises = listOf(
    Exercise(
        id = "u76_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专门",
        targetPinyin = "zhuānmén",
        targetTranslation = "secara khusus",
        correctAnswer = "secara khusus",
        audioToSpeak = "专门",
        pictureOptions = listOf(
            PictureOption("u76_s5_p2_opt1_1", "secara khusus", "", R.drawable.art_person_guru, true),
            PictureOption("u76_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u76_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u76_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u76_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aplikasi ini dirancang secara khusus untuk membantu belajar bahasa Mandarin.",
        targetHanzi = "这款 应用 是 专门 为 学习 汉语 设计 的",
        targetPinyin = "Zhèkuǎn yìngyòng shì zhuānmén wèi xuéxí Hànyǔ shèjì de",
        wordChips = listOf("这款:Zhèkuǎn", "应用:yìngyòng", "是:shì", "专门:zhuānmén", "为:wèi", "学习:xuéxí", "汉语:Hànyǔ", "设计:shèjì", "的:de"),
        correctAnswer = "这款,应用,是,专门,为,学习,汉语,设计,的",
        audioToSpeak = "这款应用是专门为学习汉语设计的。"
    ),

    Exercise(
        id = "u76_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s5_p2_m3_1", "专门", "zhuānmén", "secara khusus"),
            MatchPairItem("u76_s5_p2_m3_2", "资料", "zīliào", "data / bahan materi"),
            MatchPairItem("u76_s5_p2_m3_3", "下载", "xiàzài", "mengunduh"),
            MatchPairItem("u76_s5_p2_m3_4", "保存", "bǎocún", "menyimpan")
        )
    ),

    Exercise(
        id = "u76_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara khusus",
        sentenceWithBlank = "专门 (________)",
        targetHanzi = "专门",
        targetPinyin = "zhuānmén",
        correctAnswer = "zhuanmen",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "m", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "专门"
    ),

    Exercise(
        id = "u76_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mengunduh dan menyimpan semua materi belajar di komputer.",
        targetHanzi = "我 已经 把 学习 资料 下载 并 保存 好 了",
        targetPinyin = "Wǒ yǐjīng bǎ xuéxí zīliào xiàzài bìng bǎocún hǎo le",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "把:bǎ", "学习:xuéxí", "资料:zīliào", "下载:xiàzài", "并:bìng", "保存:bǎocún", "好:hǎo", "了:le"),
        correctAnswer = "我,已经,把,学习,资料,下载,并,保存,好,了",
        illustrationRes = 0,
        audioToSpeak = "我已经把学习资料下载并保存好了。"
    ),

    Exercise(
        id = "u76_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 写好 论文 ， 他 查阅 了 大量 参考 资料 。",
        targetPinyin = "Wèile xiěhǎo lùnwén , tā cháyuè le dàliàng cānkǎo zīliào .",
        targetTranslation = "Untuk menulis makalah ini dia mengumpulkan banyak data referensi.",
        correctAnswer = "Wèile xiěhǎo lùnwén , tā cháyuè le dàliàng cānkǎo zīliào .\n为了 写好 论文 ， 他 查阅 了 大量 参考 资料 。",
        options = listOf(
            "Wèile xiěhǎo lùnwén , tā cháyuè le dàliàng cānkǎo zīliào .\n为了 写好 论文 ， 他 查阅 了 大量 参考 资料 。",
            "Wèile zuòhǎo dàngāo , tā zhǔnbèi le xīnxiān nǎiyóu shuǐguǒ .\n为了 做好 蛋糕 ， 她 准备 了 新鲜 奶油 水果 。",
            "Wèile gǎnshàng fēijī , wǒmen tíqián liǎngxiǎoshí chūfā jīchǎng .\n为了 赶上 飞机 ， 我们 提前 两小时 出发 机场 。"
        ),
        audioToSpeak = "为了写好论文，他查阅了大量参考资料。"
    ),

    Exercise(
        id = "u76_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资料",
        targetPinyin = "zīliào",
        targetTranslation = "data / bahan materi",
        correctAnswer = "data / bahan materi",
        audioToSpeak = "资料",
        pictureOptions = listOf(
            PictureOption("u76_s5_p2_opt7_1", "data / bahan materi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u76_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u76_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u76_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u76_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "data / bahan materi",
        sentenceWithBlank = "资料 (________)",
        targetHanzi = "资料",
        targetPinyin = "zīliào",
        correctAnswer = "ziliao",
        keyboardKeys = listOf("z", "i", "l", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "资料"
    ),

    Exercise(
        id = "u76_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan membentuk tim khusus untuk menjaga keamanan sistem informasi.",
        targetHanzi = "公司 专门 成立 团队 负责 信息 安全 保护",
        targetPinyin = "Gōngsī zhuānmén chénglì tuánduì fùzé xìnxī ānquán bǎohù",
        wordChips = listOf("公司:Gōngsī", "专门:zhuānmén", "成立:chénglì", "团队:tuánduì", "负责:fùzé", "信息:xìnxī", "安全:ānquán", "保护:bǎohù"),
        correctAnswer = "公司,专门,成立,团队,负责,信息,安全,保护",
        audioToSpeak = "公司专门成立团队负责信息安全保护。"
    ),

    Exercise(
        id = "u76_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s5_p2_m10_1", "信号", "xìnhào", "sinyal"),
            MatchPairItem("u76_s5_p2_m10_2", "信息", "xìnxī", "informasi"),
            MatchPairItem("u76_s5_p2_m10_3", "专门", "zhuānmén", "secara khusus"),
            MatchPairItem("u76_s5_p2_m10_4", "资料", "zīliào", "data / materi")
        )
    )
)
