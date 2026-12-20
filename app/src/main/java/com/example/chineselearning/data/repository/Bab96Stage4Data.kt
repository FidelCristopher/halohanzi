package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage4Part1Exercises = listOf(
    Exercise(
        id = "u96_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "许多",
        targetPinyin = "xǔduō",
        targetTranslation = "banyak sekali",
        correctAnswer = "banyak sekali",
        audioToSpeak = "许多",
        pictureOptions = listOf(
            PictureOption("u96_s4_p1_opt1_1", "banyak sekali", "", R.drawable.art_edu_classroom, true),
            PictureOption("u96_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u96_s4_p1_opt1_3", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u96_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u96_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak sekali warga mengikuti seminar penyuluhan hukum yang diadakan balai kota.",
        targetHanzi = "许多 市民 参加 了 社区 举办 的 普法 讲座 。",
        targetPinyin = "Xǔduō shìmín cānjiā le shèqū jǔbàn de pǔfǎ jiǎngzuò .",
        wordChips = listOf("许多:Xǔduō", "市民:shìmín", "参加:cānjiā", "了:le", "社区:shèqū", "举办:jǔbàn", "的:de", "普法:pǔfǎ", "讲座:jiǎngzuò", "。:."),
        correctAnswer = "许多,市民,参加,了,社区,举办,的,普法,讲座,。",
        audioToSpeak = "许多市民参加了社区举办的普法讲座。"
    ),

    Exercise(
        id = "u96_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s4_p1_m3_1", "许多", "xǔduō", "banyak sekali"),
            MatchPairItem("u96_s4_p1_m3_2", "允许", "yǔnxǔ", "mengizinkan"),
            MatchPairItem("u96_s4_p1_m3_3", "普法", "pǔfǎ", "penyuluhan hukum"),
            MatchPairItem("u96_s4_p1_m3_4", "批准", "pīzhǔn", "menyetujui")
        )
    ),

    Exercise(
        id = "u96_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "banyak sekali",
        sentenceWithBlank = "许多 (________)",
        targetHanzi = "许多",
        targetPinyin = "xǔduō",
        correctAnswer = "xuduo",
        keyboardKeys = listOf("x", "u", "d", "o", "a", "e", "i", "n", "g", "b", "h", "s"),
        audioToSpeak = "许多"
    ),

    Exercise(
        id = "u96_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tanpa persetujuan tertulis, tidak diizinkan menyalin atau memublikasikan dokumen ini.",
        targetHanzi = "未经 书面 允许 ， 不得 随意 复制 本 文件 。",
        targetPinyin = "Wèijīng shūmiàn yǔnxǔ , bùdé suíyì fùzhì běn wénjiàn .",
        wordChips = listOf("未经:Wèijīng", "书面:shūmiàn", "允许:yǔnxǔ", "，:,", "不得:bùdé", "随意:suíyì", "复制:fùzhì", "本:běn", "文件:wénjiàn", "。:."),
        correctAnswer = "未经,书面,允许,，,不得,随意,复制,本,文件,。",
        illustrationRes = 0,
        audioToSpeak = "未经书面允许，不得随意复制本文件。"
    ),

    Exercise(
        id = "u96_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 新 法规 解决 了 许多 群众 关心 的 问题 。",
        targetPinyin = "Zhè xiàng xīn fǎguī jiějué le xǔduō qúnzhòng guānxīn de wèntí .",
        targetTranslation = "Peraturan baru ini menyelesaikan banyak sekali persoalan yang menjadi perhatian masyarakat.",
        correctAnswer = "Zhè xiàng xīn fǎguī jiějué le xǔduō qúnzhòng guānxīn de wèntí .\n这 项 新 法规 解决 了 许多 群众 关心 的 问题 。",
        options = listOf(
            "Zhè xiàng xīn fǎguī jiějué le xǔduō qúnzhòng guānxīn de wèntí .\n这 项 新 法规 解决 了 许多 群众 关心 的 问题 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "这项新法规解决了许多群众关心的问题。"
    ),

    Exercise(
        id = "u96_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "允许",
        targetPinyin = "yǔnxǔ",
        targetTranslation = "mengizinkan",
        correctAnswer = "mengizinkan",
        audioToSpeak = "允许",
        pictureOptions = listOf(
            PictureOption("u96_s4_p1_opt7_1", "mengizinkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u96_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u96_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u96_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u96_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengizinkan",
        sentenceWithBlank = "允许 (________)",
        targetHanzi = "允许",
        targetPinyin = "yǔnxǔ",
        correctAnswer = "yunxu",
        keyboardKeys = listOf("y", "u", "n", "x", "a", "e", "i", "o", "g", "b", "d", "s"),
        audioToSpeak = "允许"
    ),

    Exercise(
        id = "u96_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam ruang ujian resmi, peserta tidak diizinkan membawa ponsel.",
        targetHanzi = "考场 纪律 规定 ， 不 允许 考生 携带 手机 入内 。",
        targetPinyin = "Kǎochǎng jìlǜ guīdìng , bù yǔnxǔ kǎoshēng xiédài shǒujī rùnèi .",
        wordChips = listOf("考场:Kǎochǎng", "纪律:jìlǜ", "规定:guīdìng", "，:,", "不:bù", "允许:yǔnxǔ", "考生:kǎoshēng", "携带:xiédài", "手机:shǒujī", "入内:rùnèi", "。:."),
        correctAnswer = "考场,纪律,规定,，,不,允许,考生,携带,手机,入内,。",
        audioToSpeak = "考场纪律规定，不允许考生携带手机入内。"
    ),

    Exercise(
        id = "u96_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s4_p1_m10_1", "许多", "xǔduō", "beragam / banyak"),
            MatchPairItem("u96_s4_p1_m10_2", "允许", "yǔnxǔ", "memberi izin"),
            MatchPairItem("u96_s4_p1_m10_3", "纪律", "jìlǜ", "disiplin / tata tertib"),
            MatchPairItem("u96_s4_p1_m10_4", "法规", "fǎguī", "regulasi / peraturan")
        )
    )
)

val bab96Stage4Part2Exercises = listOf(
    Exercise(
        id = "u96_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早餐",
        targetPinyin = "zǎocān",
        targetTranslation = "sarapan",
        correctAnswer = "sarapan",
        audioToSpeak = "早餐",
        pictureOptions = listOf(
            PictureOption("u96_s4_p2_opt1_1", "sarapan", "", R.drawable.art_food_bread, true),
            PictureOption("u96_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u96_s4_p2_opt1_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u96_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u96_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh kedai sarapan wajib mematuhi standar keamanan dan kebersihan pangan.",
        targetHanzi = "所有 早餐 店 都 必须 符合 食品 安全 标准 。",
        targetPinyin = "Suǒyǒu zǎocān diàn dōu bìxū fúhé shípǐn ānquán biāozhǔn .",
        wordChips = listOf("所有:Suǒyǒu", "早餐:zǎocān", "店:diàn", "都:dōu", "必须:bìxū", "符合:fúhé", "食品:shípǐn", "安全:ānquán", "标准:biāozhǔn", "。:."),
        correctAnswer = "所有,早餐,店,都,必须,符合,食品,安全,标准,。",
        audioToSpeak = "所有早餐店都必须符合食品安全标准。"
    ),

    Exercise(
        id = "u96_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s4_p2_m3_1", "早餐", "zǎocān", "sarapan"),
            MatchPairItem("u96_s4_p2_m3_2", "正常", "zhèngcháng", "normal / teratur"),
            MatchPairItem("u96_s4_p2_m3_3", "标准", "biāozhǔn", "standar"),
            MatchPairItem("u96_s4_p2_m3_4", "运行", "yùnxíng", "beroperasi")
        )
    ),

    Exercise(
        id = "u96_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sarapan",
        sentenceWithBlank = "早餐 (________)",
        targetHanzi = "早餐",
        targetPinyin = "zǎocān",
        correctAnswer = "zaocan",
        keyboardKeys = listOf("z", "a", "o", "c", "n", "e", "i", "u", "g", "b", "d", "s"),
        audioToSpeak = "早餐"
    ),

    Exercise(
        id = "u96_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berkat aturan yang jelas, seluruh layanan kereta dan bus kota beroperasi secara normal.",
        targetHanzi = "在 完善 制度 保障 下 ， 城市 交通 正常 运行 。",
        targetPinyin = "Zài wánshàn zhìdù bǎozhàng xià , chéngshì jiāotōng zhèngcháng yùnxíng .",
        wordChips = listOf("在:Zài", "完善:wánshàn", "制度:zhìdù", "保障:bǎozhàng", "下:xià", "，:,", "城市:chéngshì", "交通:jiāotōng", "正常:zhèngcháng", "运行:yùnxíng", "。:."),
        correctAnswer = "在,完善,制度,保障,下,，,城市,交通,正常,运行,。",
        illustrationRes = 0,
        audioToSpeak = "在完善制度保障下，城市交通正常运行。"
    ),

    Exercise(
        id = "u96_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "按照 规定 ， 地铁 车厢 内 不 允许 吃 早餐 。",
        targetPinyin = "Ànzhào guīdìng , dìtiě chēxiāng nèi bù yǔnxǔ chī zǎocān .",
        targetTranslation = "Sesuai peraturan, di dalam gerbong kereta bawah tanah tidak diizinkan makan sarapan.",
        correctAnswer = "Ànzhào guīdìng , dìtiě chēxiāng nèi bù yǔnxǔ chī zǎocān .\n按照 规定 ， 地铁 车厢 内 不 允许 吃 早餐 。",
        options = listOf(
            "Ànzhào guīdìng , dìtiě chēxiāng nèi bù yǔnxǔ chī zǎocān .\n按照 规定 ， 地铁 车厢 内 不 允许 吃 早餐 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "按照规定，地铁车厢内不允许吃早餐。"
    ),

    Exercise(
        id = "u96_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正常",
        targetPinyin = "zhèngcháng",
        targetTranslation = "normal / teratur",
        correctAnswer = "normal / teratur",
        audioToSpeak = "正常",
        pictureOptions = listOf(
            PictureOption("u96_s4_p2_opt7_1", "normal / teratur", "", R.drawable.art_med_healthy, true),
            PictureOption("u96_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u96_s4_p2_opt7_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u96_s4_p2_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u96_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "normal / teratur",
        sentenceWithBlank = "正常 (________)",
        targetHanzi = "正常",
        targetPinyin = "zhèngcháng",
        correctAnswer = "zhengchang",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "c", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "正常"
    ),

    Exercise(
        id = "u96_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warga tidak boleh mengganggu ketertiban kerja normal di tempat pelayanan umum.",
        targetHanzi = "任何 人 不得 干扰 公共 机构 的 正常 秩序 。",
        targetPinyin = "Rènhé rén bùdé gānrǎo gōnggòng jīgòu de zhèngcháng zhìxù .",
        wordChips = listOf("任何:Rènhé", "人:rén", "不得:bùdé", "干扰:gānrǎo", "公共:gōnggòng", "机构:jīgòu", "的:de", "正常:zhèngcháng", "秩序:zhìxù", "。:."),
        correctAnswer = "任何,人,不得,干扰,公共,机构,的,正常,秩序,。",
        audioToSpeak = "任何人不得干扰公共机构的正常秩序。"
    ),

    Exercise(
        id = "u96_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s4_p2_m10_1", "早餐", "zǎocān", "makan pagi"),
            MatchPairItem("u96_s4_p2_m10_2", "正常", "zhèngcháng", "berjalan wajar"),
            MatchPairItem("u96_s4_p2_m10_3", "车厢", "chēxiāng", "gerbong kereta"),
            MatchPairItem("u96_s4_p2_m10_4", "保障", "bǎozhàng", "jaminan / perlindungan")
        )
    )
)
