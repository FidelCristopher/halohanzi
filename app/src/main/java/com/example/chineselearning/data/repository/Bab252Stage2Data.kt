package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 252 - Stage 2: Total, Berjumlah & Saldo
 * Kosakata: 共计 (gòngjì), 总计 (zǒngjì), 余额 (yú'é)
 */

val bab252Stage2Part1Exercises = listOf(
    Exercise(
        id = "u252_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次购物共计花费了两百元",
        targetPinyin = "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán",
        targetTranslation = "Belanja kali ini berjumlah total dua ratus yuan.",
        dialogueSpeakerText = "请检查一下公交卡的剩余余额",
        dialogueSpeakerPinyin = "Qǐng jiǎnchá yíxià gōngjiāokǎ de shèngyú yú'é",
        dialogueBlankIsFirst = true,
        wordChips = listOf("两百:liǎngbǎi", "花费:huāfèi", "购物:gòuwù", "了:le", "元:yuán", "这次:Zhècì", "共计:gòngjì"),
        correctAnswer = "这次,购物,共计,花费,了,两百,元",
        audioToSpeak = "这次购物共计花费了两百元。"
    ),
    Exercise(
        id = "u252_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请检查一下公交卡的剩余余额",
        targetPinyin = "Qǐng jiǎnchá yíxià gōngjiāokǎ de shèngyú yú'é",
        targetTranslation = "Silakan periksa sisa saldo kartu bus Anda.",
        dialogueSpeakerText = "这次购物共计花费了两百元",
        dialogueSpeakerPinyin = "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("余额:yú'é", "一下:yíxià", "请:Qǐng", "公交卡:gōngjiāokǎ", "的:de", "剩余:shèngyú", "检查:jiǎnchá"),
        correctAnswer = "请,检查,一下,公交卡,的,剩余,余额",
        audioToSpeak = "请检查一下公交卡的剩余余额。"
    ),
    Exercise(
        id = "u252_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次购物共计花费了两百元",
        targetPinyin = "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán",
        targetTranslation = "Belanja kali ini berjumlah total dua ratus yuan.",
        sentenceWithBlank = "____ 购物 共计 花费 了 两百 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "元:yuán", "两百:liǎngbǎi", "花费:huāfèi"),
        correctAnswer = "这次,元",
        audioToSpeak = "这次购物共计花费了两百元。"
    ),
    Exercise(
        id = "u252_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请检查一下公交卡的剩余余额",
        targetPinyin = "Qǐng jiǎnchá yíxià gōngjiāokǎ de shèngyú yú'é",
        targetTranslation = "Silakan periksa sisa saldo kartu bus Anda.",
        sentenceWithBlank = "____ 检查 一下 公交卡 的 剩余 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "余额:yú'é", "一下:yíxià", "公交卡:gōngjiāokǎ"),
        correctAnswer = "请,余额",
        audioToSpeak = "请检查一下公交卡的剩余余额。"
    ),
    Exercise(
        id = "u252_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共计",
        targetPinyin = "gòngjì",
        targetTranslation = "berjumlah total",
        correctAnswer = "berjumlah total",
        audioToSpeak = "共计",
        pictureOptions = listOf(
            PictureOption("u252_s2_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u252_s2_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u252_s2_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u252_s2_p1_p1_1", "berjumlah total", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u252_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总计",
        targetPinyin = "zǒngjì",
        targetTranslation = "total keseluruhan",
        correctAnswer = "total keseluruhan",
        audioToSpeak = "总计",
        pictureOptions = listOf(
            PictureOption("u252_s2_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u252_s2_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u252_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u252_s2_p1_p2_1", "total keseluruhan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u252_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s2_p1_q3_pc1_opt2", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s2_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u252_s2_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u252_s2_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u252_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s2_p1_q3_pc2_opt1", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s2_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u252_s2_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u252_s2_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u252_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s2_p1_q3_1", "共计", "gòngjì", "berjumlah total"),
            MatchPairItem("u252_s2_p1_q3_2", "总计", "zǒngjì", "total keseluruhan"),
            MatchPairItem("u252_s2_p1_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s2_p1_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjumlah total",
        sentenceWithBlank = "共计 (________)",
        targetHanzi = "共计",
        targetPinyin = "gòngjì",
        correctAnswer = "gongji",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "e", "u", "b", "d", "h", "l"),
        audioToSpeak = "共计"
    ),
    Exercise(
        id = "u252_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "total keseluruhan",
        sentenceWithBlank = "总计 (________)",
        targetHanzi = "总计",
        targetPinyin = "zǒngjì",
        correctAnswer = "zongji",
        keyboardKeys = listOf("z", "o", "n", "g", "j", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "总计"
    ),
    Exercise(
        id = "u252_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 购物 共计 花费 了 两百 元",
        targetPinyin = "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán",
        targetTranslation = "Belanja kali ini berjumlah total dua ratus yuan.",
        options = listOf(
            "Belanja kali ini berjumlah total dua ratus yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belanja kali ini berjumlah total dua ratus yuan.",
        audioToSpeak = "这次购物共计花费了两百元。"
    ),
    Exercise(
        id = "u252_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 检查 一下 公交卡 的 剩余 余额",
        targetPinyin = "Qǐng jiǎnchá yíxià gōngjiāokǎ de shèngyú yú'é",
        targetTranslation = "Silakan periksa sisa saldo kartu bus Anda.",
        options = listOf(
            "Silakan periksa sisa saldo kartu bus Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan periksa sisa saldo kartu bus Anda.",
        audioToSpeak = "请检查一下公交卡的剩余余额。"
    ),
    Exercise(
        id = "u252_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这次 购物 共计 花费 了 两百 元",
        targetPinyin = "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán",
        targetTranslation = "Belanja kali ini berjumlah total dua ratus yuan.",
        sentenceWithBlank = "Belanja kali ini ________ dua ratus yuan.",
        options = listOf("memantau", "transparan", "berjumlah total", "mengawasi"),
        correctAnswer = "berjumlah total",
        audioToSpeak = "这次购物共计花费了两百元。"
    ),
    Exercise(
        id = "u252_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belanja kali ini berjumlah total dua ratus yuan.",
        targetHanzi = "这次 购物 共计 花费 了 两百 元",
        targetPinyin = "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán",
        wordChips = listOf("两百:liǎngbǎi", "花费:huāfèi", "购物:gòuwù", "了:le", "元:yuán", "这次:Zhècì", "共计:gòngjì"),
        correctAnswer = "这次,购物,共计,花费,了,两百,元",
        illustrationRes = 0,
        audioToSpeak = "这次购物共计花费了两百元。"
    ),
    Exercise(
        id = "u252_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan periksa sisa saldo kartu bus Anda.",
        targetHanzi = "请 检查 一下 公交卡 的 剩余 余额",
        targetPinyin = "Qǐng jiǎnchá yíxià gōngjiāokǎ de shèngyú yú'é",
        wordChips = listOf("余额:yú'é", "一下:yíxià", "请:Qǐng", "公交卡:gōngjiāokǎ", "的:de", "剩余:shèngyú", "检查:jiǎnchá"),
        correctAnswer = "请,检查,一下,公交卡,的,剩余,余额",
        audioToSpeak = "请检查一下公交卡的剩余余额。"
    )
)

val bab252Stage2Part2Exercises = listOf(
    Exercise(
        id = "u252_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总计",
        targetPinyin = "zǒngjì",
        targetTranslation = "total keseluruhan",
        correctAnswer = "total keseluruhan",
        audioToSpeak = "总计",
        pictureOptions = listOf(
            PictureOption("u252_s2_p2_p1_1", "total keseluruhan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u252_s2_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u252_s2_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u252_s2_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u252_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "余额",
        targetPinyin = "yú'é",
        targetTranslation = "saldo tersisa",
        correctAnswer = "saldo tersisa",
        audioToSpeak = "余额",
        pictureOptions = listOf(
            PictureOption("u252_s2_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u252_s2_p2_p2_1", "saldo tersisa", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s2_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u252_s2_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u252_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s2_p2_q3_pc1_opt3", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s2_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u252_s2_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u252_s2_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u252_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s2_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u252_s2_p2_q3_pc2_opt1", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s2_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u252_s2_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u252_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s2_p2_q3_1", "总计", "zǒngjì", "total keseluruhan"),
            MatchPairItem("u252_s2_p2_q3_2", "余额", "yú'é", "saldo tersisa"),
            MatchPairItem("u252_s2_p2_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s2_p2_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "total keseluruhan",
        sentenceWithBlank = "总计 (________)",
        targetHanzi = "总计",
        targetPinyin = "zǒngjì",
        correctAnswer = "zongji",
        keyboardKeys = listOf("z", "o", "n", "g", "j", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "总计"
    ),
    Exercise(
        id = "u252_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saldo tersisa",
        sentenceWithBlank = "余额 (________)",
        targetHanzi = "余额",
        targetPinyin = "yú'é",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "余额"
    ),
    Exercise(
        id = "u252_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 报名 参加 马拉松 总计 五千 人",
        targetPinyin = "Jīnnián bàomíng cānjiā mǎlāsōng zǒngjì wǔqiān rén",
        targetTranslation = "Tahun ini total pendaftar maraton mencapai lima ribu orang.",
        options = listOf(
            "Tahun ini total pendaftar maraton mencapai lima ribu orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tahun ini total pendaftar maraton mencapai lima ribu orang.",
        audioToSpeak = "今年报名参加马拉松总计五千人。"
    ),
    Exercise(
        id = "u252_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 账单 余额 不足 时会 收到 短信 提醒",
        targetPinyin = "Shǒujī zhàngdān yú'é bùzú shíhuì shōudào duǎnxìn tíxǐng",
        targetTranslation = "Saat saldo pulsa kurang, akan ada pesan pengingat masuk.",
        options = listOf(
            "Saat saldo pulsa kurang, akan ada pesan pengingat masuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat saldo pulsa kurang, akan ada pesan pengingat masuk.",
        audioToSpeak = "手机账单余额不足时会收到短信提醒。"
    ),
    Exercise(
        id = "u252_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今年 报名 参加 马拉松 总计 五千 人",
        targetPinyin = "Jīnnián bàomíng cānjiā mǎlāsōng zǒngjì wǔqiān rén",
        targetTranslation = "Tahun ini total pendaftar maraton mencapai lima ribu orang.",
        sentenceWithBlank = "Arti dari 「总计」 adalah ________.",
        options = listOf("mengawasi", "transparan", "total keseluruhan", "memantau"),
        correctAnswer = "total keseluruhan",
        audioToSpeak = "今年报名参加马拉松总计五千人。"
    ),
    Exercise(
        id = "u252_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini total pendaftar maraton mencapai lima ribu orang.",
        targetHanzi = "今年 报名 参加 马拉松 总计 五千 人",
        targetPinyin = "Jīnnián bàomíng cānjiā mǎlāsōng zǒngjì wǔqiān rén",
        wordChips = listOf("马拉松:mǎlāsōng", "五千:wǔqiān", "今年:Jīnnián", "总计:zǒngjì", "报名:bàomíng", "参加:cānjiā", "人:rén"),
        correctAnswer = "今年,报名,参加,马拉松,总计,五千,人",
        illustrationRes = 0,
        audioToSpeak = "今年报名参加马拉松总计五千人。"
    ),
    Exercise(
        id = "u252_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat saldo pulsa kurang, akan ada pesan pengingat masuk.",
        targetHanzi = "手机 账单 余额 不足 时会 收到 短信 提醒",
        targetPinyin = "Shǒujī zhàngdān yú'é bùzú shíhuì shōudào duǎnxìn tíxǐng",
        wordChips = listOf("余额:yú'é", "时会:shíhuì", "账单:zhàngdān", "短信:duǎnxìn", "提醒:tíxǐng", "收到:shōudào", "手机:Shǒujī", "不足:bùzú"),
        correctAnswer = "手机,账单,余额,不足,时会,收到,短信,提醒",
        audioToSpeak = "手机账单余额不足时会收到短信提醒。"
    )
)
