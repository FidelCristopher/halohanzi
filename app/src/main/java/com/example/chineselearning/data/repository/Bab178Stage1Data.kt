package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage1Part1Exercises = listOf(
    Exercise(
        id = "u178_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导致",
        targetPinyin = "dǎozhì",
        targetTranslation = "menyebabkan",
        correctAnswer = "menyebabkan",
        audioToSpeak = "导致",
        pictureOptions = listOf(
            PictureOption("u178_s1_p1_opt1_1", "menyebabkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u178_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u178_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u178_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌曲",
        targetPinyin = "gēqǔ",
        targetTranslation = "lagu",
        correctAnswer = "lagu",
        audioToSpeak = "歌曲",
        pictureOptions = listOf(
            PictureOption("u178_s1_p1_opt2_1", "lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u178_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u178_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u178_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s1_p1_m3_1", "导致", "dǎozhì", "menyebabkan"),
            MatchPairItem("u178_s1_p1_m3_2", "歌曲", "gēqǔ", "lagu"),
            MatchPairItem("u178_s1_p1_m3_3", "后果", "hòuguǒ", "konsekuensi / akibat"),
            MatchPairItem("u178_s1_p1_m3_4", "假如", "jiǎrú", "seandainya / jika")
        )
    ),

    Exercise(
        id = "u178_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebabkan",
        sentenceWithBlank = "导致 (________)",
        targetHanzi = "导致",
        targetPinyin = "dǎozhì",
        correctAnswer = "daozhi",
        keyboardKeys = listOf("d", "a", "o", "z", "h", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "导致"
    ),

    Exercise(
        id = "u178_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu",
        sentenceWithBlank = "歌曲 (________)",
        targetHanzi = "歌曲",
        targetPinyin = "gēqǔ",
        correctAnswer = "gequ",
        keyboardKeys = listOf("g", "e", "q", "u", "a", "i", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "歌曲"
    ),

    Exercise(
        id = "u178_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大雾 天气 导致 许多 航班 延误 了 。",
        targetPinyin = "Dàwù tiānqì dǎozhì xǔduō hángbān yánwù le .",
        targetTranslation = "Cuaca berkabut tebal menyebabkan banyak penerbangan tertunda.",
        correctAnswer = "Cuaca berkabut tebal menyebabkan banyak penerbangan tertunda.",
        audioToSpeak = "大雾天气导致许多航班延误了。",
        options = listOf(
            "Cuaca berkabut tebal menyebabkan banyak penerbangan tertunda.",
            "Lagu ini melodinya ringan dan sangat enak didengar.",
            "Sebelum mengambil keputusan, pikirkan dulu konsekuensinya.",
            "Seandainya besok hujan, kita tetap berangkat tidak?"
        )
    ),

    Exercise(
        id = "u178_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 首 中文 歌曲 的 旋律 非常 优美 。",
        targetPinyin = "Zhè shǒu Zhōngwén gēqǔ de xuánlǜ fēicháng yōuměi .",
        targetTranslation = "Melodi lagu berbahasa Mandarin ini sangat merdu.",
        correctAnswer = "Melodi lagu berbahasa Mandarin ini sangat merdu.",
        illustrationRes = 0,
        audioToSpeak = "这首中文歌曲的旋律非常优美。",
        options = listOf(
            "Melodi lagu berbahasa Mandarin ini sangat merdu.",
            "Kurang tidur menyebabkan konsentrasi belajar menurun.",
            "Ia siap menanggung semua konsekuensi dari pilihannya.",
            "Seandainya punya libur seminggu, saya ingin ke pantai."
        )
    ),

    Exercise(
        id = "u178_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kecerobohan sering kali menyebabkan kesalahan yang tidak perlu.",
        targetHanzi = "粗心 大意 往往 会 导致 不 必要 的 错误 。",
        targetPinyin = "Cūxīn dàyì wǎngwǎng huì dǎozhì bù bìyào de cuòwù .",
        wordChips = listOf("粗心:Cūxīn", "大意:dàyì", "往往:wǎngwǎng", "会:huì", "导致:dǎozhì", "不:bù", "必要:bìyào", "的:de", "错误:cuòwù", "。:."),
        correctAnswer = "粗心,大意,往往,会,导致,不,必要,的,错误,。",
        illustrationRes = 0,
        audioToSpeak = "粗心大意往往会导致不必要的错误。"
    ),

    Exercise(
        id = "u178_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berlari saya suka mendengarkan lagu berirama ceria.",
        targetHanzi = "跑步 时 我 喜欢 听 节奏 轻快 的 歌曲 。",
        targetPinyin = "Pǎobù shí wǒ xǐhuan tīng jiézòu qīngkuài de gēqǔ .",
        wordChips = listOf("跑步:Pǎobù", "时:shí", "我:wǒ", "喜欢:xǐhuan", "听:tīng", "节奏:jiézòu", "轻快:qīngkuài", "的:de", "歌曲:gēqǔ", "。:."),
        correctAnswer = "跑步,时,我,喜欢,听,节奏,轻快,的,歌曲,。",
        audioToSpeak = "跑步时我喜欢听节奏轻快的歌曲。"
    ),

    Exercise(
        id = "u178_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begadang menyebabkan saya mengantuk terus pagi ini.",
        targetHanzi = "熬夜 导致 我 今天 上午 一直 犯困 。",
        targetPinyin = "Áoyè dǎozhì wǒ jīntiān shàngwǔ yìzhí fànkùn .",
        wordChips = listOf("熬夜:Áoyè", "导致:dǎozhì", "我:wǒ", "今天:jīntiān", "上午:shàngwǔ", "一直:yìzhí", "犯困:fànkùn", "。:."),
        correctAnswer = "熬夜,导致,我,今天,上午,一直,犯困,。",
        audioToSpeak = "熬夜导致我今天上午一直犯困。"
    )
)

val bab178Stage1Part2Exercises = listOf(
    Exercise(
        id = "u178_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后果",
        targetPinyin = "hòuguǒ",
        targetTranslation = "konsekuensi / akibat",
        correctAnswer = "konsekuensi / akibat",
        audioToSpeak = "后果",
        pictureOptions = listOf(
            PictureOption("u178_s1_p2_opt1_1", "konsekuensi / akibat", "", R.drawable.art_log_question, true),
            PictureOption("u178_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u178_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假如",
        targetPinyin = "jiǎrú",
        targetTranslation = "seandainya / jika",
        correctAnswer = "seandainya / jika",
        audioToSpeak = "假如",
        pictureOptions = listOf(
            PictureOption("u178_s1_p2_opt2_1", "seandainya / jika", "", R.drawable.art_gram_future, true),
            PictureOption("u178_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u178_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s1_p2_m3_1", "导致", "dǎozhì", "menyebabkan"),
            MatchPairItem("u178_s1_p2_m3_2", "歌曲", "gēqǔ", "lagu"),
            MatchPairItem("u178_s1_p2_m3_3", "后果", "hòuguǒ", "konsekuensi / akibat"),
            MatchPairItem("u178_s1_p2_m3_4", "假如", "jiǎrú", "seandainya / jika")
        )
    ),

    Exercise(
        id = "u178_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsekuensi / akibat",
        sentenceWithBlank = "后果 (________)",
        targetHanzi = "后果",
        targetPinyin = "hòuguǒ",
        correctAnswer = "houguo",
        keyboardKeys = listOf("h", "o", "u", "g", "a", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "后果"
    ),

    Exercise(
        id = "u178_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seandainya / jika",
        sentenceWithBlank = "假如 (________)",
        targetHanzi = "假如",
        targetPinyin = "jiǎrú",
        correctAnswer = "jiaru",
        keyboardKeys = listOf("j", "i", "a", "r", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "假如"
    ),

    Exercise(
        id = "u178_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 任何 决定 前 都 要 考虑 清楚 后果 。",
        targetPinyin = "Zuò rènhé juédìng qián dōu yào kǎolǜ qīngchu hòuguǒ .",
        targetTranslation = "Sebelum mengambil keputusan apa pun harus memikirkan konsekuensinya dengan jelas.",
        correctAnswer = "Sebelum mengambil keputusan apa pun harus memikirkan konsekuensinya dengan jelas.",
        audioToSpeak = "做任何决定前都要考虑清楚后果。",
        options = listOf(
            "Sebelum mengambil keputusan apa pun harus memikirkan konsekuensinya dengan jelas.",
            "Seandainya kamu ada di sana, kamu pasti akan setuju.",
            "Hujan deras menyebabkan jalan menuju desa tergenang air.",
            "Ia suka menyanyikan lagu-lagu klasik saat santai."
        )
    ),

    Exercise(
        id = "u178_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "假如 明天 不 下雨 ， 我们 就 去 郊外 骑车 。",
        targetPinyin = "Jiǎrú míngtiān bú xiàyǔ , wǒmen jiù qù jiāowài qíchē .",
        targetTranslation = "Seandainya besok tidak hujan, kita pergi bersepeda ke pinggiran kota.",
        correctAnswer = "Seandainya besok tidak hujan, kita pergi bersepeda ke pinggiran kota.",
        illustrationRes = 0,
        audioToSpeak = "假如明天不下雨，我们就去郊外骑车。",
        options = listOf(
            "Seandainya besok tidak hujan, kita pergi bersepeda ke pinggiran kota.",
            "Melanggar aturan keselamatan bisa menimbulkan akibat serius.",
            "Kemacetan panjang menyebabkan kami terlambat tiba di stasiun.",
            "Lagu baru penyanyi itu langsung populer di internet."
        )
    ),

    Exercise(
        id = "u178_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau tidak segera diperbaiki, akibatnya mungkin akan lebih serius.",
        targetHanzi = "如果 不 及时 修理 ， 后果 可能 会 更 严重 。",
        targetPinyin = "Rúguǒ bù jíshí xiūlǐ , hòuguǒ kěnéng huì gèng yánzhòng .",
        wordChips = listOf("如果:Rúguǒ", "不:bù", "及时:jíshí", "修理:xiūlǐ", "，:,", "后果:hòuguǒ", "可能:kěnéng", "会:huì", "更:gèng", "严重:yánzhòng", "。:."),
        correctAnswer = "如果,不,及时,修理,，,后果,可能,会,更,严重,。",
        illustrationRes = 0,
        audioToSpeak = "如果不及时修理，后果可能会更严重。"
    ),

    Exercise(
        id = "u178_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seandainya kamu menghadapi kesulitan, ingat langsung hubungi saya.",
        targetHanzi = "假如 你 遇到 困难 ， 记得 第一 时间 找 我 。",
        targetPinyin = "Jiǎrú nǐ yùdào kùnnan , jìde dìyī shíjiān zhǎo wǒ .",
        wordChips = listOf("假如:Jiǎrú", "你:nǐ", "遇到:yùdào", "困难:kùnnan", "，:,", "记得:jìde", "第一:dìyī", "时间:shíjiān", "找:zhǎo", "我:wǒ", "。:."),
        correctAnswer = "假如,你,遇到,困难,，,记得,第一,时间,找,我,。",
        audioToSpeak = "假如你遇到困难，记得第一时间找我。"
    ),

    Exercise(
        id = "u178_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia bersedia menanggung segala konsekuensi atas pilihannya sendiri.",
        targetHanzi = "他 愿意 为 自己 的 选择 承担 一切 后果 。",
        targetPinyin = "Tā yuànyì wèi zìjǐ de xuǎnzé chéngdān yíqiè hòuguǒ .",
        wordChips = listOf("他:Tā", "愿意:yuànyì", "为:wèi", "自己:zìjǐ", "的:de", "选择:xuǎnzé", "承担:chéngdān", "一切:yíqiè", "后果:hòuguǒ", "。:."),
        correctAnswer = "他,愿意,为,自己,的,选择,承担,一切,后果,。",
        audioToSpeak = "他愿意为自己的选择承担一切后果。"
    )
)
