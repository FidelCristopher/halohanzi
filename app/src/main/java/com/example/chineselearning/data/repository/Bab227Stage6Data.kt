package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab227Stage6Part1Exercises = listOf(
    Exercise(
        id = "u227_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "抱歉这两个会议时间冲突了需要调整",
        targetPinyin = "Bàoqiàn zhè liǎng gè huìyì shíjiān chōngtū le xūyào tiáozhěng",
        targetTranslation = "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
        dialogueSpeakerText = "升级防火墙可以有效抵御网络攻击",
        dialogueSpeakerPinyin = "Shēngjí fánghuǒqiáng kěyǐ yǒuxiào dǐyù wǎngluò gōngjī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("冲突:chōngtū", "两:liǎng", "会议:huìyì", "需要:xūyào", "这:zhè", "调整:tiáozhěng", "时间:shíjiān", "抱歉:Bàoqiàn", "了:le", "个:gè"),
        correctAnswer = "抱歉,这,两,个,会议,时间,冲突,了,需要,调整",
        audioToSpeak = "抱歉这两个会议时间冲突了需要调整"
    ),
    Exercise(
        id = "u227_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "升级防火墙可以有效抵御网络攻击",
        targetPinyin = "Shēngjí fánghuǒqiáng kěyǐ yǒuxiào dǐyù wǎngluò gōngjī",
        targetTranslation = "Memperbarui firewall efektif menangkal serangan siber.",
        dialogueSpeakerText = "抱歉这两个会议时间冲突了需要调整",
        dialogueSpeakerPinyin = "Bàoqiàn zhè liǎng gè huìyì shíjiān chōngtū le xūyào tiáozhěng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("升级:Shēngjí", "网络:wǎngluò", "有效:yǒuxiào", "可以:kěyǐ", "抵御:dǐyù", "防火墙:fánghuǒqiáng", "攻击:gōngjī"),
        correctAnswer = "升级,防火墙,可以,有效,抵御,网络,攻击",
        audioToSpeak = "升级防火墙可以有效抵御网络攻击"
    ),
    Exercise(
        id = "u227_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "抱歉这两个会议时间冲突了需要调整",
        targetPinyin = "Bàoqiàn zhè liǎng gè huìyì shíjiān chōngtū le xūyào tiáozhěng",
        targetTranslation = "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
        sentenceWithBlank = "____ 这 两 个 会议 时间 冲突 了 需要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("抱歉:Bàoqiàn", "调整:tiáozhěng", "冲突:chōngtū", "两:liǎng"),
        correctAnswer = "抱歉,调整",
        audioToSpeak = "抱歉这两个会议时间冲突了需要调整"
    ),
    Exercise(
        id = "u227_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "升级防火墙可以有效抵御网络攻击",
        targetPinyin = "Shēngjí fánghuǒqiáng kěyǐ yǒuxiào dǐyù wǎngluò gōngjī",
        targetTranslation = "Memperbarui firewall efektif menangkal serangan siber.",
        sentenceWithBlank = "____ 防火墙 可以 有效 抵御 网络 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("升级:Shēngjí", "攻击:gōngjī", "网络:wǎngluò", "有效:yǒuxiào"),
        correctAnswer = "升级,攻击",
        audioToSpeak = "升级防火墙可以有效抵御网络攻击"
    ),
    Exercise(
        id = "u227_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲突",
        targetPinyin = "chōngtū",
        targetTranslation = "konflik / bentrok jadwal",
        correctAnswer = "konflik / bentrok jadwal",
        audioToSpeak = "冲突",
        pictureOptions = listOf(
            PictureOption("u227_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u227_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u227_s6_p1_opt1_1", "konflik / bentrok jadwal", "", R.drawable.art_mod_wrong, true),
            PictureOption("u227_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u227_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "攻击",
        targetPinyin = "gōngjī",
        targetTranslation = "menyerang / serangan siber",
        correctAnswer = "menyerang / serangan siber",
        audioToSpeak = "攻击",
        pictureOptions = listOf(
            PictureOption("u227_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u227_s6_p1_opt2_1", "menyerang / serangan siber", "", R.drawable.art_mod_wrong, true),
            PictureOption("u227_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u227_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u227_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当初",
        targetPinyin = "dāngchū",
        targetTranslation = "pada awalnya / dulu",
        correctAnswer = "pada awalnya / dulu",
        audioToSpeak = "当初",
        pictureOptions = listOf(
            PictureOption("u227_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u227_s6_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u227_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u227_s6_p1_q3_pc1_opt4", "pada awalnya / dulu", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u227_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s6_p1_m3_1", "冲突", "chōngtū", "konflik / bentrok jadwal"),
            MatchPairItem("u227_s6_p1_m3_2", "攻击", "gōngjī", "menyerang / serangan siber"),
            MatchPairItem("u227_s6_p1_m3_3", "当初", "dāngchū", "pada awalnya / dulu")
        )
    ),

    Exercise(
        id = "u227_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konflik / bentrok jadwal",
        sentenceWithBlank = "冲突 (________)",
        targetHanzi = "冲突",
        targetPinyin = "chōngtū",
        correctAnswer = "chongtu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "t", "u", "a", "e", "i", "s", "l"),
        audioToSpeak = "冲突"
    ),

    Exercise(
        id = "u227_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerang / serangan siber",
        sentenceWithBlank = "攻击 (________)",
        targetHanzi = "攻击",
        targetPinyin = "gōngjī",
        correctAnswer = "gongji",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "攻击"
    ),

    Exercise(
        id = "u227_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "抱歉 这 两 个 会议 时间 冲突 了 需要 调整",
        targetPinyin = "Bàoqiàn zhè liǎng gè huìyì shíjiān chōngtū le xūyào tiáozhěng",
        targetTranslation = "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
        correctAnswer = "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
        audioToSpeak = "抱歉这两个会议时间冲突了需要调整",
        options = listOf(
            "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
            "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
            "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.",
            "Dia sejak kecil suka membaca novel fiksi ilmiah klasik."
        )
    ),

    Exercise(
        id = "u227_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "升级 防火墙 可以 有效 抵御 网络 攻击",
        targetPinyin = "Shēngjí fánghuǒqiáng kěyǐ yǒuxiào dǐyù wǎngluò gōngjī",
        targetTranslation = "Memperbarui firewall efektif menangkal serangan siber.",
        correctAnswer = "Memperbarui firewall efektif menangkal serangan siber.",
        illustrationRes = 0,
        audioToSpeak = "升级防火墙可以有效抵御网络攻击",
        options = listOf(
            "Memperbarui firewall efektif menangkal serangan siber.",
            "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
            "Untung dulu mendengar saranmu memilih jurusan ini.",
            "Komunikasi tenang bisa menghindari banyak konflik tak perlu."
        )
    ),

    Exercise(
        id = "u227_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
        targetHanzi = "抱歉 这 两 个 会议 时间 冲突 了 需要 调整",
        targetPinyin = "Bàoqiàn zhè liǎng gè huìyì shíjiān chōngtū le xūyào tiáozhěng",
        wordChips = listOf("冲突:chōngtū", "两:liǎng", "会议:huìyì", "需要:xūyào", "这:zhè", "调整:tiáozhěng", "时间:shíjiān", "抱歉:Bàoqiàn", "了:le", "个:gè"),
        correctAnswer = "抱歉,这,两,个,会议,时间,冲突,了,需要,调整",
        illustrationRes = 0,
        audioToSpeak = "抱歉这两个会议时间冲突了需要调整"
    ),

    Exercise(
        id = "u227_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memperbarui firewall efektif menangkal serangan siber.",
        targetHanzi = "升级 防火墙 可以 有效 抵御 网络 攻击",
        targetPinyin = "Shēngjí fánghuǒqiáng kěyǐ yǒuxiào dǐyù wǎngluò gōngjī",
        wordChips = listOf("升级:Shēngjí", "网络:wǎngluò", "有效:yǒuxiào", "可以:kěyǐ", "抵御:dǐyù", "防火墙:fánghuǒqiáng", "攻击:gōngjī"),
        correctAnswer = "升级,防火墙,可以,有效,抵御,网络,攻击",
        audioToSpeak = "升级防火墙可以有效抵御网络攻击"
    )
)

val bab227Stage6Part2Exercises = listOf(
    Exercise(
        id = "u227_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "攻击",
        targetPinyin = "gōngjī",
        targetTranslation = "menyerang / serangan siber",
        correctAnswer = "menyerang / serangan siber",
        audioToSpeak = "攻击",
        pictureOptions = listOf(
            PictureOption("u227_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u227_s6_p2_opt1_1", "menyerang / serangan siber", "", R.drawable.art_mod_wrong, true),
            PictureOption("u227_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u227_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u227_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当初",
        targetPinyin = "dāngchū",
        targetTranslation = "pada awalnya / dulu",
        correctAnswer = "pada awalnya / dulu",
        audioToSpeak = "当初",
        pictureOptions = listOf(
            PictureOption("u227_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u227_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u227_s6_p2_opt2_1", "pada awalnya / dulu", "", R.drawable.art_pos_front, true),
            PictureOption("u227_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u227_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲突",
        targetPinyin = "chōngtū",
        targetTranslation = "konflik / bentrok jadwal",
        correctAnswer = "konflik / bentrok jadwal",
        audioToSpeak = "冲突",
        pictureOptions = listOf(
            PictureOption("u227_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u227_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u227_s6_p2_q3_pc1_opt4", "konflik / bentrok jadwal", "", R.drawable.art_mod_wrong, true),
            PictureOption("u227_s6_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u227_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s6_p2_m3_1", "冲突", "chōngtū", "konflik / bentrok jadwal"),
            MatchPairItem("u227_s6_p2_m3_2", "攻击", "gōngjī", "menyerang / serangan siber"),
            MatchPairItem("u227_s6_p2_m3_3", "当初", "dāngchū", "pada awalnya / dulu")
        )
    ),

    Exercise(
        id = "u227_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerang / serangan siber",
        sentenceWithBlank = "攻击 (________)",
        targetHanzi = "攻击",
        targetPinyin = "gōngjī",
        correctAnswer = "gongji",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "攻击"
    ),

    Exercise(
        id = "u227_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada awalnya / dulu",
        sentenceWithBlank = "当初 (________)",
        targetHanzi = "当初",
        targetPinyin = "dāngchū",
        correctAnswer = "dangchu",
        keyboardKeys = listOf("d", "a", "n", "g", "c", "h", "u", "e", "i", "o", "s", "t"),
        audioToSpeak = "当初"
    ),

    Exercise(
        id = "u227_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "幸好 当初 听 了 你 的 建议 选 了 这个 专业",
        targetPinyin = "Xìnghǎo dāngchū tīng le nǐ de jiànyì xuǎn le zhège zhuānyè",
        targetTranslation = "Untung dulu mendengar saranmu memilih jurusan ini.",
        correctAnswer = "Untung dulu mendengar saranmu memilih jurusan ini.",
        audioToSpeak = "幸好当初听了你的建议选了这个专业",
        options = listOf(
            "Untung dulu mendengar saranmu memilih jurusan ini.",
            "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.",
            "Dia sejak kecil suka membaca novel fiksi ilmiah klasik.",
            "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?"
        )
    ),

    Exercise(
        id = "u227_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冷静 沟通 能 避免 许多 不 必要 的 冲突",
        targetPinyin = "Lěngjìng gōutōng néng bìmiǎn xǔduō bú bìyào de chōngtū",
        targetTranslation = "Komunikasi tenang bisa menghindari banyak konflik tak perlu.",
        correctAnswer = "Komunikasi tenang bisa menghindari banyak konflik tak perlu.",
        illustrationRes = 0,
        audioToSpeak = "冷静沟通能避免许多不必要的冲突",
        options = listOf(
            "Komunikasi tenang bisa menghindari banyak konflik tak perlu.",
            "Memperbarui firewall efektif menangkal serangan siber.",
            "Untung dulu mendengar saranmu memilih jurusan ini.",
            "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek."
        )
    ),

    Exercise(
        id = "u227_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untung dulu mendengar saranmu memilih jurusan ini.",
        targetHanzi = "幸好 当初 听 了 你 的 建议 选 了 这个 专业",
        targetPinyin = "Xìnghǎo dāngchū tīng le nǐ de jiànyì xuǎn le zhège zhuānyè",
        wordChips = listOf("建议:jiànyì", "当初:dāngchū", "选:xuǎn", "幸好:Xìnghǎo", "专业:zhuānyè", "这个:zhège", "你:nǐ", "听:tīng", "了:le", "了:le", "的:de"),
        correctAnswer = "幸好,当初,听,了,你,的,建议,选,了,这个,专业",
        illustrationRes = 0,
        audioToSpeak = "幸好当初听了你的建议选了这个专业"
    ),

    Exercise(
        id = "u227_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunikasi tenang bisa menghindari banyak konflik tak perlu.",
        targetHanzi = "冷静 沟通 能 避免 许多 不 必要 的 冲突",
        targetPinyin = "Lěngjìng gōutōng néng bìmiǎn xǔduō bú bìyào de chōngtū",
        wordChips = listOf("不:bú", "必要:bìyào", "避免:bìmiǎn", "冷静:Lěngjìng", "许多:xǔduō", "沟通:gōutōng", "冲突:chōngtū", "能:néng", "的:de"),
        correctAnswer = "冷静,沟通,能,避免,许多,不,必要,的,冲突",
        audioToSpeak = "冷静沟通能避免许多不必要的冲突"
    )
)
