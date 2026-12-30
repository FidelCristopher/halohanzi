package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab207Stage2Part1Exercises = listOf(
    Exercise(
        id = "u207_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他卷起袖子开始帮妈妈洗菜",
        targetPinyin = "Tā juǎn qǐ xiùzi kāishǐ bāng māma xǐcài",
        targetTranslation = "Dia menggulung lengan baju mulai membantu ibu mencuci sayur.",
        dialogueSpeakerText = "晚上风凉出门披件外套吧",
        dialogueSpeakerPinyin = "Wǎnshang fēng liáng chūmén pī jiàn wàitào ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈:māma", "洗菜:xǐcài", "开始:kāishǐ", "他:Tā", "起:qǐ", "帮:bāng", "袖子:xiùzi", "卷:juǎn"),
        correctAnswer = "他,卷,起,袖子,开始,帮,妈妈,洗菜",
        audioToSpeak = "他卷起袖子开始帮妈妈洗菜"
    ),
    Exercise(
        id = "u207_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚上风凉出门披件外套吧",
        targetPinyin = "Wǎnshang fēng liáng chūmén pī jiàn wàitào ba",
        targetTranslation = "Malam hari angin dingin, sampirkan jaket saat keluar.",
        dialogueSpeakerText = "他卷起袖子开始帮妈妈洗菜",
        dialogueSpeakerPinyin = "Tā juǎn qǐ xiùzi kāishǐ bāng māma xǐcài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("外套:wàitào", "风:fēng", "件:jiàn", "凉:liáng", "吧:ba", "出门:chūmén", "晚上:Wǎnshang", "披:pī"),
        correctAnswer = "晚上,风,凉,出门,披,件,外套,吧",
        audioToSpeak = "晚上风凉出门披件外套吧"
    ),
    Exercise(
        id = "u207_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他卷起袖子开始帮妈妈洗菜",
        targetPinyin = "Tā juǎn qǐ xiùzi kāishǐ bāng māma xǐcài",
        targetTranslation = "Dia menggulung lengan baju mulai membantu ibu mencuci sayur.",
        sentenceWithBlank = "____ 卷 起 袖子 开始 帮 妈妈 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "洗菜:xǐcài", "妈妈:māma", "开始:kāishǐ"),
        correctAnswer = "他,洗菜",
        audioToSpeak = "他卷起袖子开始帮妈妈洗菜"
    ),
    Exercise(
        id = "u207_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚上风凉出门披件外套吧",
        targetPinyin = "Wǎnshang fēng liáng chūmén pī jiàn wàitào ba",
        targetTranslation = "Malam hari angin dingin, sampirkan jaket saat keluar.",
        sentenceWithBlank = "____ 风 凉 出门 披 件 外套 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚上:Wǎnshang", "吧:ba", "外套:wàitào", "风:fēng"),
        correctAnswer = "晚上,吧",
        audioToSpeak = "晚上风凉出门披件外套吧"
    ),
    Exercise(
        id = "u207_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卷",
        targetPinyin = "juǎn",
        targetTranslation = "menggulung",
        correctAnswer = "menggulung",
        audioToSpeak = "卷",
        pictureOptions = listOf(
            PictureOption("u207_s2_p1_opt1_1", "menggulung", "", R.drawable.art_etq_gift, true),
            PictureOption("u207_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u207_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u207_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u207_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "披",
        targetPinyin = "pī",
        targetTranslation = "menyampirkan di bahu",
        correctAnswer = "menyampirkan di bahu",
        audioToSpeak = "披",
        pictureOptions = listOf(
            PictureOption("u207_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u207_s2_p1_opt2_1", "menyampirkan di bahu", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u207_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u207_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u207_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跪",
        targetPinyin = "guì",
        targetTranslation = "berlutut",
        correctAnswer = "berlutut",
        audioToSpeak = "跪",
        pictureOptions = listOf(
            PictureOption("u207_s2_p1_q3_pc1_opt4", "berlutut", "", R.drawable.art_etq_bow, true),
            PictureOption("u207_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u207_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u207_s2_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u207_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s2_p1_m3_1", "卷", "juǎn", "menggulung"),
            MatchPairItem("u207_s2_p1_m3_2", "披", "pī", "menyampirkan di bahu"),
            MatchPairItem("u207_s2_p1_m3_3", "跪", "guì", "berlutut")
        )
    ),

    Exercise(
        id = "u207_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggulung",
        sentenceWithBlank = "卷 (________)",
        targetHanzi = "卷",
        targetPinyin = "juǎn",
        correctAnswer = "juan",
        keyboardKeys = listOf("j", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "卷"
    ),

    Exercise(
        id = "u207_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyampirkan di bahu",
        sentenceWithBlank = "披 (________)",
        targetHanzi = "披",
        targetPinyin = "pī",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "披"
    ),

    Exercise(
        id = "u207_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 卷 起 袖子 开始 帮 妈妈 洗菜",
        targetPinyin = "Tā juǎn qǐ xiùzi kāishǐ bāng māma xǐcài",
        targetTranslation = "Dia menggulung lengan baju mulai membantu ibu mencuci sayur.",
        correctAnswer = "Dia menggulung lengan baju mulai membantu ibu mencuci sayur.",
        audioToSpeak = "他卷起袖子开始帮妈妈洗菜",
        options = listOf(
            "Dia menggulung lengan baju mulai membantu ibu mencuci sayur.",
            "Dia berlutut satu lutut melamar gadis tercintanya.",
            "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
            "Tali sepatumu lepas, cepat jongkok dan ikat."
        )
    ),

    Exercise(
        id = "u207_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 风 凉 出门 披 件 外套 吧",
        targetPinyin = "Wǎnshang fēng liáng chūmén pī jiàn wàitào ba",
        targetTranslation = "Malam hari angin dingin, sampirkan jaket saat keluar.",
        correctAnswer = "Malam hari angin dingin, sampirkan jaket saat keluar.",
        illustrationRes = 0,
        audioToSpeak = "晚上风凉出门披件外套吧",
        options = listOf(
            "Malam hari angin dingin, sampirkan jaket saat keluar.",
            "Setelah rapat bubar ayo kita makan bersama.",
            "Roti yang baru keluar oven memancarkan aroma menggoda.",
            "Hujan berhenti, awan gelap di langit perlahan bubar."
        )
    ),

    Exercise(
        id = "u207_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menggulung lengan baju mulai membantu ibu mencuci sayur.",
        targetHanzi = "他 卷 起 袖子 开始 帮 妈妈 洗菜",
        targetPinyin = "Tā juǎn qǐ xiùzi kāishǐ bāng māma xǐcài",
        wordChips = listOf("妈妈:māma", "洗菜:xǐcài", "开始:kāishǐ", "他:Tā", "起:qǐ", "帮:bāng", "袖子:xiùzi", "卷:juǎn"),
        correctAnswer = "他,卷,起,袖子,开始,帮,妈妈,洗菜",
        illustrationRes = 0,
        audioToSpeak = "他卷起袖子开始帮妈妈洗菜"
    ),

    Exercise(
        id = "u207_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari angin dingin, sampirkan jaket saat keluar.",
        targetHanzi = "晚上 风 凉 出门 披 件 外套 吧",
        targetPinyin = "Wǎnshang fēng liáng chūmén pī jiàn wàitào ba",
        wordChips = listOf("外套:wàitào", "风:fēng", "件:jiàn", "凉:liáng", "吧:ba", "出门:chūmén", "晚上:Wǎnshang", "披:pī"),
        correctAnswer = "晚上,风,凉,出门,披,件,外套,吧",
        audioToSpeak = "晚上风凉出门披件外套吧"
    )
)

val bab207Stage2Part2Exercises = listOf(
    Exercise(
        id = "u207_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "披",
        targetPinyin = "pī",
        targetTranslation = "menyampirkan di bahu",
        correctAnswer = "menyampirkan di bahu",
        audioToSpeak = "披",
        pictureOptions = listOf(
            PictureOption("u207_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u207_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u207_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u207_s2_p2_opt1_1", "menyampirkan di bahu", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u207_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跪",
        targetPinyin = "guì",
        targetTranslation = "berlutut",
        correctAnswer = "berlutut",
        audioToSpeak = "跪",
        pictureOptions = listOf(
            PictureOption("u207_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u207_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u207_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u207_s2_p2_opt2_1", "berlutut", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u207_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卷",
        targetPinyin = "juǎn",
        targetTranslation = "menggulung",
        correctAnswer = "menggulung",
        audioToSpeak = "卷",
        pictureOptions = listOf(
            PictureOption("u207_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u207_s2_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u207_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u207_s2_p2_q3_pc1_opt3", "menggulung", "", R.drawable.art_etq_gift, true)
        )
    ),
    Exercise(
        id = "u207_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s2_p2_m3_1", "卷", "juǎn", "menggulung"),
            MatchPairItem("u207_s2_p2_m3_2", "披", "pī", "menyampirkan di bahu"),
            MatchPairItem("u207_s2_p2_m3_3", "跪", "guì", "berlutut")
        )
    ),

    Exercise(
        id = "u207_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyampirkan di bahu",
        sentenceWithBlank = "披 (________)",
        targetHanzi = "披",
        targetPinyin = "pī",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "披"
    ),

    Exercise(
        id = "u207_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlutut",
        sentenceWithBlank = "跪 (________)",
        targetHanzi = "跪",
        targetPinyin = "guì",
        correctAnswer = "gui",
        keyboardKeys = listOf("g", "u", "i", "a", "e", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "跪"
    ),

    Exercise(
        id = "u207_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 单膝 跪 地 向 心爱 的 女孩 求婚",
        targetPinyin = "Tā dānxī guì dì xiàng xīn’ài de nǚhái qiúhūn",
        targetTranslation = "Dia berlutut satu lutut melamar gadis tercintanya.",
        correctAnswer = "Dia berlutut satu lutut melamar gadis tercintanya.",
        audioToSpeak = "他单膝跪地向心爱的女孩求婚",
        options = listOf(
            "Dia berlutut satu lutut melamar gadis tercintanya.",
            "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
            "Tali sepatumu lepas, cepat jongkok dan ikat.",
            "Setelah rapat bubar ayo kita makan bersama."
        )
    ),

    Exercise(
        id = "u207_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "把 这 张 海报 轻轻 卷 起来 放进 袋子",
        targetPinyin = "Bǎ zhè zhāng hǎibào qīngqīng juǎn qǐlái fàngjìn dàizi",
        targetTranslation = "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
        correctAnswer = "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
        illustrationRes = 0,
        audioToSpeak = "把这张海报轻轻卷起来放进袋子",
        options = listOf(
            "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
            "Roti yang baru keluar oven memancarkan aroma menggoda.",
            "Hujan berhenti, awan gelap di langit perlahan bubar.",
            "Saat belajar jangan lihat ponsel agar fokus tidak terpecah."
        )
    ),

    Exercise(
        id = "u207_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berlutut satu lutut melamar gadis tercintanya.",
        targetHanzi = "他 单膝 跪 地 向 心爱 的 女孩 求婚",
        targetPinyin = "Tā dānxī guì dì xiàng xīn’ài de nǚhái qiúhūn",
        wordChips = listOf("求婚:qiúhūn", "心爱:xīn’ài", "跪:guì", "的:de", "他:Tā", "单膝:dānxī", "地:dì", "向:xiàng", "女孩:nǚhái"),
        correctAnswer = "他,单膝,跪,地,向,心爱,的,女孩,求婚",
        illustrationRes = 0,
        audioToSpeak = "他单膝跪地向心爱的女孩求婚"
    ),

    Exercise(
        id = "u207_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
        targetHanzi = "把 这 张 海报 轻轻 卷 起来 放进 袋子",
        targetPinyin = "Bǎ zhè zhāng hǎibào qīngqīng juǎn qǐlái fàngjìn dàizi",
        wordChips = listOf("起来:qǐlái", "这:zhè", "把:Bǎ", "放进:fàngjìn", "袋子:dàizi", "轻轻:qīngqīng", "张:zhāng", "海报:hǎibào", "卷:juǎn"),
        correctAnswer = "把,这,张,海报,轻轻,卷,起来,放进,袋子",
        audioToSpeak = "把这张海报轻轻卷起来放进袋子"
    )
)
