package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab215Stage7Part1Exercises = listOf(
    Exercise(
        id = "u215_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "表哥明年国庆节要娶他相恋五年的女友",
        targetPinyin = "Biǎogē míngnián Guóqìngjié yào qǔ tā xiāngliàn wǔ nián de nǚyǒu",
        targetTranslation = "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
        dialogueSpeakerText = "百米赛跑发令枪一响运动员飞奔而出",
        dialogueSpeakerPinyin = "Bǎimǐ sàipǎo fālìng qiāng yì xiǎng yùndòngyuán fēibēn ér chū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "娶:qǔ", "女友:nǚyǒu", "相恋:xiāngliàn", "国庆节:Guóqìngjié", "的:de", "他:tā", "年:nián", "表哥:Biǎogē", "明年:míngnián", "五:wǔ"),
        correctAnswer = "表哥,明年,国庆节,要,娶,他,相恋,五,年,的,女友",
        audioToSpeak = "表哥明年国庆节要娶他相恋五年的女友"
    ),
    Exercise(
        id = "u215_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "百米赛跑发令枪一响运动员飞奔而出",
        targetPinyin = "Bǎimǐ sàipǎo fālìng qiāng yì xiǎng yùndòngyuán fēibēn ér chū",
        targetTranslation = "Begitu pistol start lari 100 meter berbunyi atlet melesat keluar.",
        dialogueSpeakerText = "表哥明年国庆节要娶他相恋五年的女友",
        dialogueSpeakerPinyin = "Biǎogē míngnián Guóqìngjié yào qǔ tā xiāngliàn wǔ nián de nǚyǒu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("响:xiǎng", "出:chū", "飞奔:fēibēn", "发令:fālìng", "一:yì", "枪:qiāng", "赛跑:sàipǎo", "运动员:yùndòngyuán", "百米:Bǎimǐ", "而:ér"),
        correctAnswer = "百米,赛跑,发令,枪,一,响,运动员,飞奔,而,出",
        audioToSpeak = "百米赛跑发令枪一响运动员飞奔而出"
    ),
    Exercise(
        id = "u215_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "表哥明年国庆节要娶他相恋五年的女友",
        targetPinyin = "Biǎogē míngnián Guóqìngjié yào qǔ tā xiāngliàn wǔ nián de nǚyǒu",
        targetTranslation = "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
        sentenceWithBlank = "____ 明年 国庆节 要 娶 他 相恋 五 年 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("表哥:Biǎogē", "女友:nǚyǒu", "要:yào", "娶:qǔ"),
        correctAnswer = "表哥,女友",
        audioToSpeak = "表哥明年国庆节要娶他相恋五年的女友"
    ),
    Exercise(
        id = "u215_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "百米赛跑发令枪一响运动员飞奔而出",
        targetPinyin = "Bǎimǐ sàipǎo fālìng qiāng yì xiǎng yùndòngyuán fēibēn ér chū",
        targetTranslation = "Begitu pistol start lari 100 meter berbunyi atlet melesat keluar.",
        sentenceWithBlank = "____ 赛跑 发令 枪 一 响 运动员 飞奔 而 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("百米:Bǎimǐ", "出:chū", "响:xiǎng", "飞奔:fēibēn"),
        correctAnswer = "百米,出",
        audioToSpeak = "百米赛跑发令枪一响运动员飞奔而出"
    ),
    Exercise(
        id = "u215_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "娶",
        targetPinyin = "qǔ",
        targetTranslation = "menikahi (memperistri)",
        correctAnswer = "menikahi (memperistri)",
        audioToSpeak = "娶",
        pictureOptions = listOf(
            PictureOption("u215_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u215_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u215_s7_p1_opt1_1", "menikahi (memperistri)", "", R.drawable.art_rel_wedding, true)
        )
    ),

    Exercise(
        id = "u215_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枪",
        targetPinyin = "qiāng",
        targetTranslation = "senapan / pistol",
        correctAnswer = "senapan / pistol",
        audioToSpeak = "枪",
        pictureOptions = listOf(
            PictureOption("u215_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u215_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u215_s7_p1_opt2_1", "senapan / pistol", "", R.drawable.art_eval_trophy, true),
            PictureOption("u215_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u215_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s7_p1_m3_1", "娶", "qǔ", "menikahi (memperistri)"),
            MatchPairItem("u215_s7_p1_m3_2", "枪", "qiāng", "senapan / pistol")
        )
    ),

    Exercise(
        id = "u215_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikahi (memperistri)",
        sentenceWithBlank = "娶 (________)",
        targetHanzi = "娶",
        targetPinyin = "qǔ",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "娶"
    ),

    Exercise(
        id = "u215_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senapan / pistol",
        sentenceWithBlank = "枪 (________)",
        targetHanzi = "枪",
        targetPinyin = "qiāng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "枪"
    ),

    Exercise(
        id = "u215_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "表哥 明年 国庆节 要 娶 他 相恋 五 年 的 女友",
        targetPinyin = "Biǎogē míngnián Guóqìngjié yào qǔ tā xiāngliàn wǔ nián de nǚyǒu",
        targetTranslation = "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
        correctAnswer = "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
        audioToSpeak = "表哥明年国庆节要娶他相恋五年的女友",
        options = listOf(
            "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
            "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga.",
            "Mengantre setengah jam beberapa orang mulai tidak sabar.",
            "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat."
        )
    ),

    Exercise(
        id = "u215_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "百米 赛跑 发令 枪 一 响 运动员 飞奔 而 出",
        targetPinyin = "Bǎimǐ sàipǎo fālìng qiāng yì xiǎng yùndòngyuán fēibēn ér chū",
        targetTranslation = "Begitu pistol start lari 100 meter berbunyi atlet melesat keluar.",
        correctAnswer = "Begitu pistol start lari 100 meter berbunyi atlet melesat keluar.",
        illustrationRes = 0,
        audioToSpeak = "百米赛跑发令枪一响运动员飞奔而出",
        options = listOf(
            "Begitu pistol start lari 100 meter berbunyi atlet melesat keluar.",
            "Sarapan saya makan sebatang sosis panggang dan sebutir telur.",
            "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
            "Dia merasa sangat bahagia bisa menikahi istri yang begitu baik."
        )
    ),

    Exercise(
        id = "u215_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
        targetHanzi = "表哥 明年 国庆节 要 娶 他 相恋 五 年 的 女友",
        targetPinyin = "Biǎogē míngnián Guóqìngjié yào qǔ tā xiāngliàn wǔ nián de nǚyǒu",
        wordChips = listOf("要:yào", "娶:qǔ", "女友:nǚyǒu", "相恋:xiāngliàn", "国庆节:Guóqìngjié", "的:de", "他:tā", "年:nián", "表哥:Biǎogē", "明年:míngnián", "五:wǔ"),
        correctAnswer = "表哥,明年,国庆节,要,娶,他,相恋,五,年,的,女友",
        illustrationRes = 0,
        audioToSpeak = "表哥明年国庆节要娶他相恋五年的女友"
    ),

    Exercise(
        id = "u215_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu pistol start lari 100 meter berbunyi atlet melesat keluar.",
        targetHanzi = "百米 赛跑 发令 枪 一 响 运动员 飞奔 而 出",
        targetPinyin = "Bǎimǐ sàipǎo fālìng qiāng yì xiǎng yùndòngyuán fēibēn ér chū",
        wordChips = listOf("响:xiǎng", "出:chū", "飞奔:fēibēn", "发令:fālìng", "一:yì", "枪:qiāng", "赛跑:sàipǎo", "运动员:yùndòngyuán", "百米:Bǎimǐ", "而:ér"),
        correctAnswer = "百米,赛跑,发令,枪,一,响,运动员,飞奔,而,出",
        audioToSpeak = "百米赛跑发令枪一响运动员飞奔而出"
    )
)

