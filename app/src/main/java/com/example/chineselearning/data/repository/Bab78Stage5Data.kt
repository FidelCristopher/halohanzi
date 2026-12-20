package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 78: Media Massa, Berita & Iklan - STAGE 5
// =========================================================================

val bab78Stage5Part1Exercises = listOf(
    Exercise(
        id = "u78_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闻",
        targetPinyin = "wén",
        targetTranslation = "mencium aroma",
        correctAnswer = "mencium aroma",
        audioToSpeak = "闻",
        pictureOptions = listOf(
            PictureOption("u78_s5_p1_opt1_1", "mencium aroma", "", R.drawable.art_body_nose, true),
            PictureOption("u78_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u78_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u78_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u78_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu masuk pintu saya langsung mencium aroma harum kopi segar.",
        targetHanzi = "一 进门 我 就 闻 到 了 香浓 的 咖啡味",
        targetPinyin = "Yī jìnmén wǒ jiù wén dào le xiāngnóng de kāfēiwèi",
        wordChips = listOf("一:Yī", "进门:jìnmén", "我:wǒ", "就:jiù", "闻:wén", "到:dào", "了:le", "香浓:xiāngnóng", "的:de", "咖啡味:kāfēiwèi"),
        correctAnswer = "一,进门,我,就,闻,到,了,香浓,的,咖啡味",
        audioToSpeak = "一进门我就闻到了香浓的咖啡味。"
    ),

    Exercise(
        id = "u78_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s5_p1_m3_1", "闻", "wén", "mencium aroma"),
            MatchPairItem("u78_s5_p1_m3_2", "杂志", "zázhì", "majalah"),
            MatchPairItem("u78_s5_p1_m3_3", "订阅", "dìngyuè", "berlangganan"),
            MatchPairItem("u78_s5_p1_m3_4", "花香", "huāxiāng", "aroma bunga")
        )
    ),

    Exercise(
        id = "u78_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencium aroma",
        sentenceWithBlank = "闻 (________)",
        targetHanzi = "闻",
        targetPinyin = "wén",
        correctAnswer = "wen",
        keyboardKeys = listOf("w", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "闻"
    ),

    Exercise(
        id = "u78_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap bulan saya berlangganan majalah sains dan majalah ekonomi.",
        targetHanzi = "我 每个月 都 订阅 科技 和 财经 杂志",
        targetPinyin = "Wǒ měigèyuè dōu dìngyuè kējì hé cáijīng zázhì",
        wordChips = listOf("我:Wǒ", "每个月:měigèyuè", "都:dōu", "订阅:dìngyuè", "科技:kējì", "和:hé", "财经:cáijīng", "杂志:zázhì"),
        correctAnswer = "我,每个月,都,订阅,科技,和,财经,杂志",
        illustrationRes = 0,
        audioToSpeak = "我每个月都订阅科技和财经杂志。"
    ),

    Exercise(
        id = "u78_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最新 一期 杂志 上 的 专题 报道 很有 深度 。",
        targetPinyin = "Zuìxīn yìqī zázhì shang de zhuāntí bàodào hěnyǒu shēndù .",
        targetTranslation = "Artikel fitur dalam majalah edisi terbaru ini diulas sangat mendalam.",
        correctAnswer = "Zuìxīn yìqī zázhì shang de zhuāntí bàodào hěnyǒu shēndù .\n最新 一期 杂志 上 的 专题 报道 很有 深度 。",
        options = listOf(
            "Zuìxīn yìqī zázhì shang de zhuāntí bàodào hěnyǒu shēndù .\n最新 一期 杂志 上 的 专题 报道 很有 深度 。",
            "Jīntiān zǎoshang cāochǎng shang de tǐyù xùnliàn fēicháng rèliè .\n今天 早上 操场 上 的 体育 训练 非常 热烈 。",
            "Zhōumò gōngyuán húmiàn shang de cǎisè xiǎochuán qīngqīng piāofú .\n周末 公园 湖面 上 的 彩色 小船 轻轻 漂浮 。"
        ),
        audioToSpeak = "最新一期杂志上的专题报道很有深度。"
    ),

    Exercise(
        id = "u78_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杂志",
        targetPinyin = "zázhì",
        targetTranslation = "majalah",
        correctAnswer = "majalah",
        audioToSpeak = "杂志",
        pictureOptions = listOf(
            PictureOption("u78_s5_p1_opt7_1", "majalah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u78_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u78_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u78_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u78_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "majalah",
        sentenceWithBlank = "杂志 (________)",
        targetHanzi = "杂志",
        targetPinyin = "zázhì",
        correctAnswer = "zazhi",
        keyboardKeys = listOf("z", "a", "h", "i", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "杂志"
    ),

    Exercise(
        id = "u78_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berjalan di taman musim semi kita bisa mencium harum bunga segar.",
        targetHanzi = "走 在 春天 公园 里 能 闻 到 阵阵 花香",
        targetPinyin = "Zǒu zài chūntiān gōngyuán li néng wén dào zhènzhèn huāxiāng",
        wordChips = listOf("走:Zǒu", "在:zài", "春天:chūntiān", "公园:gōngyuán", "里:li", "能:néng", "闻:wén", "到:dào", "阵阵:zhènzhèn", "花香:huāxiāng"),
        correctAnswer = "走,在,春天,公园,里,能,闻,到,阵阵,花香",
        audioToSpeak = "走在春天公园里能闻到阵阵花香。"
    ),

    Exercise(
        id = "u78_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s5_p1_m10_1", "闻", "wén", "mencium aroma"),
            MatchPairItem("u78_s5_p1_m10_2", "杂志", "zázhì", "majalah"),
            MatchPairItem("u78_s5_p1_m10_3", "专题", "zhuāntí", "topik khusus / fitur"),
            MatchPairItem("u78_s5_p1_m10_4", "深度", "shēndù", "kedalaman")
        )
    )
)

val bab78Stage5Part2Exercises = listOf(
    Exercise(
        id = "u78_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指出",
        targetPinyin = "zhǐchū",
        targetTranslation = "menunjukkan / menyoroti",
        correctAnswer = "menunjukkan / menyoroti",
        audioToSpeak = "指出",
        pictureOptions = listOf(
            PictureOption("u78_s5_p2_opt1_1", "menunjukkan / menyoroti", "", R.drawable.art_person_guru, true),
            PictureOption("u78_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u78_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u78_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u78_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam wawancara media pakar menyoroti pentingnya perlindungan data pribadi.",
        targetHanzi = "专家 在 采访 中 指出 保护 数据 非常 重要",
        targetPinyin = "Zhuānjiā zài cǎifǎng zhōng zhǐchū bǎohù shùjù fēicháng zhòngyào",
        wordChips = listOf("专家:Zhuānjiā", "在:zài", "采访:cǎifǎng", "中:zhōng", "指出:zhǐchū", "保护:bǎohù", "数据:shùjù", "非常:fēicháng", "重要:zhòngyào"),
        correctAnswer = "专家,在,采访,中,指出,保护,数据,非常,重要",
        audioToSpeak = "专家在采访中指出，保护数据非常重要。"
    ),

    Exercise(
        id = "u78_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s5_p2_m3_1", "指出", "zhǐchū", "menunjukkan / soroti"),
            MatchPairItem("u78_s5_p2_m3_2", "纸巾", "zhǐjīn", "tisu / serbet kertas"),
            MatchPairItem("u78_s5_p2_m3_3", "专家", "zhuānjiā", "pakar / ahli"),
            MatchPairItem("u78_s5_p2_m3_4", "关键", "guānjiàn", "kunci / inti")
        )
    ),

    Exercise(
        id = "u78_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunjukkan / menyoroti",
        sentenceWithBlank = "指出 (________)",
        targetHanzi = "指出",
        targetPinyin = "zhǐchū",
        correctAnswer = "zhichu",
        keyboardKeys = listOf("z", "h", "i", "c", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "指出"
    ),

    Exercise(
        id = "u78_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas meja makan sudah tersedia sekotak kertas tisu bersih.",
        targetHanzi = "餐桌 上 已经 放好 了 一盒 干净 的 纸巾",
        targetPinyin = "Cānzhuō shang yǐjīng fànghǎo le yìhé gānjìng de zhǐjīn",
        wordChips = listOf("餐桌:Cānzhuō", "上:shang", "已经:yǐjīng", "放好:fànghǎo", "了:le", "一盒:yìhé", "干净:gānjìng", "的:de", "纸巾:zhǐjīn"),
        correctAnswer = "餐桌,上,已经,放好,了,一盒,干净,的,纸巾",
        illustrationRes = 0,
        audioToSpeak = "餐桌上已经放好了一盒干净的纸巾。"
    ),

    Exercise(
        id = "u78_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "麻烦 你 递 给 我 一张 桌上 的 纸巾 吧 。",
        targetPinyin = "Máfan nǐ dì gěi wǒ yìzhāng zhuōshang de zhǐjīn ba .",
        targetTranslation = "Permisi, tolong ambilkan saya selembar tisu kertas di meja.",
        correctAnswer = "Máfan nǐ dì gěi wǒ yìzhāng zhuōshang de zhǐjīn ba .\n麻烦 你 递 给 我 一张 桌上 的 纸巾 吧 。",
        options = listOf(
            "Máfan nǐ dì gěi wǒ yìzhāng zhuōshang de zhǐjīn ba .\n麻烦 你 递 给 我 一张 桌上 的 纸巾 吧 。",
            "Máfan nǐ bāng wǒ dǎkāi jiàoshì de qiánmiàn chuānghu ba .\n麻烦 你 帮 我 打开 教室 的 前面 窗户 吧 。",
            "Máfan nǐ bāng wǒ chácha míngtiān de lièchē shíkè ba .\n麻烦 你 帮 我 查查 明天 的 列车 时刻 吧 。"
        ),
        audioToSpeak = "麻烦你递给我一张桌上的纸巾吧。"
    ),

    Exercise(
        id = "u78_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纸巾",
        targetPinyin = "zhǐjīn",
        targetTranslation = "tisu / serbet kertas",
        correctAnswer = "tisu / serbet kertas",
        audioToSpeak = "纸巾",
        pictureOptions = listOf(
            PictureOption("u78_s5_p2_opt7_1", "tisu / serbet kertas", "", R.drawable.art_clean_bath, true),
            PictureOption("u78_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u78_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u78_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u78_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tisu / serbet kertas",
        sentenceWithBlank = "纸巾 (________)",
        targetHanzi = "纸巾",
        targetPinyin = "zhǐjīn",
        correctAnswer = "zhijin",
        keyboardKeys = listOf("z", "h", "i", "j", "n", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "纸巾"
    ),

    Exercise(
        id = "u78_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan berita itu secara objektif menunjukkan letak permasalahan utama.",
        targetHanzi = "这篇 报道 客观 地 指出 了 问题 的 关键",
        targetPinyin = "Zhèpiān bàodào kèguān de zhǐchū le wèntí de guānjiàn",
        wordChips = listOf("这篇:Zhèpiān", "报道:bàodào", "客观:kèguān", "地:de", "指出:zhǐchū", "了:le", "问题:wèntí", "的:de", "关键:guānjiàn"),
        correctAnswer = "这篇,报道,客观,地,指出,了,问题,的,关键",
        audioToSpeak = "这篇报道客观地指出了问题的关键。"
    ),

    Exercise(
        id = "u78_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s5_p2_m10_1", "闻", "wén", "mencium aroma"),
            MatchPairItem("u78_s5_p2_m10_2", "杂志", "zázhì", "majalah"),
            MatchPairItem("u78_s5_p2_m10_3", "指出", "zhǐchū", "menunjukkan"),
            MatchPairItem("u78_s5_p2_m10_4", "纸巾", "zhǐjīn", "tisu / serbet")
        )
    )
)
