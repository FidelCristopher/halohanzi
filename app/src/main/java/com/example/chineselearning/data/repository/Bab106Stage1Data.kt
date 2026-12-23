package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 106 (NEW HSK 5) - STAGE 1: Seruan, Interjeksi & Nuansa Percakapan
// =========================================================================

val bab106Stage1Part1Exercises = listOf(
    Exercise(
        id = "u106_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哎",
        targetPinyin = "āi",
        targetTranslation = "hei / oh",
        correctAnswer = "hei / oh",
        audioToSpeak = "哎",
        pictureOptions = listOf(
            PictureOption("u106_s1_p1_o1_1", "hei / oh", "", R.drawable.art_two_friends, true),
            PictureOption("u106_s1_p1_o1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u106_s1_p1_o1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s1_p1_o1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u106_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hei, apakah kamu membawa buku Mandarin?",
        targetHanzi = "哎 你 带 汉语 书 了 吗",
        targetPinyin = "Āi nǐ dài Hànyǔ shū le ma",
        wordChips = listOf("哎:Āi", "你:nǐ", "带:dài", "汉语:Hànyǔ", "书:shū", "了:le", "吗:ma"),
        correctAnswer = "哎,你,带,汉语,书,了,吗",
        audioToSpeak = "哎，你带汉语书了吗？"
    ),

    Exercise(
        id = "u106_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s1_p1_m1_1", "哎", "āi", "hei / oh"),
            MatchPairItem("u106_s1_p1_m1_2", "哎呀", "āiyā", "ya ampun / ah"),
            MatchPairItem("u106_s1_p1_m1_3", "书包", "shūbāo", "tas sekolah"),
            MatchPairItem("u106_s1_p1_m1_4", "忘记", "wàngjì", "lupa")
        )
    ),

    Exercise(
        id = "u106_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hei / oh",
        sentenceWithBlank = "哎 (________)",
        targetHanzi = "哎",
        targetPinyin = "āi",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "哎"
    ),

    Exercise(
        id = "u106_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ya ampun, saya lupa membawa payung hari ini.",
        targetHanzi = "哎呀 我 今天 忘 带 雨伞 了",
        targetPinyin = "Āiyā wǒ jīntiān wàng dài yǔsǎn le",
        wordChips = listOf("哎呀:Āiyā", "我:wǒ", "今天:jīntiān", "忘:wàng", "带:dài", "雨伞:yǔsǎn", "了:le"),
        correctAnswer = "哎呀,我,今天,忘,带,雨伞,了",
        illustrationRes = 0,
        audioToSpeak = "哎呀，我今天忘带雨伞了！"
    ),

    Exercise(
        id = "u106_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哎 等 一下 我 跟 你 一起 去",
        targetPinyin = "Āi děng yíxià wǒ gēn nǐ yìqǐ qù",
        targetTranslation = "Hei, tunggu sebentar, saya datang bersama kamu.",
        correctAnswer = "Āi děng yíxià wǒ gēn nǐ yìqǐ qù\n哎 等 一下 我 跟 你 一起 去",
        options = listOf(
            "Āi děng yíxià wǒ gēn nǐ yìqǐ qù\n哎 等 一下 我 跟 你 一起 去",
            "Āi děng yíxià wǒ zìjǐ xiān huíjiā le\n哎 等 一下 我 自己 先 回家 了",
            "Āi míngtiān shàngwǔ wǒmen zài qù gōngyuán\n哎 明天 上午 我们 再 去 公园"
        ),
        audioToSpeak = "哎，等一下，我跟你一起去。"
    ),

    Exercise(
        id = "u106_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哎呀",
        targetPinyin = "āiyā",
        targetTranslation = "ya ampun / kaget",
        correctAnswer = "ya ampun / kaget",
        audioToSpeak = "哎呀",
        pictureOptions = listOf(
            PictureOption("u106_s1_p1_o7_1", "ya ampun / kaget", "", R.drawable.art_body_face, true),
            PictureOption("u106_s1_p1_o7_2", "teh hijau", "", R.drawable.art_food_tea, false),
            PictureOption("u106_s1_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u106_s1_p1_o7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u106_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ya ampun / ah",
        sentenceWithBlank = "哎呀 (________)",
        targetHanzi = "哎呀",
        targetPinyin = "āiyā",
        correctAnswer = "aiya",
        keyboardKeys = listOf("a", "i", "y", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "哎呀"
    ),

    Exercise(
        id = "u106_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ya ampun, kereta cepat hampir berangkat!",
        targetHanzi = "哎呀 高铁 马上 就 要 开车 了",
        targetPinyin = "Āiyā gāotiě mǎshàng jiù yào kāichē le",
        wordChips = listOf("哎呀:Āiyā", "高铁:gāotiě", "马上:mǎshàng", "就:jiù", "要:yào", "开车:kāichē", "了:le"),
        correctAnswer = "哎呀,高铁,马上,就,要,开车,了",
        audioToSpeak = "哎呀，高铁马上就要开车了！"
    ),

    Exercise(
        id = "u106_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s1_p1_m2_1", "哎", "āi", "seruan memanggil"),
            MatchPairItem("u106_s1_p1_m2_2", "哎呀", "āiyā", "seruan terkejut"),
            MatchPairItem("u106_s1_p1_m2_3", "雨伞", "yǔsǎn", "payung"),
            MatchPairItem("u106_s1_p1_m2_4", "高铁", "gāotiě", "kereta cepat")
        )
    )
)

val bab106Stage1Part2Exercises = listOf(
    Exercise(
        id = "u106_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唉",
        targetPinyin = "ài",
        targetTranslation = "aduh / sayangnya",
        correctAnswer = "aduh / sayangnya",
        audioToSpeak = "唉",
        pictureOptions = listOf(
            PictureOption("u106_s1_p2_o1_1", "aduh / sayangnya", "", R.drawable.art_med_headache, true),
            PictureOption("u106_s1_p2_o1_2", "kue ulang tahun", "", R.drawable.art_food_cake, false),
            PictureOption("u106_s1_p2_o1_3", "kolam renang", "", R.drawable.art_sport_swim, false),
            PictureOption("u106_s1_p2_o1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u106_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sayangnya, pertandingan hari ini ditunda karena hujan.",
        targetHanzi = "唉 今天 的 比赛 因为 下雨 推迟 了",
        targetPinyin = "Ài jīntiān de bǐsài yīnwèi xiàyǔ tuīchí le",
        wordChips = listOf("唉:Ài", "今天:jīntiān", "的:de", "比赛:bǐsài", "因为:yīnwèi", "下雨:xiàyǔ", "推迟:tuīchí", "了:le"),
        correctAnswer = "唉,今天,的,比赛,因为,下雨,推迟,了",
        audioToSpeak = "唉，今天的比赛因为下雨推迟了。"
    ),

    Exercise(
        id = "u106_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s1_p2_m1_1", "唉", "ài", "aduh / sayangnya"),
            MatchPairItem("u106_s1_p2_m1_2", "采取", "cǎiqǔ", "mengambil langkah"),
            MatchPairItem("u106_s1_p2_m1_3", "措施", "cuòshī", "tindakan / langkah"),
            MatchPairItem("u106_s1_p2_m1_4", "推迟", "tuīchí", "menunda")
        )
    ),

    Exercise(
        id = "u106_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aduh / sayangnya",
        sentenceWithBlank = "唉 (________)",
        targetHanzi = "唉",
        targetPinyin = "ài",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "唉"
    ),

    Exercise(
        id = "u106_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan harus segera mengambil langkah yang efektif.",
        targetHanzi = "公司 必须 尽快 采取 有效 的 措施",
        targetPinyin = "Gōngsī bìxū jǐnkuài cǎiqǔ yǒuxiào de cuòshī",
        wordChips = listOf("公司:Gōngsī", "必须:bìxū", "尽快:jǐnkuài", "采取:cǎiqǔ", "有效:yǒuxiào", "的:de", "措施:cuòshī"),
        correctAnswer = "公司,必须,尽快,采取,有效,的,措施",
        illustrationRes = 0,
        audioToSpeak = "公司必须尽快采取有效的措施。"
    ),

    Exercise(
        id = "u106_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 新 问题 我们 应该 采取 冷静 态度",
        targetPinyin = "Miànduì xīn wèntí wǒmen yīnggāi cǎiqǔ lěngjìng tàidù",
        targetTranslation = "Menghadapi masalah baru, kita sebaiknya mengambil sikap tenang.",
        correctAnswer = "Miànduì xīn wèntí wǒmen yīnggāi cǎiqǔ lěngjìng tàidù\n面对 新 问题 我们 应该 采取 冷静 态度",
        options = listOf(
            "Miànduì xīn wèntí wǒmen yīnggāi cǎiqǔ lěngjìng tàidù\n面对 新 问题 我们 应该 采取 冷静 态度",
            "Miànduì xīn wèntí wǒmen yǐjīng fàngqì suǒyǒu jìhuà\n面对 新 问题 我们 已经 放弃 所有 计划",
            "Miànduì lǎo péngyou wǒmen yìqǐ chīle wǎnfàn\n面对 老 朋友 我们 一起 吃了 晚饭"
        ),
        audioToSpeak = "面对新问题，我们应该采取冷静的态度。"
    ),

    Exercise(
        id = "u106_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采取",
        targetPinyin = "cǎiqǔ",
        targetTranslation = "menerapkan langkah",
        correctAnswer = "menerapkan langkah",
        audioToSpeak = "采取",
        pictureOptions = listOf(
            PictureOption("u106_s1_p2_o7_1", "menerapkan langkah", "", R.drawable.art_work_clipboard, true),
            PictureOption("u106_s1_p2_o7_2", "tidur nyenyak", "", R.drawable.art_action_sleep, false),
            PictureOption("u106_s1_p2_o7_3", "bunga mekar", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s1_p2_o7_4", "roti hangat", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u106_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil langkah",
        sentenceWithBlank = "采取 (________)",
        targetHanzi = "采取",
        targetPinyin = "cǎiqǔ",
        correctAnswer = "caiqu",
        keyboardKeys = listOf("c", "a", "i", "q", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "采取"
    ),

    Exercise(
        id = "u106_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah menerapkan metode baru untuk membantu siswa.",
        targetHanzi = "学校 采取 新 方法 帮助 学生 学习",
        targetPinyin = "Xuéxiào cǎiqǔ xīn fāngfǎ bāngzhù xuésheng xuéxí",
        wordChips = listOf("学校:Xuéxiào", "采取:cǎiqǔ", "新:xīn", "方法:fāngfǎ", "帮助:bāngzhù", "学生:xuésheng", "学习:xuéxí"),
        correctAnswer = "学校,采取,新,方法,帮助,学生,学习",
        audioToSpeak = "学校采取新方法帮助学生学习。"
    ),

    Exercise(
        id = "u106_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s1_p2_m2_1", "哎", "āi", "hei / oh"),
            MatchPairItem("u106_s1_p2_m2_2", "哎呀", "āiyā", "ya ampun"),
            MatchPairItem("u106_s1_p2_m2_3", "唉", "ài", "keluhan / aduh"),
            MatchPairItem("u106_s1_p2_m2_4", "采取", "cǎiqǔ", "mengadopsi langkah")
        )
    )
)
