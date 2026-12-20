package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage4Part1Exercises = listOf(
    Exercise(
        id = "u94_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气候",
        targetPinyin = "qìhòu",
        targetTranslation = "iklim",
        correctAnswer = "iklim",
        audioToSpeak = "气候",
        pictureOptions = listOf(
            PictureOption("u94_s4_p1_opt1_1", "iklim", "", R.drawable.art_weather_sunny, true),
            PictureOption("u94_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u94_s4_p1_opt1_3", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u94_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u94_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perubahan iklim global menimbulkan dampak luas bagi berbagai ekosistem bumi.",
        targetHanzi = "全球 气候 变化 对 地球 生态 产生 了 深远 影响 。",
        targetPinyin = "Quánqiú qìhòu biànhuà duì dìqiú shēngtài chǎnshēng le shēnyuǎn yǐngxiǎng .",
        wordChips = listOf("全球:Quánqiú", "气候:qìhòu", "变化:biànhuà", "对:duì", "地球:dìqiú", "生态:shēngtài", "产生:chǎnshēng", "了:le", "深远:shēnyuǎn", "影响:yǐngxiǎng", "。:."),
        correctAnswer = "全球,气候,变化,对,地球,生态,产生,了,深远,影响,。",
        audioToSpeak = "全球气候变化对地球生态产生了深远影响。"
    ),

    Exercise(
        id = "u94_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s4_p1_m3_1", "气候", "qìhòu", "iklim"),
            MatchPairItem("u94_s4_p1_m3_2", "气温", "qìwēn", "suhu udara"),
            MatchPairItem("u94_s4_p1_m3_3", "冰川", "bīngchuān", "gletser"),
            MatchPairItem("u94_s4_p1_m3_4", "湿润", "shīrùn", "lembap")
        )
    ),

    Exercise(
        id = "u94_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "iklim",
        sentenceWithBlank = "气候 (________)",
        targetHanzi = "气候",
        targetPinyin = "qìhòu",
        correctAnswer = "qihou",
        keyboardKeys = listOf("q", "i", "h", "o", "u", "a", "e", "n", "g", "b", "d", "s"),
        audioToSpeak = "气候"
    ),

    Exercise(
        id = "u94_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perbedaan suhu udara antara siang dan malam di daerah gurun sangat besar.",
        targetHanzi = "沙漠 地区 白天 和 夜晚 的 气温 差距 很大 。",
        targetPinyin = "Shāmò dìqū báitiān hé yèwǎn de qìwēn chājù hěndà .",
        wordChips = listOf("沙漠:Shāmò", "地区:dìqū", "白天:báitiān", "和:hé", "夜晚:yèwǎn", "的:de", "气温:qìwēn", "差距:chājù", "很大:hěndà", "。:."),
        correctAnswer = "沙漠,地区,白天,和,夜晚,的,气温,差距,很大,。",
        illustrationRes = 0,
        audioToSpeak = "沙漠地区白天和夜晚的气温差距很大。"
    ),

    Exercise(
        id = "u94_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 热带 岛屿 气候 湿润 ， 四季 花草 繁茂 。",
        targetPinyin = "Zhèzuò rèdài dǎoyǔ qìhòu shīrùn , sìjì huācǎo fánmào .",
        targetTranslation = "Pulau tropis ini beriklim lembap sehingga bunga dan pepohonan subur sepanjang tahun.",
        correctAnswer = "Zhèzuò rèdài dǎoyǔ qìhòu shīrùn , sìjì huācǎo fánmào .\n这座 热带 岛屿 气候 湿润 ， 四季 花草 繁茂 。",
        options = listOf(
            "Zhèzuò rèdài dǎoyǔ qìhòu shīrùn , sìjì huācǎo fánmào .\n这座 热带 岛屿 气候 湿润 ， 四季 花草 繁茂 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "这座热带岛屿气候湿润，四季花草繁茂。"
    ),

    Exercise(
        id = "u94_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气温",
        targetPinyin = "qìwēn",
        targetTranslation = "suhu udara",
        correctAnswer = "suhu udara",
        audioToSpeak = "气温",
        pictureOptions = listOf(
            PictureOption("u94_s4_p1_opt7_1", "suhu udara", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u94_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u94_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u94_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u94_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu udara",
        sentenceWithBlank = "气温 (________)",
        targetHanzi = "气温",
        targetPinyin = "qìwēn",
        correctAnswer = "qiwen",
        keyboardKeys = listOf("q", "i", "w", "e", "n", "a", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "气温"
    ),

    Exercise(
        id = "u94_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memasuki musim semi, suhu udara perlahan menghangat dan bunga mulai bermekaran.",
        targetHanzi = "进入 春季 后 ， 气温 渐渐 转暖 ， 鲜花 纷纷 绽放 。",
        targetPinyin = "Jìnrù chūnjì hòu , qìwēn jiànjiàn zhuǎnnuǎn , xiānhuā fēnfēn zhànfàng .",
        wordChips = listOf("进入:Jìnrù", "春季:chūnjì", "后:hòu", "，:,", "气温:qìwēn", "渐渐:jiànjiàn", "转暖:zhuǎnnuǎn", "，:,", "鲜花:xiānhuā", "纷纷:fēnfēn", "绽放:zhànfàng", "。:."),
        correctAnswer = "进入,春季,后,，,气温,渐渐,转暖,，,鲜花,纷纷,绽放,。",
        audioToSpeak = "进入春季后，气温渐渐转暖，鲜花纷纷绽放。"
    ),

    Exercise(
        id = "u94_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s4_p1_m10_1", "气候", "qìhòu", "kondisi iklim"),
            MatchPairItem("u94_s4_p1_m10_2", "气温", "qìwēn", "temperatur udara"),
            MatchPairItem("u94_s4_p1_m10_3", "沙漠", "shāmò", "gurun pasir"),
            MatchPairItem("u94_s4_p1_m10_4", "绽放", "zhànfàng", "bermekaran")
        )
    )
)

val bab94Stage4Part2Exercises = listOf(
    Exercise(
        id = "u94_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄氏度",
        targetPinyin = "shèshìdù",
        targetTranslation = "derajat Celsius",
        correctAnswer = "derajat Celsius",
        audioToSpeak = "摄氏度",
        pictureOptions = listOf(
            PictureOption("u94_s4_p2_opt1_1", "derajat Celsius", "", R.drawable.art_weather_hot, true),
            PictureOption("u94_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u94_s4_p2_opt1_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u94_s4_p2_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u94_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Prakiraan cuaca menyebutkan suhu tertinggi besok mencapai tiga puluh lima derajat Celsius.",
        targetHanzi = "天气 预报 说 明天 最高 气温 达到 三十五 摄氏度 。",
        targetPinyin = "Tiānqì yùbào shuō míngtiān zuìgāo qìwēn dádào sānshíwǔ shèshìdù .",
        wordChips = listOf("天气:Tiānqì", "预报:yùbào", "说:shuō", "明天:míngtiān", "最高:zuìgāo", "气温:qìwēn", "达到:dádào", "三十五:sānshíwǔ", "摄氏度:shèshìdù", "。:."),
        correctAnswer = "天气,预报,说,明天,最高,气温,达到,三十五,摄氏度,。",
        audioToSpeak = "天气预报说明天最高气温达到三十五摄氏度。"
    ),

    Exercise(
        id = "u94_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s4_p2_m3_1", "摄氏度", "shèshìdù", "derajat Celsius"),
            MatchPairItem("u94_s4_p2_m3_2", "土", "tǔ", "tanah"),
            MatchPairItem("u94_s4_p2_m3_3", "零下", "língxià", "di bawah nol"),
            MatchPairItem("u94_s4_p2_m3_4", "土壤", "tǔrǎng", "lapisan tanah")
        )
    ),

    Exercise(
        id = "u94_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "derajat Celsius",
        sentenceWithBlank = "摄氏度 (________)",
        targetHanzi = "摄氏度",
        targetPinyin = "shèshìdù",
        correctAnswer = "sheshidu",
        keyboardKeys = listOf("s", "h", "e", "i", "d", "u", "a", "o", "n", "g", "b", "t"),
        audioToSpeak = "摄氏度"
    ),

    Exercise(
        id = "u94_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan musim semi membasahi tanah, benih-benih mulai bertunas dengan subur.",
        targetHanzi = "春雨 滋润 了 土地 ， 种子 开始 破 土 发芽 。",
        targetPinyin = "Chūnyǔ zīrùn le tǔdì , zhǒngzi kāishǐ pò tǔ fāyá .",
        wordChips = listOf("春雨:Chūnyǔ", "滋润:zīrùn", "了:le", "土地:tǔdì", "，:,", "种子:zhǒngzi", "开始:kāishǐ", "破:pò", "土:tǔ", "发芽:fāyá", "。:."),
        correctAnswer = "春雨,滋润,了,土地,，,种子,开始,破,土,发芽,。",
        illustrationRes = 0,
        audioToSpeak = "春雨滋润了土地，种子开始破土发芽。"
    ),

    Exercise(
        id = "u94_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水 在 零 摄氏度 以下 就 会 结冰 变成 固体 。",
        targetPinyin = "Shuǐ zài líng shèshìdù yǐxià jiù huì jiébīng biànchéng gùtǐ .",
        targetTranslation = "Air pada suhu di bawah nol derajat Celsius akan membeku menjadi padat.",
        correctAnswer = "Shuǐ zài líng shèshìdù yǐxià jiù huì jiébīng biànchéng gùtǐ .\n水 在 零 摄氏度 以下 就 会 结冰 变成 固体 。",
        options = listOf(
            "Shuǐ zài líng shèshìdù yǐxià jiù huì jiébīng biànchéng gùtǐ .\n水 在 零 摄氏度 以下 就 会 结冰 变成 固体 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "水在零摄氏度以下就会结冰变成固体。"
    ),

    Exercise(
        id = "u94_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土",
        targetPinyin = "tǔ",
        targetTranslation = "tanah",
        correctAnswer = "tanah",
        audioToSpeak = "土",
        pictureOptions = listOf(
            PictureOption("u94_s4_p2_opt7_1", "tanah", "", R.drawable.art_nature_flower, true),
            PictureOption("u94_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u94_s4_p2_opt7_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u94_s4_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u94_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah",
        sentenceWithBlank = "土 (________)",
        targetHanzi = "土",
        targetPinyin = "tǔ",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "土"
    ),

    Exercise(
        id = "u94_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akar pepohonan yang kokoh dapat menahan tanah dan mencegah erosi saat hujan deras.",
        targetHanzi = "茂密 的 树根 能 牢牢 固 土 防止 水土 流失 。",
        targetPinyin = "Màomì de shùgēn néng láoláo gù tǔ fángzhǐ shuǐtǔ liúshī .",
        wordChips = listOf("茂密:Màomì", "的:de", "树根:shùgēn", "能:néng", "牢牢:láoláo", "固:gù", "土:tǔ", "防止:fángzhǐ", "水土:shuǐtǔ", "流失:liúshī", "。:."),
        correctAnswer = "茂密,的,树根,能,牢牢,固,土,防止,水土,流失,。",
        audioToSpeak = "茂密的树根能牢牢固土防止水土流失。"
    ),

    Exercise(
        id = "u94_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s4_p2_m10_1", "摄氏度", "shèshìdù", "satuan Celsius"),
            MatchPairItem("u94_s4_p2_m10_2", "土", "tǔ", "bumi / tanah"),
            MatchPairItem("u94_s4_p2_m10_3", "发芽", "fāyá", "bertunas"),
            MatchPairItem("u94_s4_p2_m10_4", "预报", "yùbào", "prakiraan cuaca")
        )
    )
)
