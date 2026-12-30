package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab229Stage7Part1Exercises = listOf(
    Exercise(
        id = "u229_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条羊毛围巾摸起来非常柔软舒服",
        targetPinyin = "Zhètiáo yángmáo wéijīn mō qǐlái fēicháng róuruǎn shūfu",
        targetTranslation = "Syal wol ini sangat lembut dan nyaman disentuh.",
        dialogueSpeakerText = "过年时大街小巷都挂满了红彤彤的灯笼",
        dialogueSpeakerPinyin = "Guònián shí dàjiēxiǎoxiàng dōu guàmǎn le hóngtōngtōng de dēnglong",
        dialogueBlankIsFirst = true,
        wordChips = listOf("起来:qǐlái", "这条:Zhètiáo", "舒服:shūfu", "非常:fēicháng", "羊毛:yángmáo", "围巾:wéijīn", "摸:mō", "柔软:róuruǎn"),
        correctAnswer = "这条,羊毛,围巾,摸,起来,非常,柔软,舒服",
        audioToSpeak = "这条羊毛围巾摸起来非常柔软舒服"
    ),
    Exercise(
        id = "u229_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "过年时大街小巷都挂满了红彤彤的灯笼",
        targetPinyin = "Guònián shí dàjiēxiǎoxiàng dōu guàmǎn le hóngtōngtōng de dēnglong",
        targetTranslation = "Saat Imlek jalanan dan gang dipenuhi lampion merah menyala.",
        dialogueSpeakerText = "这条羊毛围巾摸起来非常柔软舒服",
        dialogueSpeakerPinyin = "Zhètiáo yángmáo wéijīn mō qǐlái fēicháng róuruǎn shūfu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("挂满:guàmǎn", "时:shí", "的:de", "红彤彤:hóngtōngtōng", "大街小巷:dàjiēxiǎoxiàng", "过年:Guònián", "灯笼:dēnglong", "都:dōu", "了:le"),
        correctAnswer = "过年,时,大街小巷,都,挂满,了,红彤彤,的,灯笼",
        audioToSpeak = "过年时大街小巷都挂满了红彤彤的灯笼"
    ),
    Exercise(
        id = "u229_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条羊毛围巾摸起来非常柔软舒服",
        targetPinyin = "Zhètiáo yángmáo wéijīn mō qǐlái fēicháng róuruǎn shūfu",
        targetTranslation = "Syal wol ini sangat lembut dan nyaman disentuh.",
        sentenceWithBlank = "____ 羊毛 围巾 摸 起来 非常 柔软 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "舒服:shūfu", "起来:qǐlái", "非常:fēicháng"),
        correctAnswer = "这条,舒服",
        audioToSpeak = "这条羊毛围巾摸起来非常柔软舒服"
    ),
    Exercise(
        id = "u229_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "过年时大街小巷都挂满了红彤彤的灯笼",
        targetPinyin = "Guònián shí dàjiēxiǎoxiàng dōu guàmǎn le hóngtōngtōng de dēnglong",
        targetTranslation = "Saat Imlek jalanan dan gang dipenuhi lampion merah menyala.",
        sentenceWithBlank = "____ 时 大街小巷 都 挂满 了 红彤彤 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("过年:Guònián", "灯笼:dēnglong", "挂满:guàmǎn", "时:shí"),
        correctAnswer = "过年,灯笼",
        audioToSpeak = "过年时大街小巷都挂满了红彤彤的灯笼"
    ),
    Exercise(
        id = "u229_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "柔软",
        targetPinyin = "róuruǎn",
        targetTranslation = "lembut / empuk",
        correctAnswer = "lembut / empuk",
        audioToSpeak = "柔软",
        pictureOptions = listOf(
            PictureOption("u229_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u229_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u229_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u229_s7_p1_opt1_1", "lembut / empuk", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u229_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯笼",
        targetPinyin = "dēnglong",
        targetTranslation = "lampion",
        correctAnswer = "lampion",
        audioToSpeak = "灯笼",
        pictureOptions = listOf(
            PictureOption("u229_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u229_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u229_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u229_s7_p1_opt2_1", "lampion", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u229_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s7_p1_m3_1", "柔软", "róuruǎn", "lembut / empuk"),
            MatchPairItem("u229_s7_p1_m3_2", "灯笼", "dēnglong", "lampion")
        )
    ),

    Exercise(
        id = "u229_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembut / empuk",
        sentenceWithBlank = "柔软 (________)",
        targetHanzi = "柔软",
        targetPinyin = "róuruǎn",
        correctAnswer = "rouruan",
        keyboardKeys = listOf("r", "o", "u", "a", "n", "e", "i", "g", "h", "s", "t", "l"),
        audioToSpeak = "柔软"
    ),

    Exercise(
        id = "u229_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampion",
        sentenceWithBlank = "灯笼 (________)",
        targetHanzi = "灯笼",
        targetPinyin = "dēnglong",
        correctAnswer = "denglong",
        keyboardKeys = listOf("d", "e", "n", "g", "l", "o", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "灯笼"
    ),

    Exercise(
        id = "u229_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 羊毛 围巾 摸 起来 非常 柔软 舒服",
        targetPinyin = "Zhètiáo yángmáo wéijīn mō qǐlái fēicháng róuruǎn shūfu",
        targetTranslation = "Syal wol ini sangat lembut dan nyaman disentuh.",
        correctAnswer = "Syal wol ini sangat lembut dan nyaman disentuh.",
        audioToSpeak = "这条羊毛围巾摸起来非常柔软舒服",
        options = listOf(
            "Syal wol ini sangat lembut dan nyaman disentuh.",
            "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu.",
            "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
            "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju."
        )
    ),

    Exercise(
        id = "u229_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过年 时 大街小巷 都 挂满 了 红彤彤 的 灯笼",
        targetPinyin = "Guònián shí dàjiēxiǎoxiàng dōu guàmǎn le hóngtōngtōng de dēnglong",
        targetTranslation = "Saat Imlek jalanan dan gang dipenuhi lampion merah menyala.",
        correctAnswer = "Saat Imlek jalanan dan gang dipenuhi lampion merah menyala.",
        illustrationRes = 0,
        audioToSpeak = "过年时大街小巷都挂满了红彤彤的灯笼",
        options = listOf(
            "Saat Imlek jalanan dan gang dipenuhi lampion merah menyala.",
            "Dia selalu memikirkan orang lain di segala hal, sangat disukai semua.",
            "Syal wol ini sangat lembut dan nyaman disentuh.",
            "Berjalan di pasir pantai lembut mendengar ombak sungguh nikmat."
        )
    ),

    Exercise(
        id = "u229_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Syal wol ini sangat lembut dan nyaman disentuh.",
        targetHanzi = "这条 羊毛 围巾 摸 起来 非常 柔软 舒服",
        targetPinyin = "Zhètiáo yángmáo wéijīn mō qǐlái fēicháng róuruǎn shūfu",
        wordChips = listOf("起来:qǐlái", "这条:Zhètiáo", "舒服:shūfu", "非常:fēicháng", "羊毛:yángmáo", "围巾:wéijīn", "摸:mō", "柔软:róuruǎn"),
        correctAnswer = "这条,羊毛,围巾,摸,起来,非常,柔软,舒服",
        illustrationRes = 0,
        audioToSpeak = "这条羊毛围巾摸起来非常柔软舒服"
    ),

    Exercise(
        id = "u229_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat Imlek jalanan dan gang dipenuhi lampion merah menyala.",
        targetHanzi = "过年 时 大街小巷 都 挂满 了 红彤彤 的 灯笼",
        targetPinyin = "Guònián shí dàjiēxiǎoxiàng dōu guàmǎn le hóngtōngtōng de dēnglong",
        wordChips = listOf("挂满:guàmǎn", "时:shí", "的:de", "红彤彤:hóngtōngtōng", "大街小巷:dàjiēxiǎoxiàng", "过年:Guònián", "灯笼:dēnglong", "都:dōu", "了:le"),
        correctAnswer = "过年,时,大街小巷,都,挂满,了,红彤彤,的,灯笼",
        audioToSpeak = "过年时大街小巷都挂满了红彤彤的灯笼"
    )
)

val bab229Stage7Part2Exercises = listOf(
    Exercise(
        id = "u229_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯笼",
        targetPinyin = "dēnglong",
        targetTranslation = "lampion",
        correctAnswer = "lampion",
        audioToSpeak = "灯笼",
        pictureOptions = listOf(
            PictureOption("u229_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u229_s7_p2_opt1_1", "lampion", "", R.drawable.art_fam_room, true),
            PictureOption("u229_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u229_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u229_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "柔软",
        targetPinyin = "róuruǎn",
        targetTranslation = "lembut / empuk",
        correctAnswer = "lembut / empuk",
        audioToSpeak = "柔软",
        pictureOptions = listOf(
            PictureOption("u229_s7_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u229_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u229_s7_p2_q2_pc1_opt4", "lembut / empuk", "", R.drawable.art_rel_couple, true),
            PictureOption("u229_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u229_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s7_p2_m2_1", "柔软", "róuruǎn", "lembut / empuk"),
            MatchPairItem("u229_s7_p2_m2_2", "灯笼", "dēnglong", "lampion")
        )
    ),

    Exercise(
        id = "u229_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampion",
        sentenceWithBlank = "灯笼 (________)",
        targetHanzi = "灯笼",
        targetPinyin = "dēnglong",
        correctAnswer = "denglong",
        keyboardKeys = listOf("d", "e", "n", "g", "l", "o", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "灯笼"
    ),

    Exercise(
        id = "u229_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "踩 在 柔软 的 沙滩 上 听 海浪 声 真 惬意",
        targetPinyin = "Cǎi zài róuruǎn de shātān shàng tīng hǎilàng shēng zhēn qièyì",
        targetTranslation = "Berjalan di pasir pantai lembut mendengar ombak sungguh nikmat.",
        correctAnswer = "Berjalan di pasir pantai lembut mendengar ombak sungguh nikmat.",
        audioToSpeak = "踩在柔软的沙滩上听海浪声真惬意",
        options = listOf(
            "Berjalan di pasir pantai lembut mendengar ombak sungguh nikmat.",
            "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
            "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
            "Di depan lampu merah menyala, sopir perlahan menginjak rem."
        )
    ),

    Exercise(
        id = "u229_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "元宵节 晚上 孩子 们 提 着 小 灯笼 逛 公园",
        targetPinyin = "Yuánxiāojié wǎnshang háizi men tí zhe xiǎo dēnglong guàng gōngyuán",
        targetTranslation = "Malam Festival Lentera anak-anak menenteng lampion kecil keliling taman.",
        correctAnswer = "Malam Festival Lentera anak-anak menenteng lampion kecil keliling taman.",
        illustrationRes = 0,
        audioToSpeak = "元宵节晚上孩子们提着小灯笼逛公园",
        options = listOf(
            "Malam Festival Lentera anak-anak menenteng lampion kecil keliling taman.",
            "Syal wol ini sangat lembut dan nyaman disentuh.",
            "Saat Imlek jalanan dan gang dipenuhi lampion merah menyala.",
            "Berjalan di pasir pantai lembut mendengar ombak sungguh nikmat."
        )
    ),

    Exercise(
        id = "u229_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berjalan di pasir pantai lembut mendengar ombak sungguh nikmat.",
        targetHanzi = "踩 在 柔软 的 沙滩 上 听 海浪 声 真 惬意",
        targetPinyin = "Cǎi zài róuruǎn de shātān shàng tīng hǎilàng shēng zhēn qièyì",
        wordChips = listOf("听:tīng", "柔软:róuruǎn", "踩:Cǎi", "的:de", "上:shàng", "沙滩:shātān", "声:shēng", "海浪:hǎilàng", "惬意:qièyì", "真:zhēn", "在:zài"),
        correctAnswer = "踩,在,柔软,的,沙滩,上,听,海浪,声,真,惬意",
        illustrationRes = 0,
        audioToSpeak = "踩在柔软的沙滩上听海浪声真惬意"
    ),

    Exercise(
        id = "u229_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam Festival Lentera anak-anak menenteng lampion kecil keliling taman.",
        targetHanzi = "元宵节 晚上 孩子 们 提 着 小 灯笼 逛 公园",
        targetPinyin = "Yuánxiāojié wǎnshang háizi men tí zhe xiǎo dēnglong guàng gōngyuán",
        wordChips = listOf("孩子:háizi", "元宵节:Yuánxiāojié", "提:tí", "晚上:wǎnshang", "灯笼:dēnglong", "们:men", "着:zhe", "小:xiǎo", "逛:guàng", "公园:gōngyuán"),
        correctAnswer = "元宵节,晚上,孩子,们,提,着,小,灯笼,逛,公园",
        audioToSpeak = "元宵节晚上孩子们提着小灯笼逛公园"
    )
)
