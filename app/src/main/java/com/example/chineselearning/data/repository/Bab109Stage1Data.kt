package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 109 (NEW HSK 5) - STAGE 1: Watak, Kepribadian & Integritas Moral
// =========================================================================

val bab109Stage1Part1Exercises = listOf(
    Exercise(
        id = "u109_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薄",
        targetPinyin = "báo",
        targetTranslation = "tipis",
        correctAnswer = "tipis",
        audioToSpeak = "薄",
        pictureOptions = listOf(
            PictureOption("u109_s1_p1_o1_1", "tipis", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u109_s1_p1_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u109_s1_p1_o1_3", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u109_s1_p1_o1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u109_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini cuacanya sejuk, pakai baju tipis akan kedinginan.",
        targetHanzi = "今天 天气 凉 穿 太 薄 会 着凉",
        targetPinyin = "Jīntiān tiānqì liáng chuān tài báo huì zháoliáng",
        wordChips = listOf("今天:Jīntiān", "天气:tiānqì", "凉:liáng", "穿:chuān", "太:tài", "薄:báo", "会:huì", "着凉:zháoliáng"),
        correctAnswer = "今天,天气,凉,穿,太,薄,会,着凉",
        audioToSpeak = "今天天气凉，穿太薄会着凉。"
    ),

    Exercise(
        id = "u109_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s1_p1_m1_1", "薄", "báo", "tipis"),
            MatchPairItem("u109_s1_p1_m1_2", "沉", "chén", "berat / tenggelam"),
            MatchPairItem("u109_s1_p1_m1_3", "箱子", "xiāngzi", "koper / kotak"),
            MatchPairItem("u109_s1_p1_m1_4", "着凉", "zháoliáng", "masuk angin")
        )
    ),

    Exercise(
        id = "u109_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tipis",
        sentenceWithBlank = "薄 (________)",
        targetHanzi = "薄",
        targetPinyin = "báo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "薄"
    ),

    Exercise(
        id = "u109_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Koper berisi buku ini terasa sangat berat diangkat.",
        targetHanzi = "这个 装满 书 的 箱子 特别 沉",
        targetPinyin = "Zhège zhuāngmǎn shū de xiāngzi tèbié chén",
        wordChips = listOf("这个:Zhège", "装满:zhuāngmǎn", "书:shū", "的:de", "箱子:xiāngzi", "特别:tèbié", "沉:chén"),
        correctAnswer = "这个,装满,书,的,箱子,特别,沉",
        illustrationRes = 0,
        audioToSpeak = "这个装满书的箱子特别沉。"
    ),

    Exercise(
        id = "u109_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 石头 掉 进 水 里 慢慢 沉 了 下去",
        targetPinyin = "Xiǎo shítou diào jìn shuǐ lǐ mànmàn chén le xiàqù",
        targetTranslation = "Batu kecil itu jatuh ke dalam air lalu tenggelam ke dasar danau.",
        correctAnswer = "Xiǎo shítou diào jìn shuǐ lǐ mànmàn chén le xiàqù\n小 石头 掉 进 水 里 慢慢 沉 了 下去",
        options = listOf(
            "Xiǎo shítou diào jìn shuǐ lǐ mànmàn chén le xiàqù\n小 石头 掉 进 水 里 慢慢 沉 了 下去",
            "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng\n小 朋友 昨天 下午 去 公园 放 风筝",
            "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo\n今天 早上 妈妈 做 了 一 锅 热 面条"
        ),
        audioToSpeak = "小石头掉进水里，慢慢沉了下去。"
    ),

    Exercise(
        id = "u109_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉",
        targetPinyin = "chén",
        targetTranslation = "berat / turun ke bawah",
        correctAnswer = "berat / turun ke bawah",
        audioToSpeak = "沉",
        pictureOptions = listOf(
            PictureOption("u109_s1_p1_o7_1", "berat / turun ke bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u109_s1_p1_o7_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u109_s1_p1_o7_3", "teh hangat", "", R.drawable.art_food_tea, false),
            PictureOption("u109_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u109_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat / tenggelam",
        sentenceWithBlank = "沉 (________)",
        targetHanzi = "沉",
        targetPinyin = "chén",
        correctAnswer = "chen",
        keyboardKeys = listOf("c", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "沉"
    ),

    Exercise(
        id = "u109_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kertas buku catatan ini tipis namun sangat halus.",
        targetHanzi = "这 本 笔记本 的 纸张 很 薄 但 很 顺滑",
        targetPinyin = "Zhè běn bǐjìběn de zhǐzhāng hěn báo dàn hěn shùnhuá",
        wordChips = listOf("这:Zhè", "本:běn", "笔记本:bǐjìběn", "的:de", "纸张:zhǐzhāng", "很:hěn", "薄:báo", "但:dàn", "很:hěn", "顺滑:shùnhuá"),
        correctAnswer = "这,本,笔记本,的,纸张,很,薄,但,很,顺滑",
        audioToSpeak = "这本笔记本的纸张很薄，但很顺滑。"
    ),

    Exercise(
        id = "u109_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s1_p1_m2_1", "薄", "báo", "tipis"),
            MatchPairItem("u109_s1_p1_m2_2", "沉", "chén", "berat"),
            MatchPairItem("u109_s1_p1_m2_3", "纸张", "zhǐzhāng", "lembaran kertas"),
            MatchPairItem("u109_s1_p1_m2_4", "石头", "shítou", "batu")
        )
    )
)

val bab109Stage1Part2Exercises = listOf(
    Exercise(
        id = "u109_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充足",
        targetPinyin = "chōngzú",
        targetTranslation = "cukup / memadai",
        correctAnswer = "cukup / memadai",
        audioToSpeak = "充足",
        pictureOptions = listOf(
            PictureOption("u109_s1_p2_o1_1", "cukup / memadai", "", R.drawable.art_sun_morning, true),
            PictureOption("u109_s1_p2_o1_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s1_p2_o1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u109_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u109_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidur yang cukup sangat penting bagi kesehatan pelajar.",
        targetHanzi = "充足 的 睡眠 对 学生 健康 非常 重要",
        targetPinyin = "Chōngzú de shuìmián duì xuésheng jiànkāng fēicháng zhòngyào",
        wordChips = listOf("充足:Chōngzú", "的:de", "睡眠:shuìmián", "对:duì", "学生:xuésheng", "健康:jiànkāng", "非常:fēicháng", "重要:zhòngyào"),
        correctAnswer = "充足,的,睡眠,对,学生,健康,非常,重要",
        audioToSpeak = "充足的睡眠对学生健康非常重要。"
    ),

    Exercise(
        id = "u109_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s1_p2_m1_1", "充足", "chōngzú", "cukup / memadai"),
            MatchPairItem("u109_s1_p2_m1_2", "大胆", "dàdǎn", "berani / tegas"),
            MatchPairItem("u109_s1_p2_m1_3", "睡眠", "shuìmián", "tidur"),
            MatchPairItem("u109_s1_p2_m1_4", "尝试", "chángshì", "mencoba")
        )
    ),

    Exercise(
        id = "u109_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / memadai",
        sentenceWithBlank = "充足 (________)",
        targetHanzi = "充足",
        targetPinyin = "chōngzú",
        correctAnswer = "chongzu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "z", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "充足"
    ),

    Exercise(
        id = "u109_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar bahasa asing harus berani berbicara tanpa takut salah.",
        targetHanzi = "学 外语 要 大胆 开口 别 怕 说 错",
        targetPinyin = "Xué wàiyǔ yào dàdǎn kāikǒu bié pà shuō cuò",
        wordChips = listOf("学:Xué", "外语:wàiyǔ", "要:yào", "大胆:dàdǎn", "开口:kāikǒu", "别:bié", "怕:pà", "说:shuō", "错:cuò"),
        correctAnswer = "学,外语,要,大胆,开口,别,怕,说,错",
        illustrationRes = 0,
        audioToSpeak = "学外语要大胆开口，别怕说错。"
    ),

    Exercise(
        id = "u109_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 这次 为 比赛 做 了 充足 准备",
        targetPinyin = "Wǒmen zhècì wèi bǐsài zuò le chōngzú zhǔnbèi",
        targetTranslation = "Persiapan kami kali ini sudah sangat cukup untuk lomba besok.",
        correctAnswer = "Wǒmen zhècì wèi bǐsài zuò le chōngzú zhǔnbèi\n我们 这次 为 比赛 做 了 充足 准备",
        options = listOf(
            "Wǒmen zhècì wèi bǐsài zuò le chōngzú zhǔnbèi\n我们 这次 为 比赛 做 了 充足 准备",
            "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ\n明天 下午 大家 一起 去 超市 买 水果",
            "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě\n昨天 晚上 天气 寒冷 外面 下 了 雪"
        ),
        audioToSpeak = "我们这次为比赛做了充足的准备。"
    ),

    Exercise(
        id = "u109_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大胆",
        targetPinyin = "dàdǎn",
        targetTranslation = "berani / percaya diri",
        correctAnswer = "berani / percaya diri",
        audioToSpeak = "大胆",
        pictureOptions = listOf(
            PictureOption("u109_s1_p2_o7_1", "berani / percaya diri", "", R.drawable.art_sport_running, true),
            PictureOption("u109_s1_p2_o7_2", "tidur malam", "", R.drawable.art_action_sleep, false),
            PictureOption("u109_s1_p2_o7_3", "roti pagi", "", R.drawable.art_food_bread, false),
            PictureOption("u109_s1_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u109_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berani",
        sentenceWithBlank = "大胆 (________)",
        targetHanzi = "大胆",
        targetPinyin = "dàdǎn",
        correctAnswer = "dadan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大胆"
    ),

    Exercise(
        id = "u109_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desainer muda itu mengajukan gagasan inovatif yang berani.",
        targetHanzi = "年轻 设计师 提出 了 一个 大胆 的 想法",
        targetPinyin = "Niánqīng shèjìshī tíchū le yíge dàdǎn de xiǎngfǎ",
        wordChips = listOf("年轻:Niánqīng", "设计师:shèjìshī", "提出:tíchū", "了:le", "一个:yíge", "大胆:dàdǎn", "的:de", "想法:xiǎngfǎ"),
        correctAnswer = "年轻,设计师,提出,了,一个,大胆,的,想法",
        audioToSpeak = "年轻设计师提出了一个大胆的想法。"
    ),

    Exercise(
        id = "u109_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s1_p2_m2_1", "薄", "báo", "tipis"),
            MatchPairItem("u109_s1_p2_m2_2", "沉", "chén", "berat"),
            MatchPairItem("u109_s1_p2_m2_3", "充足", "chōngzú", "cukup memadai"),
            MatchPairItem("u109_s1_p2_m2_4", "大胆", "dàdǎn", "berani")
        )
    )
)
