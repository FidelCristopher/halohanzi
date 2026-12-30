package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab209Stage3Part1Exercises = listOf(
    Exercise(
        id = "u209_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机内存满了需要清理一下缓存",
        targetPinyin = "Shǒujī nèicún mǎn le xūyào qīnglǐ yíxià huǎncún",
        targetTranslation = "Memori ponsel penuh, perlu membersihkan cache dulu.",
        dialogueSpeakerText = "他从口袋里掏出一把钥匙",
        dialogueSpeakerPinyin = "Tā cóng kǒudài lǐ tāo chū yì bǎ yàoshi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("清理:qīnglǐ", "需要:xūyào", "了:le", "缓存:huǎncún", "一下:yíxià", "手机:Shǒujī", "满:mǎn", "内存:nèicún"),
        correctAnswer = "手机,内存,满,了,需要,清理,一下,缓存",
        audioToSpeak = "手机内存满了需要清理一下缓存"
    ),
    Exercise(
        id = "u209_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他从口袋里掏出一把钥匙",
        targetPinyin = "Tā cóng kǒudài lǐ tāo chū yì bǎ yàoshi",
        targetTranslation = "Dia merogoh seikat kunci dari dalam saku.",
        dialogueSpeakerText = "手机内存满了需要清理一下缓存",
        dialogueSpeakerPinyin = "Shǒujī nèicún mǎn le xūyào qīnglǐ yíxià huǎncún",
        dialogueBlankIsFirst = false,
        wordChips = listOf("从:cóng", "他:Tā", "掏:tāo", "钥匙:yàoshi", "出:chū", "里:lǐ", "一:yì", "把:bǎ", "口袋:kǒudài"),
        correctAnswer = "他,从,口袋,里,掏,出,一,把,钥匙",
        audioToSpeak = "他从口袋里掏出一把钥匙"
    ),
    Exercise(
        id = "u209_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机内存满了需要清理一下缓存",
        targetPinyin = "Shǒujī nèicún mǎn le xūyào qīnglǐ yíxià huǎncún",
        targetTranslation = "Memori ponsel penuh, perlu membersihkan cache dulu.",
        sentenceWithBlank = "____ 内存 满 了 需要 清理 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "缓存:huǎncún", "清理:qīnglǐ", "需要:xūyào"),
        correctAnswer = "手机,缓存",
        audioToSpeak = "手机内存满了需要清理一下缓存"
    ),
    Exercise(
        id = "u209_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他从口袋里掏出一把钥匙",
        targetPinyin = "Tā cóng kǒudài lǐ tāo chū yì bǎ yàoshi",
        targetTranslation = "Dia merogoh seikat kunci dari dalam saku.",
        sentenceWithBlank = "____ 从 口袋 里 掏 出 一 把 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "钥匙:yàoshi", "从:cóng", "掏:tāo"),
        correctAnswer = "他,钥匙",
        audioToSpeak = "他从口袋里掏出一把钥匙"
    ),
    Exercise(
        id = "u209_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清理",
        targetPinyin = "qīnglǐ",
        targetTranslation = "membersihkan / membereskan",
        correctAnswer = "membersihkan / membereskan",
        audioToSpeak = "清理",
        pictureOptions = listOf(
            PictureOption("u209_s3_p1_opt1_1", "membersihkan / membereskan", "", R.drawable.art_clean_bath, true),
            PictureOption("u209_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u209_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u209_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u209_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掏",
        targetPinyin = "tāo",
        targetTranslation = "merogoh",
        correctAnswer = "merogoh",
        audioToSpeak = "掏",
        pictureOptions = listOf(
            PictureOption("u209_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u209_s3_p1_opt2_1", "merogoh", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u209_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u209_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u209_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招手",
        targetPinyin = "zhāoshǒu",
        targetTranslation = "melambaikan tangan",
        correctAnswer = "melambaikan tangan",
        audioToSpeak = "招手",
        pictureOptions = listOf(
            PictureOption("u209_s3_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s3_p1_q3_pc1_opt4", "melambaikan tangan", "", R.drawable.art_edu_school, true),
            PictureOption("u209_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u209_s3_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u209_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s3_p1_m3_1", "清理", "qīnglǐ", "membersihkan / membereskan"),
            MatchPairItem("u209_s3_p1_m3_2", "掏", "tāo", "merogoh"),
            MatchPairItem("u209_s3_p1_m3_3", "招手", "zhāoshǒu", "melambaikan tangan")
        )
    ),

    Exercise(
        id = "u209_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membersihkan / membereskan",
        sentenceWithBlank = "清理 (________)",
        targetHanzi = "清理",
        targetPinyin = "qīnglǐ",
        correctAnswer = "qingli",
        keyboardKeys = listOf("q", "i", "n", "g", "l", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "清理"
    ),

    Exercise(
        id = "u209_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merogoh",
        sentenceWithBlank = "掏 (________)",
        targetHanzi = "掏",
        targetPinyin = "tāo",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "掏"
    ),

    Exercise(
        id = "u209_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 内存 满 了 需要 清理 一下 缓存",
        targetPinyin = "Shǒujī nèicún mǎn le xūyào qīnglǐ yíxià huǎncún",
        targetTranslation = "Memori ponsel penuh, perlu membersihkan cache dulu.",
        correctAnswer = "Memori ponsel penuh, perlu membersihkan cache dulu.",
        audioToSpeak = "手机内存满了需要清理一下缓存",
        options = listOf(
            "Memori ponsel penuh, perlu membersihkan cache dulu.",
            "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
            "Dia merogoh seikat kunci dari dalam saku.",
            "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum."
        )
    ),

    Exercise(
        id = "u209_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 从 口袋 里 掏 出 一 把 钥匙",
        targetPinyin = "Tā cóng kǒudài lǐ tāo chū yì bǎ yàoshi",
        targetTranslation = "Dia merogoh seikat kunci dari dalam saku.",
        correctAnswer = "Dia merogoh seikat kunci dari dalam saku.",
        illustrationRes = 0,
        audioToSpeak = "他从口袋里掏出一把钥匙",
        options = listOf(
            "Dia merogoh seikat kunci dari dalam saku.",
            "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
            "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
            "Dia berusaha mencairkan kecanggungan dengan cara humoris."
        )
    ),

    Exercise(
        id = "u209_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memori ponsel penuh, perlu membersihkan cache dulu.",
        targetHanzi = "手机 内存 满 了 需要 清理 一下 缓存",
        targetPinyin = "Shǒujī nèicún mǎn le xūyào qīnglǐ yíxià huǎncún",
        wordChips = listOf("清理:qīnglǐ", "需要:xūyào", "了:le", "缓存:huǎncún", "一下:yíxià", "手机:Shǒujī", "满:mǎn", "内存:nèicún"),
        correctAnswer = "手机,内存,满,了,需要,清理,一下,缓存",
        illustrationRes = 0,
        audioToSpeak = "手机内存满了需要清理一下缓存"
    ),

    Exercise(
        id = "u209_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia merogoh seikat kunci dari dalam saku.",
        targetHanzi = "他 从 口袋 里 掏 出 一 把 钥匙",
        targetPinyin = "Tā cóng kǒudài lǐ tāo chū yì bǎ yàoshi",
        wordChips = listOf("从:cóng", "他:Tā", "掏:tāo", "钥匙:yàoshi", "出:chū", "里:lǐ", "一:yì", "把:bǎ", "口袋:kǒudài"),
        correctAnswer = "他,从,口袋,里,掏,出,一,把,钥匙",
        audioToSpeak = "他从口袋里掏出一把钥匙"
    )
)

val bab209Stage3Part2Exercises = listOf(
    Exercise(
        id = "u209_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掏",
        targetPinyin = "tāo",
        targetTranslation = "merogoh",
        correctAnswer = "merogoh",
        audioToSpeak = "掏",
        pictureOptions = listOf(
            PictureOption("u209_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u209_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u209_s3_p2_opt1_1", "merogoh", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u209_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u209_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招手",
        targetPinyin = "zhāoshǒu",
        targetTranslation = "melambaikan tangan",
        correctAnswer = "melambaikan tangan",
        audioToSpeak = "招手",
        pictureOptions = listOf(
            PictureOption("u209_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u209_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u209_s3_p2_opt2_1", "melambaikan tangan", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u209_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清理",
        targetPinyin = "qīnglǐ",
        targetTranslation = "membersihkan / membereskan",
        correctAnswer = "membersihkan / membereskan",
        audioToSpeak = "清理",
        pictureOptions = listOf(
            PictureOption("u209_s3_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u209_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u209_s3_p2_q3_pc1_opt3", "membersihkan / membereskan", "", R.drawable.art_clean_bath, true),
            PictureOption("u209_s3_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u209_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s3_p2_m3_1", "清理", "qīnglǐ", "membersihkan / membereskan"),
            MatchPairItem("u209_s3_p2_m3_2", "掏", "tāo", "merogoh"),
            MatchPairItem("u209_s3_p2_m3_3", "招手", "zhāoshǒu", "melambaikan tangan")
        )
    ),

    Exercise(
        id = "u209_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merogoh",
        sentenceWithBlank = "掏 (________)",
        targetHanzi = "掏",
        targetPinyin = "tāo",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "掏"
    ),

    Exercise(
        id = "u209_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melambaikan tangan",
        sentenceWithBlank = "招手 (________)",
        targetHanzi = "招手",
        targetPinyin = "zhāoshǒu",
        correctAnswer = "zhaoshou",
        keyboardKeys = listOf("z", "h", "a", "o", "s", "u", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "招手"
    ),

    Exercise(
        id = "u209_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看到 朋友 走 过来 我 立刻 笑着 招手",
        targetPinyin = "Kàndào péngyou zǒu guòlái wǒ lìkè xiàozhe zhāoshǒu",
        targetTranslation = "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
        correctAnswer = "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
        audioToSpeak = "看到朋友走过来我立刻笑着招手",
        options = listOf(
            "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
            "Memori ponsel penuh, perlu membersihkan cache dulu.",
            "Dia merogoh seikat kunci dari dalam saku.",
            "Akhir pekan ayo kita bersihkan balkon sampai tuntas."
        )
    ),

    Exercise(
        id = "u209_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我们 一起 把 阳台 彻底 清理 干净",
        targetPinyin = "Zhōumò wǒmen yìqǐ bǎ yángtái chèdǐ qīnglǐ gānjìng",
        targetTranslation = "Akhir pekan ayo kita bersihkan balkon sampai tuntas.",
        correctAnswer = "Akhir pekan ayo kita bersihkan balkon sampai tuntas.",
        illustrationRes = 0,
        audioToSpeak = "周末我们一起把阳台彻底清理干净",
        options = listOf(
            "Akhir pekan ayo kita bersihkan balkon sampai tuntas.",
            "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
            "Dia berusaha mencairkan kecanggungan dengan cara humoris.",
            "Tolong segera berikan jawaban yang jelas kepada klien."
        )
    ),

    Exercise(
        id = "u209_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
        targetHanzi = "看到 朋友 走 过来 我 立刻 笑着 招手",
        targetPinyin = "Kàndào péngyou zǒu guòlái wǒ lìkè xiàozhe zhāoshǒu",
        wordChips = listOf("看到:Kàndào", "招手:zhāoshǒu", "走:zǒu", "朋友:péngyou", "我:wǒ", "立刻:lìkè", "过来:guòlái", "笑着:xiàozhe"),
        correctAnswer = "看到,朋友,走,过来,我,立刻,笑着,招手",
        illustrationRes = 0,
        audioToSpeak = "看到朋友走过来我立刻笑着招手"
    ),

    Exercise(
        id = "u209_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ayo kita bersihkan balkon sampai tuntas.",
        targetHanzi = "周末 我们 一起 把 阳台 彻底 清理 干净",
        targetPinyin = "Zhōumò wǒmen yìqǐ bǎ yángtái chèdǐ qīnglǐ gānjìng",
        wordChips = listOf("清理:qīnglǐ", "把:bǎ", "我们:wǒmen", "阳台:yángtái", "干净:gānjìng", "一起:yìqǐ", "彻底:chèdǐ", "周末:Zhōumò"),
        correctAnswer = "周末,我们,一起,把,阳台,彻底,清理,干净",
        audioToSpeak = "周末我们一起把阳台彻底清理干净"
    )
)
