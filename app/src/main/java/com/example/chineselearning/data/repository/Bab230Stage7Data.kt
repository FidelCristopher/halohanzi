package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab230Stage7Part1Exercises = listOf(
    Exercise(
        id = "u230_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天公园的小路上遍地都是金黄落叶",
        targetPinyin = "Qiūtiān gōngyuán de xiǎolù shàng biàndì dōu shì jīnhuáng luòyè",
        targetTranslation = "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
        dialogueSpeakerText = "妈妈特地一大早起床给我煮了长寿面",
        dialogueSpeakerPinyin = "Māma tèdì yídàzǎo qǐchuáng gěi wǒ zhǔ le chángshòumiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公园:gōngyuán", "小路:xiǎolù", "是:shì", "金黄:jīnhuáng", "上:shàng", "落叶:luòyè", "的:de", "遍地:biàndì", "都:dōu", "秋天:Qiūtiān"),
        correctAnswer = "秋天,公园,的,小路,上,遍地,都,是,金黄,落叶",
        audioToSpeak = "秋天公园的小路上遍地都是金黄落叶"
    ),
    Exercise(
        id = "u230_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈特地一大早起床给我煮了长寿面",
        targetPinyin = "Māma tèdì yídàzǎo qǐchuáng gěi wǒ zhǔ le chángshòumiàn",
        targetTranslation = "Ibu khusus bangun pagi-pagi memasakkan mie panjang umur untukku.",
        dialogueSpeakerText = "秋天公园的小路上遍地都是金黄落叶",
        dialogueSpeakerPinyin = "Qiūtiān gōngyuán de xiǎolù shàng biàndì dōu shì jīnhuáng luòyè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("给:gěi", "我:wǒ", "一大早:yídàzǎo", "起床:qǐchuáng", "了:le", "妈妈:Māma", "特地:tèdì", "煮:zhǔ", "长寿面:chángshòumiàn"),
        correctAnswer = "妈妈,特地,一大早,起床,给,我,煮,了,长寿面",
        audioToSpeak = "妈妈特地一大早起床给我煮了长寿面"
    ),
    Exercise(
        id = "u230_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天公园的小路上遍地都是金黄落叶",
        targetPinyin = "Qiūtiān gōngyuán de xiǎolù shàng biàndì dōu shì jīnhuáng luòyè",
        targetTranslation = "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
        sentenceWithBlank = "____ 公园 的 小路 上 遍地 都 是 金黄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "落叶:luòyè", "公园:gōngyuán", "小路:xiǎolù"),
        correctAnswer = "秋天,落叶",
        audioToSpeak = "秋天公园的小路上遍地都是金黄落叶"
    ),
    Exercise(
        id = "u230_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈特地一大早起床给我煮了长寿面",
        targetPinyin = "Māma tèdì yídàzǎo qǐchuáng gěi wǒ zhǔ le chángshòumiàn",
        targetTranslation = "Ibu khusus bangun pagi-pagi memasakkan mie panjang umur untukku.",
        sentenceWithBlank = "____ 特地 一大早 起床 给 我 煮 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "长寿面:chángshòumiàn", "给:gěi", "我:wǒ"),
        correctAnswer = "妈妈,长寿面",
        audioToSpeak = "妈妈特地一大早起床给我煮了长寿面"
    ),
    Exercise(
        id = "u230_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遍地",
        targetPinyin = "biàndì",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "遍地",
        pictureOptions = listOf(
            PictureOption("u230_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u230_s7_p1_opt1_1", "di mana-mana", "", R.drawable.art_tour_travel, true),
            PictureOption("u230_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u230_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u230_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特地",
        targetPinyin = "tèdì",
        targetTranslation = "khusus / sengaja demi",
        correctAnswer = "khusus / sengaja demi",
        audioToSpeak = "特地",
        pictureOptions = listOf(
            PictureOption("u230_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u230_s7_p1_opt2_1", "khusus / sengaja demi", "", R.drawable.art_tour_travel, true),
            PictureOption("u230_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u230_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u230_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s7_p1_m3_1", "遍地", "biàndì", "di mana-mana"),
            MatchPairItem("u230_s7_p1_m3_2", "特地", "tèdì", "khusus / sengaja demi")
        )
    ),

    Exercise(
        id = "u230_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana",
        sentenceWithBlank = "遍地 (________)",
        targetHanzi = "遍地",
        targetPinyin = "biàndì",
        correctAnswer = "biandi",
        keyboardKeys = listOf("b", "i", "a", "n", "d", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "遍地"
    ),

    Exercise(
        id = "u230_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khusus / sengaja demi",
        sentenceWithBlank = "特地 (________)",
        targetHanzi = "特地",
        targetPinyin = "tèdì",
        correctAnswer = "tedi",
        keyboardKeys = listOf("t", "e", "d", "i", "a", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "特地"
    ),

    Exercise(
        id = "u230_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 公园 的 小路 上 遍地 都 是 金黄 落叶",
        targetPinyin = "Qiūtiān gōngyuán de xiǎolù shàng biàndì dōu shì jīnhuáng luòyè",
        targetTranslation = "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
        correctAnswer = "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
        audioToSpeak = "秋天公园的小路上遍地都是金黄落叶",
        options = listOf(
            "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
            "Musim gugur padi yang bernas menyambut musim panen.",
            "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
            "Dia suka parfum beraroma bunga yang lembut."
        )
    ),

    Exercise(
        id = "u230_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 特地 一大早 起床 给 我 煮 了 长寿面",
        targetPinyin = "Māma tèdì yídàzǎo qǐchuáng gěi wǒ zhǔ le chángshòumiàn",
        targetTranslation = "Ibu khusus bangun pagi-pagi memasakkan mie panjang umur untukku.",
        correctAnswer = "Ibu khusus bangun pagi-pagi memasakkan mie panjang umur untukku.",
        illustrationRes = 0,
        audioToSpeak = "妈妈特地一大早起床给我煮了长寿面",
        options = listOf(
            "Ibu khusus bangun pagi-pagi memasakkan mie panjang umur untukku.",
            "Final loncat indah tadi malam atlet masuk air nyaris tanpa cipratan.",
            "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
            "Terima kasih sudah khusus datang mengantarkan dokumen ini."
        )
    ),

    Exercise(
        id = "u230_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
        targetHanzi = "秋天 公园 的 小路 上 遍地 都 是 金黄 落叶",
        targetPinyin = "Qiūtiān gōngyuán de xiǎolù shàng biàndì dōu shì jīnhuáng luòyè",
        wordChips = listOf("公园:gōngyuán", "小路:xiǎolù", "是:shì", "金黄:jīnhuáng", "上:shàng", "落叶:luòyè", "的:de", "遍地:biàndì", "都:dōu", "秋天:Qiūtiān"),
        correctAnswer = "秋天,公园,的,小路,上,遍地,都,是,金黄,落叶",
        illustrationRes = 0,
        audioToSpeak = "秋天公园的小路上遍地都是金黄落叶"
    ),

    Exercise(
        id = "u230_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu khusus bangun pagi-pagi memasakkan mie panjang umur untukku.",
        targetHanzi = "妈妈 特地 一大早 起床 给 我 煮 了 长寿面",
        targetPinyin = "Māma tèdì yídàzǎo qǐchuáng gěi wǒ zhǔ le chángshòumiàn",
        wordChips = listOf("给:gěi", "我:wǒ", "一大早:yídàzǎo", "起床:qǐchuáng", "了:le", "妈妈:Māma", "特地:tèdì", "煮:zhǔ", "长寿面:chángshòumiàn"),
        correctAnswer = "妈妈,特地,一大早,起床,给,我,煮,了,长寿面",
        audioToSpeak = "妈妈特地一大早起床给我煮了长寿面"
    )
)

val bab230Stage7Part2Exercises = listOf(
    Exercise(
        id = "u230_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特地",
        targetPinyin = "tèdì",
        targetTranslation = "khusus / sengaja demi",
        correctAnswer = "khusus / sengaja demi",
        audioToSpeak = "特地",
        pictureOptions = listOf(
            PictureOption("u230_s7_p2_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u230_s7_p2_opt1_1", "khusus / sengaja demi", "", R.drawable.art_tour_travel, true),
            PictureOption("u230_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u230_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遍地",
        targetPinyin = "biàndì",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "遍地",
        pictureOptions = listOf(
            PictureOption("u230_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u230_s7_p2_q2_pc1_opt2", "di mana-mana", "", R.drawable.art_tour_travel, true),
            PictureOption("u230_s7_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s7_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u230_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s7_p2_m2_1", "遍地", "biàndì", "di mana-mana"),
            MatchPairItem("u230_s7_p2_m2_2", "特地", "tèdì", "khusus / sengaja demi")
        )
    ),

    Exercise(
        id = "u230_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khusus / sengaja demi",
        sentenceWithBlank = "特地 (________)",
        targetHanzi = "特地",
        targetPinyin = "tèdì",
        correctAnswer = "tedi",
        keyboardKeys = listOf("t", "e", "d", "i", "a", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "特地"
    ),

    Exercise(
        id = "u230_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 特地 跑 一 趟 把 文件 送 过来",
        targetPinyin = "Xièxie nǐ tèdì pǎo yí tàng bǎ wénjiàn sòng guòlái",
        targetTranslation = "Terima kasih sudah khusus datang mengantarkan dokumen ini.",
        correctAnswer = "Terima kasih sudah khusus datang mengantarkan dokumen ini.",
        audioToSpeak = "谢谢你特地跑一趟把文件送过来",
        options = listOf(
            "Terima kasih sudah khusus datang mengantarkan dokumen ini.",
            "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
            "Dia suka parfum beraroma bunga yang lembut.",
            "Anak kecil menempel kertas warna di buku gambar dengan lem."
        )
    ),

    Exercise(
        id = "u230_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 雨后 山谷 里 遍地 开 满 了 野花",
        targetPinyin = "Chūntiān yǔhòu shāngǔ lǐ biàndì kāi mǎn le yěhuā",
        targetTranslation = "Setelah hujan musim semi lembah dipenuhi bunga liar di mana-mana.",
        correctAnswer = "Setelah hujan musim semi lembah dipenuhi bunga liar di mana-mana.",
        illustrationRes = 0,
        audioToSpeak = "春天雨后山谷里遍地开满了野花",
        options = listOf(
            "Setelah hujan musim semi lembah dipenuhi bunga liar di mana-mana.",
            "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan.",
            "Ibu khusus bangun pagi-pagi memasakkan mie panjang umur untukku.",
            "Terima kasih sudah khusus datang mengantarkan dokumen ini."
        )
    ),

    Exercise(
        id = "u230_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih sudah khusus datang mengantarkan dokumen ini.",
        targetHanzi = "谢谢 你 特地 跑 一 趟 把 文件 送 过来",
        targetPinyin = "Xièxie nǐ tèdì pǎo yí tàng bǎ wénjiàn sòng guòlái",
        wordChips = listOf("送:sòng", "特地:tèdì", "文件:wénjiàn", "你:nǐ", "把:bǎ", "谢谢:Xièxie", "一:yí", "趟:tàng", "跑:pǎo", "过来:guòlái"),
        correctAnswer = "谢谢,你,特地,跑,一,趟,把,文件,送,过来",
        illustrationRes = 0,
        audioToSpeak = "谢谢你特地跑一趟把文件送过来"
    ),

    Exercise(
        id = "u230_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah hujan musim semi lembah dipenuhi bunga liar di mana-mana.",
        targetHanzi = "春天 雨后 山谷 里 遍地 开 满 了 野花",
        targetPinyin = "Chūntiān yǔhòu shāngǔ lǐ biàndì kāi mǎn le yěhuā",
        wordChips = listOf("遍地:biàndì", "野花:yěhuā", "开:kāi", "山谷:shāngǔ", "满:mǎn", "了:le", "里:lǐ", "春天:Chūntiān", "雨后:yǔhòu"),
        correctAnswer = "春天,雨后,山谷,里,遍地,开,满,了,野花",
        audioToSpeak = "春天雨后山谷里遍地开满了野花"
    )
)
