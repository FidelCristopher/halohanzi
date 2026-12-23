package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 106 (NEW HSK 5) - STAGE 3: Seruan, Interjeksi & Nuansa Percakapan
// =========================================================================

val bab106Stage3Part1Exercises = listOf(
    Exercise(
        id = "u106_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今日",
        targetPinyin = "jīnrì",
        targetTranslation = "hari ini (formal)",
        correctAnswer = "hari ini (formal)",
        audioToSpeak = "今日",
        pictureOptions = listOf(
            PictureOption("u106_s3_p1_o1_1", "hari ini (formal)", "", R.drawable.art_cal_today, true),
            PictureOption("u106_s3_p1_o1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u106_s3_p1_o1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u106_s3_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u106_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berita hari ini melaporkan cuaca cerah di seluruh kota.",
        targetHanzi = "今日 新闻 报道 全 市 天气 晴朗",
        targetPinyin = "Jīnrì xīnwén bàodào quán shì tiānqì qínglǎng",
        wordChips = listOf("今日:Jīnrì", "新闻:xīnwén", "报道:bàodào", "全:quán", "市:shì", "天气:tiānqì", "晴朗:qínglǎng"),
        correctAnswer = "今日,新闻,报道,全,市,天气,晴朗",
        audioToSpeak = "今日新闻报道全市天气晴朗。"
    ),

    Exercise(
        id = "u106_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s3_p1_m1_1", "今日", "jīnrì", "hari ini (formal)"),
            MatchPairItem("u106_s3_p1_m1_2", "近日", "jìnrì", "baru-baru ini"),
            MatchPairItem("u106_s3_p1_m1_3", "新闻", "xīnwén", "berita"),
            MatchPairItem("u106_s3_p1_m1_4", "晴朗", "qínglǎng", "cerah")
        )
    ),

    Exercise(
        id = "u106_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari ini (formal)",
        sentenceWithBlank = "今日 (________)",
        targetHanzi = "今日",
        targetPinyin = "jīnrì",
        correctAnswer = "jinri",
        keyboardKeys = listOf("j", "i", "n", "r", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "今日"
    ),

    Exercise(
        id = "u106_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baru-baru ini suhu udara pagi dan malam berubah besar.",
        targetHanzi = "近日 早晚 的 气温 变化 非常 大",
        targetPinyin = "Jìnrì zǎowǎn de qìwēn biànhuà fēicháng dà",
        wordChips = listOf("近日:Jìnrì", "早晚:zǎowǎn", "的:de", "气温:qìwēn", "变化:biànhuà", "非常:fēicháng", "大:dà"),
        correctAnswer = "近日,早晚,的,气温,变化,非常,大",
        illustrationRes = 0,
        audioToSpeak = "近日早晚的气温变化非常大。"
    ),

    Exercise(
        id = "u106_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近日 来 图书馆 看书 的 读者 明显 增加",
        targetPinyin = "Jìnrì lái túshūguǎn kànshū de dúzhě míngxiǎn zēngjiā",
        targetTranslation = "Baru-baru ini jumlah pengunjung perpustakaan meningkat pesat.",
        correctAnswer = "Jìnrì lái túshūguǎn kànshū de dúzhě míngxiǎn zēngjiā\n近日 来 图书馆 看书 的 读者 明显 增加",
        options = listOf(
            "Jìnrì lái túshūguǎn kànshū de dúzhě míngxiǎn zēngjiā\n近日 来 图书馆 看书 的 读者 明显 增加",
            "Qùnián qù gōngyuán pǎobù de shìmín quánbù xiūxi\n去年 去 公园 跑步 的 市民 全部 休息",
            "Míngtiān zǎoshang jiàoshì lǐmiàn méiyǒu ānpái kèchéng\n明天 早上 教室 里面 没有 安排 课程"
        ),
        audioToSpeak = "近日来图书馆看书的读者明显增加。"
    ),

    Exercise(
        id = "u106_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近日",
        targetPinyin = "jìnrì",
        targetTranslation = "baru-baru ini",
        correctAnswer = "baru-baru ini",
        audioToSpeak = "近日",
        pictureOptions = listOf(
            PictureOption("u106_s3_p1_o7_1", "baru-baru ini", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u106_s3_p1_o7_2", "mi kuah", "", R.drawable.art_food_noodles, false),
            PictureOption("u106_s3_p1_o7_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u106_s3_p1_o7_4", "lari pagi", "", R.drawable.art_sport_running, false)
        )
    ),

    Exercise(
        id = "u106_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru-baru ini",
        sentenceWithBlank = "近日 (________)",
        targetHanzi = "近日",
        targetPinyin = "jìnrì",
        correctAnswer = "jinri",
        keyboardKeys = listOf("j", "i", "n", "r", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "近日"
    ),

    Exercise(
        id = "u106_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Acara pameran seni resmi dibuka mulai hari ini.",
        targetHanzi = "艺术 展览 从 今日 起 正式 开放",
        targetPinyin = "Yìshù zhǎnlǎn cóng jīnrì qǐ zhèngshì kāifàng",
        wordChips = listOf("艺术:Yìshù", "展览:zhǎnlǎn", "从:cóng", "今日:jīnrì", "起:qǐ", "正式:zhèngshì", "开放:kāifàng"),
        correctAnswer = "艺术,展览,从,今日,起,正式,开放",
        audioToSpeak = "艺术展览从今日起正式开放。"
    ),

    Exercise(
        id = "u106_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s3_p1_m2_1", "今日", "jīnrì", "hari ini"),
            MatchPairItem("u106_s3_p1_m2_2", "近日", "jìnrì", "belakangan ini"),
            MatchPairItem("u106_s3_p1_m2_3", "气温", "qìwēn", "suhu udara"),
            MatchPairItem("u106_s3_p1_m2_4", "展览", "zhǎnlǎn", "pameran")
        )
    )
)

val bab106Stage3Part2Exercises = listOf(
    Exercise(
        id = "u106_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒吧",
        targetPinyin = "jiǔbā",
        targetTranslation = "bar / kedai minuman",
        correctAnswer = "bar / kedai minuman",
        audioToSpeak = "酒吧",
        pictureOptions = listOf(
            PictureOption("u106_s3_p2_o1_1", "bar / kedai minuman", "", R.drawable.art_food_restaurant, true),
            PictureOption("u106_s3_p2_o1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u106_s3_p2_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u106_s3_p2_o1_4", "mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u106_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari kedai musik itu selalu ramai dikunjungi.",
        targetHanzi = "晚上 这 家 音乐 酒吧 总是 很 热闹",
        targetPinyin = "Wǎnshang zhè jiā yīnyuè jiǔbā zǒngshì hěn rènao",
        wordChips = listOf("晚上:Wǎnshang", "这:zhè", "家:jiā", "音乐:yīnyuè", "酒吧:jiǔbā", "总是:zǒngshì", "很:hěn", "热闹:rènao"),
        correctAnswer = "晚上,这,家,音乐,酒吧,总是,很,热闹",
        audioToSpeak = "晚上这家音乐酒吧总是很热闹。"
    ),

    Exercise(
        id = "u106_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s3_p2_m1_1", "酒吧", "jiǔbā", "bar / kedai minuman"),
            MatchPairItem("u106_s3_p2_m1_2", "难以", "nányǐ", "sulit untuk"),
            MatchPairItem("u106_s3_p2_m1_3", "热闹", "rènao", "ramai meriah"),
            MatchPairItem("u106_s3_p2_m1_4", "相信", "xiāngxìn", "percaya")
        )
    ),

    Exercise(
        id = "u106_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bar / kedai minuman",
        sentenceWithBlank = "酒吧 (________)",
        targetHanzi = "酒吧",
        targetPinyin = "jiǔbā",
        correctAnswer = "jiuba",
        keyboardKeys = listOf("j", "i", "u", "b", "a", "e", "o", "d", "g", "h", "l", "m"),
        audioToSpeak = "酒吧"
    ),

    Exercise(
        id = "u106_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan indah ini sungguh sulit untuk dilupakan.",
        targetHanzi = "这里 美丽 的 风景 实在 难以 忘记",
        targetPinyin = "Zhèlǐ měilì de fēngjǐng shízài nányǐ wàngjì",
        wordChips = listOf("这里:Zhèlǐ", "美丽:měilì", "的:de", "风景:fēngjǐng", "实在:shízài", "难以:nányǐ", "忘记:wàngjì"),
        correctAnswer = "这里,美丽,的,风景,实在,难以,忘记",
        illustrationRes = 0,
        audioToSpeak = "这里美丽的风景实在难以忘记。"
    ),

    Exercise(
        id = "u106_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 城市 的 发展 速度 令人 难以 相信",
        targetPinyin = "Zhè zuò chéngshì de fāzhǎn sùdù lìngrén nányǐ xiāngxìn",
        targetTranslation = "Kecepatan perkembangan kota ini sungguh sulit dipercaya.",
        correctAnswer = "Zhè zuò chéngshì de fāzhǎn sùdù lìngrén nányǐ xiāngxìn\n这 座 城市 的 发展 速度 令人 难以 相信",
        options = listOf(
            "Zhè zuò chéngshì de fāzhǎn sùdù lìngrén nányǐ xiāngxìn\n这 座 城市 的 发展 速度 令人 难以 相信",
            "Zhè zuò chéngshì de gōngyuán ménpiào fēicháng piányi shíhuì\n这 座 城市 的 公园 门票 非常 便宜 实惠",
            "Zhè jiā shāngdiàn de shuǐguǒ měitiān dōu hěn xīnxiān\n这 家 商店 的 水果 每天 都 很 新鲜"
        ),
        audioToSpeak = "这座城市的发展速度令人难以相信。"
    ),

    Exercise(
        id = "u106_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难以",
        targetPinyin = "nányǐ",
        targetTranslation = "sulit untuk",
        correctAnswer = "sulit untuk",
        audioToSpeak = "难以",
        pictureOptions = listOf(
            PictureOption("u106_s3_p2_o7_1", "sulit untuk", "", R.drawable.art_log_question, true),
            PictureOption("u106_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u106_s3_p2_o7_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u106_s3_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u106_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sulit untuk",
        sentenceWithBlank = "难以 (________)",
        targetHanzi = "难以",
        targetPinyin = "nányǐ",
        correctAnswer = "nanyi",
        keyboardKeys = listOf("n", "a", "y", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "难以"
    ),

    Exercise(
        id = "u106_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal rumit itu sulit diselesaikan dalam waktu singkat.",
        targetHanzi = "这个 复杂 问题 短 时间 内 难以 解决",
        targetPinyin = "Zhège fùzá wèntí duǎn shíjiān nèi nányǐ jiějué",
        wordChips = listOf("这个:Zhège", "复杂:fùzá", "问题:wèntí", "短:duǎn", "时间:shíjiān", "内:nèi", "难以:nányǐ", "解决:jiějué"),
        correctAnswer = "这个,复杂,问题,短,时间,内,难以,解决",
        audioToSpeak = "这个复杂问题短时间内难以解决。"
    ),

    Exercise(
        id = "u106_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s3_p2_m2_1", "今日", "jīnrì", "hari ini"),
            MatchPairItem("u106_s3_p2_m2_2", "近日", "jìnrì", "baru-baru ini"),
            MatchPairItem("u106_s3_p2_m2_3", "酒吧", "jiǔbā", "bar / kedai"),
            MatchPairItem("u106_s3_p2_m2_4", "难以", "nányǐ", "sulit untuk")
        )
    )
)
