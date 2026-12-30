package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage2Part1Exercises = listOf(
    Exercise(
        id = "u219_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老旧的设备已经逐步被新技术淘汰",
        targetPinyin = "Lǎojiù de shèbèi yǐjīng zhúbù bèi xīn jìshù táotài",
        targetTranslation = "Peralatan usang bertahap tersingkir oleh teknologi baru.",
        dialogueSpeakerText = "我们公司实行弹性上下班时间制度",
        dialogueSpeakerPinyin = "Wǒmen gōngsī shíxíng tánxìng shàngxiàbān shíjiān zhìdù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("淘汰:táotài", "被:bèi", "新:xīn", "的:de", "老旧:Lǎojiù", "技术:jìshù", "逐步:zhúbù", "设备:shèbèi", "已经:yǐjīng"),
        correctAnswer = "老旧,的,设备,已经,逐步,被,新,技术,淘汰",
        audioToSpeak = "老旧的设备已经逐步被新技术淘汰"
    ),
    Exercise(
        id = "u219_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们公司实行弹性上下班时间制度",
        targetPinyin = "Wǒmen gōngsī shíxíng tánxìng shàngxiàbān shíjiān zhìdù",
        targetTranslation = "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
        dialogueSpeakerText = "老旧的设备已经逐步被新技术淘汰",
        dialogueSpeakerPinyin = "Lǎojiù de shèbèi yǐjīng zhúbù bèi xīn jìshù táotài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("实行:shíxíng", "弹性:tánxìng", "公司:gōngsī", "我们:Wǒmen", "制度:zhìdù", "时间:shíjiān", "上下班:shàngxiàbān"),
        correctAnswer = "我们,公司,实行,弹性,上下班,时间,制度",
        audioToSpeak = "我们公司实行弹性上下班时间制度"
    ),
    Exercise(
        id = "u219_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老旧的设备已经逐步被新技术淘汰",
        targetPinyin = "Lǎojiù de shèbèi yǐjīng zhúbù bèi xīn jìshù táotài",
        targetTranslation = "Peralatan usang bertahap tersingkir oleh teknologi baru.",
        sentenceWithBlank = "____ 的 设备 已经 逐步 被 新 技术 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老旧:Lǎojiù", "淘汰:táotài", "被:bèi", "新:xīn"),
        correctAnswer = "老旧,淘汰",
        audioToSpeak = "老旧的设备已经逐步被新技术淘汰"
    ),
    Exercise(
        id = "u219_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们公司实行弹性上下班时间制度",
        targetPinyin = "Wǒmen gōngsī shíxíng tánxìng shàngxiàbān shíjiān zhìdù",
        targetTranslation = "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
        sentenceWithBlank = "____ 公司 实行 弹性 上下班 时间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "制度:zhìdù", "实行:shíxíng", "弹性:tánxìng"),
        correctAnswer = "我们,制度",
        audioToSpeak = "我们公司实行弹性上下班时间制度"
    ),
    Exercise(
        id = "u219_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淘汰",
        targetPinyin = "táotài",
        targetTranslation = "tersingkir / tereliminasi",
        correctAnswer = "tersingkir / tereliminasi",
        audioToSpeak = "淘汰",
        pictureOptions = listOf(
            PictureOption("u219_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u219_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u219_s2_p1_opt1_1", "tersingkir / tereliminasi", "", R.drawable.art_mod_wrong, true),
            PictureOption("u219_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u219_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弹性",
        targetPinyin = "tánxìng",
        targetTranslation = "elastis / fleksibel",
        correctAnswer = "elastis / fleksibel",
        audioToSpeak = "弹性",
        pictureOptions = listOf(
            PictureOption("u219_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u219_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u219_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u219_s2_p1_opt2_1", "elastis / fleksibel", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u219_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动态",
        targetPinyin = "dòngtài",
        targetTranslation = "dinamis",
        correctAnswer = "dinamis",
        audioToSpeak = "动态",
        pictureOptions = listOf(
            PictureOption("u219_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u219_s2_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s2_p1_q3_pc1_opt4", "dinamis", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u219_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s2_p1_m3_1", "淘汰", "táotài", "tersingkir / tereliminasi"),
            MatchPairItem("u219_s2_p1_m3_2", "弹性", "tánxìng", "elastis / fleksibel"),
            MatchPairItem("u219_s2_p1_m3_3", "动态", "dòngtài", "dinamis")
        )
    ),

    Exercise(
        id = "u219_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersingkir / tereliminasi",
        sentenceWithBlank = "淘汰 (________)",
        targetHanzi = "淘汰",
        targetPinyin = "táotài",
        correctAnswer = "taotai",
        keyboardKeys = listOf("t", "a", "o", "i", "e", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "淘汰"
    ),

    Exercise(
        id = "u219_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "elastis / fleksibel",
        sentenceWithBlank = "弹性 (________)",
        targetHanzi = "弹性",
        targetPinyin = "tánxìng",
        correctAnswer = "tanxing",
        keyboardKeys = listOf("t", "a", "n", "x", "i", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "弹性"
    ),

    Exercise(
        id = "u219_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老旧 的 设备 已经 逐步 被 新 技术 淘汰",
        targetPinyin = "Lǎojiù de shèbèi yǐjīng zhúbù bèi xīn jìshù táotài",
        targetTranslation = "Peralatan usang bertahap tersingkir oleh teknologi baru.",
        correctAnswer = "Peralatan usang bertahap tersingkir oleh teknologi baru.",
        audioToSpeak = "老旧的设备已经逐步被新技术淘汰",
        options = listOf(
            "Peralatan usang bertahap tersingkir oleh teknologi baru.",
            "Saya sering melihat kabar terbaru teman di media sosial.",
            "Sol sepatu lari ini sangat elastis.",
            "Rajin menabur benih di musim semi agar memanen di musim gugur."
        )
    ),

    Exercise(
        id = "u219_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 公司 实行 弹性 上下班 时间 制度",
        targetPinyin = "Wǒmen gōngsī shíxíng tánxìng shàngxiàbān shíjiān zhìdù",
        targetTranslation = "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
        correctAnswer = "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
        illustrationRes = 0,
        audioToSpeak = "我们公司实行弹性上下班时间制度",
        options = listOf(
            "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
            "Sekarang banyak desa sudah memakai mesin membantu bertani.",
            "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
            "Memancing selain merilekskan hati juga melatih kesabaran."
        )
    ),

    Exercise(
        id = "u219_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peralatan usang bertahap tersingkir oleh teknologi baru.",
        targetHanzi = "老旧 的 设备 已经 逐步 被 新 技术 淘汰",
        targetPinyin = "Lǎojiù de shèbèi yǐjīng zhúbù bèi xīn jìshù táotài",
        wordChips = listOf("淘汰:táotài", "被:bèi", "新:xīn", "的:de", "老旧:Lǎojiù", "技术:jìshù", "逐步:zhúbù", "设备:shèbèi", "已经:yǐjīng"),
        correctAnswer = "老旧,的,设备,已经,逐步,被,新,技术,淘汰",
        illustrationRes = 0,
        audioToSpeak = "老旧的设备已经逐步被新技术淘汰"
    ),

    Exercise(
        id = "u219_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
        targetHanzi = "我们 公司 实行 弹性 上下班 时间 制度",
        targetPinyin = "Wǒmen gōngsī shíxíng tánxìng shàngxiàbān shíjiān zhìdù",
        wordChips = listOf("实行:shíxíng", "弹性:tánxìng", "公司:gōngsī", "我们:Wǒmen", "制度:zhìdù", "时间:shíjiān", "上下班:shàngxiàbān"),
        correctAnswer = "我们,公司,实行,弹性,上下班,时间,制度",
        audioToSpeak = "我们公司实行弹性上下班时间制度"
    )
)

val bab219Stage2Part2Exercises = listOf(
    Exercise(
        id = "u219_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弹性",
        targetPinyin = "tánxìng",
        targetTranslation = "elastis / fleksibel",
        correctAnswer = "elastis / fleksibel",
        audioToSpeak = "弹性",
        pictureOptions = listOf(
            PictureOption("u219_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u219_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u219_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u219_s2_p2_opt1_1", "elastis / fleksibel", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u219_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动态",
        targetPinyin = "dòngtài",
        targetTranslation = "dinamis",
        correctAnswer = "dinamis",
        audioToSpeak = "动态",
        pictureOptions = listOf(
            PictureOption("u219_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u219_s2_p2_opt2_1", "dinamis", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u219_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淘汰",
        targetPinyin = "táotài",
        targetTranslation = "tersingkir / tereliminasi",
        correctAnswer = "tersingkir / tereliminasi",
        audioToSpeak = "淘汰",
        pictureOptions = listOf(
            PictureOption("u219_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u219_s2_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u219_s2_p2_q3_pc1_opt3", "tersingkir / tereliminasi", "", R.drawable.art_mod_wrong, true),
            PictureOption("u219_s2_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u219_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s2_p2_m3_1", "淘汰", "táotài", "tersingkir / tereliminasi"),
            MatchPairItem("u219_s2_p2_m3_2", "弹性", "tánxìng", "elastis / fleksibel"),
            MatchPairItem("u219_s2_p2_m3_3", "动态", "dòngtài", "dinamis")
        )
    ),

    Exercise(
        id = "u219_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "elastis / fleksibel",
        sentenceWithBlank = "弹性 (________)",
        targetHanzi = "弹性",
        targetPinyin = "tánxìng",
        correctAnswer = "tanxing",
        keyboardKeys = listOf("t", "a", "n", "x", "i", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "弹性"
    ),

    Exercise(
        id = "u219_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dinamis",
        sentenceWithBlank = "动态 (________)",
        targetHanzi = "动态",
        targetPinyin = "dòngtài",
        correctAnswer = "dongtai",
        keyboardKeys = listOf("d", "o", "n", "g", "t", "a", "i", "e", "u", "h", "s", "l"),
        audioToSpeak = "动态"
    ),

    Exercise(
        id = "u219_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 经常 在 朋友圈 看 朋友 们 的 生活 动态",
        targetPinyin = "Wǒ jīngcháng zài péngyouquān kàn péngyou men de shēnghuó dòngtài",
        targetTranslation = "Saya sering melihat kabar terbaru teman di media sosial.",
        correctAnswer = "Saya sering melihat kabar terbaru teman di media sosial.",
        audioToSpeak = "我经常在朋友圈看朋友们的生活动态",
        options = listOf(
            "Saya sering melihat kabar terbaru teman di media sosial.",
            "Sol sepatu lari ini sangat elastis.",
            "Rajin menabur benih di musim semi agar memanen di musim gugur.",
            "Sekarang banyak desa sudah memakai mesin membantu bertani."
        )
    ),

    Exercise(
        id = "u219_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 双 跑鞋 的 鞋底 很 有 弹性",
        targetPinyin = "Zhè shuāng pǎoxié de xiédǐ hěn yǒu tánxìng",
        targetTranslation = "Sol sepatu lari ini sangat elastis.",
        correctAnswer = "Sol sepatu lari ini sangat elastis.",
        illustrationRes = 0,
        audioToSpeak = "这双跑鞋的鞋底很有弹性",
        options = listOf(
            "Sol sepatu lari ini sangat elastis.",
            "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
            "Memancing selain merilekskan hati juga melatih kesabaran.",
            "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu."
        )
    ),

    Exercise(
        id = "u219_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sering melihat kabar terbaru teman di media sosial.",
        targetHanzi = "我 经常 在 朋友圈 看 朋友 们 的 生活 动态",
        targetPinyin = "Wǒ jīngcháng zài péngyouquān kàn péngyou men de shēnghuó dòngtài",
        wordChips = listOf("看:kàn", "在:zài", "我:Wǒ", "生活:shēnghuó", "动态:dòngtài", "朋友圈:péngyouquān", "们:men", "朋友:péngyou", "的:de", "经常:jīngcháng"),
        correctAnswer = "我,经常,在,朋友圈,看,朋友,们,的,生活,动态",
        illustrationRes = 0,
        audioToSpeak = "我经常在朋友圈看朋友们的生活动态"
    ),

    Exercise(
        id = "u219_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sol sepatu lari ini sangat elastis.",
        targetHanzi = "这 双 跑鞋 的 鞋底 很 有 弹性",
        targetPinyin = "Zhè shuāng pǎoxié de xiédǐ hěn yǒu tánxìng",
        wordChips = listOf("的:de", "跑鞋:pǎoxié", "很:hěn", "弹性:tánxìng", "鞋底:xiédǐ", "有:yǒu", "这:Zhè", "双:shuāng"),
        correctAnswer = "这,双,跑鞋,的,鞋底,很,有,弹性",
        audioToSpeak = "这双跑鞋的鞋底很有弹性"
    )
)