val bab215Stage7Part2Exercises = listOf(
    Exercise(
        id = "u215_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枪",
        targetPinyin = "qiāng",
        targetTranslation = "senapan / pistol",
        correctAnswer = "senapan / pistol",
        audioToSpeak = "枪",
        pictureOptions = listOf(
            PictureOption("u215_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u215_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u215_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u215_s7_p2_opt1_1", "senapan / pistol", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u215_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "娶",
        targetPinyin = "qǔ",
        targetTranslation = "menikahi (memperistri)",
        correctAnswer = "menikahi (memperistri)",
        audioToSpeak = "娶",
        pictureOptions = listOf(
            PictureOption("u215_s7_p2_q2_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s7_p2_q2_pc1_opt4", "menikahi (memperistri)", "", R.drawable.art_rel_wedding, true),
            PictureOption("u215_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u215_s7_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u215_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s7_p2_m2_1", "娶", "qǔ", "menikahi (memperistri)"),
            MatchPairItem("u215_s7_p2_m2_2", "枪", "qiāng", "senapan / pistol")
        )
    ),

    Exercise(
        id = "u215_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senapan / pistol",
        sentenceWithBlank = "枪 (________)",
        targetHanzi = "枪",
        targetPinyin = "qiāng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "枪"
    ),

    Exercise(
        id = "u215_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 觉得 能 娶 到 这么 善良 的 妻子 真 幸福",
        targetPinyin = "Tā juéde néng qǔ dào zhème shànliáng de qīzi zhēn xìngfú",
        targetTranslation = "Dia merasa sangat bahagia bisa menikahi istri yang begitu baik.",
        correctAnswer = "Dia merasa sangat bahagia bisa menikahi istri yang begitu baik.",
        audioToSpeak = "他觉得能娶到这么善良的妻子真幸福",
        options = listOf(
            "Dia merasa sangat bahagia bisa menikahi istri yang begitu baik.",
            "Mengantre setengah jam beberapa orang mulai tidak sabar.",
            "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
            "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak."
        )
    ),

    Exercise(
        id = "u215_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小朋友 们 在 公园 玩 玩具 水 枪 非常 开心",
        targetPinyin = "Xiǎopéngyou men zài gōngyuán wán wánjù shuǐ qiāng fēicháng kāixīn",
        targetTranslation = "Anak-anak bermain pistol air mainan di taman dengan sangat gembira.",
        correctAnswer = "Anak-anak bermain pistol air mainan di taman dengan sangat gembira.",
        illustrationRes = 0,
        audioToSpeak = "小朋友们在公园玩玩具水枪非常开心",
        options = listOf(
            "Anak-anak bermain pistol air mainan di taman dengan sangat gembira.",
            "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya.",
            "Begitu pistol start lari 100 meter berbunyi atlet melesat keluar.",
            "Dia merasa sangat bahagia bisa menikahi istri yang begitu baik."
        )
    ),

    Exercise(
        id = "u215_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia merasa sangat bahagia bisa menikahi istri yang begitu baik.",
        targetHanzi = "他 觉得 能 娶 到 这么 善良 的 妻子 真 幸福",
        targetPinyin = "Tā juéde néng qǔ dào zhème shànliáng de qīzi zhēn xìngfú",
        wordChips = listOf("幸福:xìngfú", "能:néng", "的:de", "到:dào", "这么:zhème", "觉得:juéde", "真:zhēn", "妻子:qīzi", "他:Tā", "娶:qǔ", "善良:shànliáng"),
        correctAnswer = "他,觉得,能,娶,到,这么,善良,的,妻子,真,幸福",
        illustrationRes = 0,
        audioToSpeak = "他觉得能娶到这么善良的妻子真幸福"
    ),

    Exercise(
        id = "u215_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak bermain pistol air mainan di taman dengan sangat gembira.",
        targetHanzi = "小朋友 们 在 公园 玩 玩具 水 枪 非常 开心",
        targetPinyin = "Xiǎopéngyou men zài gōngyuán wán wánjù shuǐ qiāng fēicháng kāixīn",
        wordChips = listOf("枪:qiāng", "在:zài", "玩:wán", "非常:fēicháng", "公园:gōngyuán", "玩具:wánjù", "水:shuǐ", "开心:kāixīn", "小朋友:Xiǎopéngyou", "们:men"),
        correctAnswer = "小朋友,们,在,公园,玩,玩具,水,枪,非常,开心",
        audioToSpeak = "小朋友们在公园玩玩具水枪非常开心"
    )
)
