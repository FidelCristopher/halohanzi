package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab190Stage1Part1Exercises = listOf(
    Exercise(
        id = "u190_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "诚实守信是基本的社会道德",
        targetPinyin = "Chéngshí shǒuxìn shì jīběn de shèhuì dàodé",
        targetTranslation = "Jujur dan menepati janji adalah moral sosial dasar.",
        dialogueSpeakerText = "老师把一生都奉献给了教育",
        dialogueSpeakerPinyin = "Lǎoshī bǎ yìshēng dōu fèngxiàn gěi le jiàoyù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("诚实:Chéngshí", "基本:jīběn", "道德:dàodé", "社会:shèhuì", "的:de", "是:shì", "守信:shǒuxìn"),
        correctAnswer = "诚实,守信,是,基本,的,社会,道德",
        audioToSpeak = "诚实守信是基本的社会道德"
    ),
    Exercise(
        id = "u190_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师把一生都奉献给了教育",
        targetPinyin = "Lǎoshī bǎ yìshēng dōu fèngxiàn gěi le jiàoyù",
        targetTranslation = "Guru itu mengabdikan seluruh hidupnya untuk pendidikan.",
        dialogueSpeakerText = "诚实守信是基本的社会道德",
        dialogueSpeakerPinyin = "Chéngshí shǒuxìn shì jīběn de shèhuì dàodé",
        dialogueBlankIsFirst = false,
        wordChips = listOf("把:bǎ", "都:dōu", "老师:Lǎoshī", "教育:jiàoyù", "奉献:fèngxiàn", "一生:yìshēng", "了:le", "给:gěi"),
        correctAnswer = "老师,把,一生,都,奉献,给,了,教育",
        audioToSpeak = "老师把一生都奉献给了教育"
    ),
    Exercise(
        id = "u190_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "诚实守信是基本的社会道德",
        targetPinyin = "Chéngshí shǒuxìn shì jīběn de shèhuì dàodé",
        targetTranslation = "Jujur dan menepati janji adalah moral sosial dasar.",
        sentenceWithBlank = "____ 守信 是 基本 的 社会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("诚实:Chéngshí", "道德:dàodé", "基本:jīběn", "社会:shèhuì"),
        correctAnswer = "诚实,道德",
        audioToSpeak = "诚实守信是基本的社会道德"
    ),
    Exercise(
        id = "u190_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师把一生都奉献给了教育",
        targetPinyin = "Lǎoshī bǎ yìshēng dōu fèngxiàn gěi le jiàoyù",
        targetTranslation = "Guru itu mengabdikan seluruh hidupnya untuk pendidikan.",
        sentenceWithBlank = "____ 把 一生 都 奉献 给 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "教育:jiàoyù", "把:bǎ", "都:dōu"),
        correctAnswer = "老师,教育",
        audioToSpeak = "老师把一生都奉献给了教育"
    ),
    Exercise(
        id = "u190_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道德",
        targetPinyin = "dàodé",
        targetTranslation = "moral / etika",
        correctAnswer = "moral / etika",
        audioToSpeak = "道德",
        pictureOptions = listOf(
            PictureOption("u190_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s1_p1_opt1_1", "moral / etika", "", R.drawable.art_rel_care, true),
            PictureOption("u190_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u190_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奉献",
        targetPinyin = "fèngxiàn",
        targetTranslation = "mengabdi / berkorban tulus",
        correctAnswer = "mengabdi / berkorban tulus",
        audioToSpeak = "奉献",
        pictureOptions = listOf(
            PictureOption("u190_s1_p1_opt2_1", "mengabdi / berkorban tulus", "", R.drawable.art_rel_care, true),
            PictureOption("u190_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u190_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u190_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u190_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高尚",
        targetPinyin = "gāoshàng",
        targetTranslation = "mulia / luhur",
        correctAnswer = "mulia / luhur",
        audioToSpeak = "高尚",
        pictureOptions = listOf(
            PictureOption("u190_s1_p1_q3_pc1_opt4", "mulia / luhur", "", R.drawable.art_rel_care, true),
            PictureOption("u190_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u190_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u190_s1_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u190_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s1_p1_m3_1", "道德", "dàodé", "moral / etika"),
            MatchPairItem("u190_s1_p1_m3_2", "奉献", "fèngxiàn", "mengabdi / berkorban tulus"),
            MatchPairItem("u190_s1_p1_m3_3", "高尚", "gāoshàng", "mulia / luhur")
        )
    ),

    Exercise(
        id = "u190_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "moral / etika",
        sentenceWithBlank = "道德 (________)",
        targetHanzi = "道德",
        targetPinyin = "dàodé",
        correctAnswer = "daode",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "道德"
    ),

    Exercise(
        id = "u190_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengabdi / berkorban tulus",
        sentenceWithBlank = "奉献 (________)",
        targetHanzi = "奉献",
        targetPinyin = "fèngxiàn",
        correctAnswer = "fengxian",
        keyboardKeys = listOf("f", "e", "n", "g", "x", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "奉献"
    ),

    Exercise(
        id = "u190_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "诚实 守信 是 基本 的 社会 道德",
        targetPinyin = "Chéngshí shǒuxìn shì jīběn de shèhuì dàodé",
        targetTranslation = "Jujur dan menepati janji adalah moral sosial dasar.",
        correctAnswer = "Jujur dan menepati janji adalah moral sosial dasar.",
        audioToSpeak = "诚实守信是基本的社会道德",
        options = listOf(
            "Jujur dan menepati janji adalah moral sosial dasar.",
            "Rasa madu botol ini sangat murni.",
            "Pikirannya sangat polos tidak ada niat buruk.",
            "Senyuman anak-anak betapa polosnya."
        )
    ),

    Exercise(
        id = "u190_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 把 一生 都 奉献 给 了 教育",
        targetPinyin = "Lǎoshī bǎ yìshēng dōu fèngxiàn gěi le jiàoyù",
        targetTranslation = "Guru itu mengabdikan seluruh hidupnya untuk pendidikan.",
        correctAnswer = "Guru itu mengabdikan seluruh hidupnya untuk pendidikan.",
        illustrationRes = 0,
        audioToSpeak = "老师把一生都奉献给了教育",
        options = listOf(
            "Guru itu mengabdikan seluruh hidupnya untuk pendidikan.",
            "Senyuman anak-anak betapa polosnya.",
            "Persahabatan di antara mereka sangat tulus dan sederhana.",
            "Dia terhadap teman selalu sangat dermawan."
        )
    ),

    Exercise(
        id = "u190_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jujur dan menepati janji adalah moral sosial dasar.",
        targetHanzi = "诚实 守信 是 基本 的 社会 道德",
        targetPinyin = "Chéngshí shǒuxìn shì jīběn de shèhuì dàodé",
        wordChips = listOf("诚实:Chéngshí", "基本:jīběn", "道德:dàodé", "社会:shèhuì", "的:de", "是:shì", "守信:shǒuxìn"),
        correctAnswer = "诚实,守信,是,基本,的,社会,道德",
        illustrationRes = 0,
        audioToSpeak = "诚实守信是基本的社会道德"
    ),

    Exercise(
        id = "u190_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru itu mengabdikan seluruh hidupnya untuk pendidikan.",
        targetHanzi = "老师 把 一生 都 奉献 给 了 教育",
        targetPinyin = "Lǎoshī bǎ yìshēng dōu fèngxiàn gěi le jiàoyù",
        wordChips = listOf("把:bǎ", "都:dōu", "老师:Lǎoshī", "教育:jiàoyù", "奉献:fèngxiàn", "一生:yìshēng", "了:le", "给:gěi"),
        correctAnswer = "老师,把,一生,都,奉献,给,了,教育",
        audioToSpeak = "老师把一生都奉献给了教育"
    )
)

val bab190Stage1Part2Exercises = listOf(
    Exercise(
        id = "u190_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奉献",
        targetPinyin = "fèngxiàn",
        targetTranslation = "mengabdi / berkorban tulus",
        correctAnswer = "mengabdi / berkorban tulus",
        audioToSpeak = "奉献",
        pictureOptions = listOf(
            PictureOption("u190_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u190_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u190_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u190_s1_p2_opt1_1", "mengabdi / berkorban tulus", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u190_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高尚",
        targetPinyin = "gāoshàng",
        targetTranslation = "mulia / luhur",
        correctAnswer = "mulia / luhur",
        audioToSpeak = "高尚",
        pictureOptions = listOf(
            PictureOption("u190_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u190_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u190_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u190_s1_p2_opt2_1", "mulia / luhur", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u190_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道德",
        targetPinyin = "dàodé",
        targetTranslation = "moral / etika",
        correctAnswer = "moral / etika",
        audioToSpeak = "道德",
        pictureOptions = listOf(
            PictureOption("u190_s1_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s1_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u190_s1_p2_q3_pc1_opt4", "moral / etika", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u190_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s1_p2_m3_1", "道德", "dàodé", "moral / etika"),
            MatchPairItem("u190_s1_p2_m3_2", "奉献", "fèngxiàn", "mengabdi / berkorban tulus"),
            MatchPairItem("u190_s1_p2_m3_3", "高尚", "gāoshàng", "mulia / luhur")
        )
    ),

    Exercise(
        id = "u190_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengabdi / berkorban tulus",
        sentenceWithBlank = "奉献 (________)",
        targetHanzi = "奉献",
        targetPinyin = "fèngxiàn",
        correctAnswer = "fengxian",
        keyboardKeys = listOf("f", "e", "n", "g", "x", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "奉献"
    ),

    Exercise(
        id = "u190_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulia / luhur",
        sentenceWithBlank = "高尚 (________)",
        targetHanzi = "高尚",
        targetPinyin = "gāoshàng",
        correctAnswer = "gaoshang",
        keyboardKeys = listOf("g", "a", "o", "s", "h", "n", "e", "i", "u", "t", "l", "m"),
        audioToSpeak = "高尚"
    ),

    Exercise(
        id = "u190_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 品德 非常 高尚",
        targetPinyin = "Tā de pǐndé fēicháng gāoshàng",
        targetTranslation = "Budi pekertinya sangat mulia.",
        correctAnswer = "Budi pekertinya sangat mulia.",
        audioToSpeak = "他的品德非常高尚",
        options = listOf(
            "Budi pekertinya sangat mulia.",
            "Pikirannya sangat polos tidak ada niat buruk.",
            "Senyuman anak-anak betapa polosnya.",
            "Persahabatan di antara mereka sangat tulus dan sederhana."
        )
    ),

    Exercise(
        id = "u190_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 敬佩 那些 默默 奉献 的 人",
        targetPinyin = "Wǒmen jìngpèi nàxiē mòmò fèngxiàn de rén",
        targetTranslation = "Kami menghormati orang-orang yang mengabdi dalam diam.",
        correctAnswer = "Kami menghormati orang-orang yang mengabdi dalam diam.",
        illustrationRes = 0,
        audioToSpeak = "我们敬佩那些默默奉献的人",
        options = listOf(
            "Kami menghormati orang-orang yang mengabdi dalam diam.",
            "Persahabatan di antara mereka sangat tulus dan sederhana.",
            "Dia terhadap teman selalu sangat dermawan.",
            "Adik laki-laki sangat mengidolakan ilmuwan itu."
        )
    ),

    Exercise(
        id = "u190_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Budi pekertinya sangat mulia.",
        targetHanzi = "他 的 品德 非常 高尚",
        targetPinyin = "Tā de pǐndé fēicháng gāoshàng",
        wordChips = listOf("高尚:gāoshàng", "非常:fēicháng", "他:Tā", "的:de", "品德:pǐndé"),
        correctAnswer = "他,的,品德,非常,高尚",
        illustrationRes = 0,
        audioToSpeak = "他的品德非常高尚"
    ),

    Exercise(
        id = "u190_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menghormati orang-orang yang mengabdi dalam diam.",
        targetHanzi = "我们 敬佩 那些 默默 奉献 的 人",
        targetPinyin = "Wǒmen jìngpèi nàxiē mòmò fèngxiàn de rén",
        wordChips = listOf("奉献:fèngxiàn", "人:rén", "默默:mòmò", "的:de", "那些:nàxiē", "敬佩:jìngpèi", "我们:Wǒmen"),
        correctAnswer = "我们,敬佩,那些,默默,奉献,的,人",
        audioToSpeak = "我们敬佩那些默默奉献的人"
    )
)
