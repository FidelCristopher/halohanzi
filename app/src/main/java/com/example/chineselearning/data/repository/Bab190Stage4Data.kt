package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab190Stage4Part1Exercises = listOf(
    Exercise(
        id = "u190_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她小心擦拭着心爱的吉他",
        targetPinyin = "Tā xiǎoxīn cāshì zhe xīn’ài de jítā",
        targetTranslation = "Dia dengan hati-hati mengelap gitar kesayangannya.",
        dialogueSpeakerText = "我一眼就看中了这件外套",
        dialogueSpeakerPinyin = "Wǒ yì yǎn jiù kànzhòng le zhè jiàn wàitào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("心爱:xīn’ài", "她:Tā", "的:de", "着:zhe", "擦拭:cāshì", "吉他:jítā", "小心:xiǎoxīn"),
        correctAnswer = "她,小心,擦拭,着,心爱,的,吉他",
        audioToSpeak = "她小心擦拭着心爱的吉他"
    ),
    Exercise(
        id = "u190_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我一眼就看中了这件外套",
        targetPinyin = "Wǒ yì yǎn jiù kànzhòng le zhè jiàn wàitào",
        targetTranslation = "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
        dialogueSpeakerText = "她小心擦拭着心爱的吉他",
        dialogueSpeakerPinyin = "Tā xiǎoxīn cāshì zhe xīn’ài de jítā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:zhè", "外套:wàitào", "就:jiù", "看中:kànzhòng", "眼:yǎn", "一:yì", "我:Wǒ", "件:jiàn", "了:le"),
        correctAnswer = "我,一,眼,就,看中,了,这,件,外套",
        audioToSpeak = "我一眼就看中了这件外套"
    ),
    Exercise(
        id = "u190_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她小心擦拭着心爱的吉他",
        targetPinyin = "Tā xiǎoxīn cāshì zhe xīn’ài de jítā",
        targetTranslation = "Dia dengan hati-hati mengelap gitar kesayangannya.",
        sentenceWithBlank = "____ 小心 擦拭 着 心爱 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "吉他:jítā", "心爱:xīn’ài", "的:de"),
        correctAnswer = "她,吉他",
        audioToSpeak = "她小心擦拭着心爱的吉他"
    ),
    Exercise(
        id = "u190_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我一眼就看中了这件外套",
        targetPinyin = "Wǒ yì yǎn jiù kànzhòng le zhè jiàn wàitào",
        targetTranslation = "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
        sentenceWithBlank = "____ 一 眼 就 看中 了 这 件 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "外套:wàitào", "这:zhè", "就:jiù"),
        correctAnswer = "我,外套",
        audioToSpeak = "我一眼就看中了这件外套"
    ),
    Exercise(
        id = "u190_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心爱",
        targetPinyin = "xīn’ài",
        targetTranslation = "kesayangan / tercinta",
        correctAnswer = "kesayangan / tercinta",
        audioToSpeak = "心爱",
        pictureOptions = listOf(
            PictureOption("u190_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u190_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u190_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u190_s4_p1_opt1_1", "kesayangan / tercinta", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u190_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看中",
        targetPinyin = "kànzhòng",
        targetTranslation = "terpikat",
        correctAnswer = "terpikat",
        audioToSpeak = "看中",
        pictureOptions = listOf(
            PictureOption("u190_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u190_s4_p1_opt2_1", "terpikat", "", R.drawable.art_pos_right, true),
            PictureOption("u190_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u190_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u190_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼看",
        targetPinyin = "yǎnkàn",
        targetTranslation = "sebentar lagi",
        correctAnswer = "sebentar lagi",
        audioToSpeak = "眼看",
        pictureOptions = listOf(
            PictureOption("u190_s4_p1_q3_pc1_opt4", "sebentar lagi", "", R.drawable.art_time_clock, true),
            PictureOption("u190_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u190_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u190_s4_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u190_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s4_p1_m3_1", "心爱", "xīn’ài", "kesayangan / tercinta"),
            MatchPairItem("u190_s4_p1_m3_2", "看中", "kànzhòng", "terpikat"),
            MatchPairItem("u190_s4_p1_m3_3", "眼看", "yǎnkàn", "sebentar lagi")
        )
    ),

    Exercise(
        id = "u190_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesayangan / tercinta",
        sentenceWithBlank = "心爱 (________)",
        targetHanzi = "心爱",
        targetPinyin = "xīn’ài",
        correctAnswer = "xinai",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "心爱"
    ),

    Exercise(
        id = "u190_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpikat",
        sentenceWithBlank = "看中 (________)",
        targetHanzi = "看中",
        targetPinyin = "kànzhòng",
        correctAnswer = "kanzhong",
        keyboardKeys = listOf("k", "a", "n", "z", "h", "o", "g", "e", "i", "u", "s", "t"),
        audioToSpeak = "看中"
    ),

    Exercise(
        id = "u190_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 小心 擦拭 着 心爱 的 吉他",
        targetPinyin = "Tā xiǎoxīn cāshì zhe xīn’ài de jítā",
        targetTranslation = "Dia dengan hati-hati mengelap gitar kesayangannya.",
        correctAnswer = "Dia dengan hati-hati mengelap gitar kesayangannya.",
        audioToSpeak = "她小心擦拭着心爱的吉他",
        options = listOf(
            "Dia dengan hati-hati mengelap gitar kesayangannya.",
            "Adik laki-laki sangat mengidolakan ilmuwan itu.",
            "Keahlian medis dokter ini sangat piawai.",
            "Cara bicara dan sikapnya sangat luwes."
        )
    ),

    Exercise(
        id = "u190_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 一 眼 就 看中 了 这 件 外套",
        targetPinyin = "Wǒ yì yǎn jiù kànzhòng le zhè jiàn wàitào",
        targetTranslation = "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
        correctAnswer = "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
        illustrationRes = 0,
        audioToSpeak = "我一眼就看中了这件外套",
        options = listOf(
            "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
            "Dia meminjamkan buku kesayangannya kepadaku.",
            "Ini tidak diragukan lagi adalah keputusan yang tepat.",
            "Saya sama sekali tidak punya ingatan tentang hal ini."
        )
    ),

    Exercise(
        id = "u190_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dengan hati-hati mengelap gitar kesayangannya.",
        targetHanzi = "她 小心 擦拭 着 心爱 的 吉他",
        targetPinyin = "Tā xiǎoxīn cāshì zhe xīn’ài de jítā",
        wordChips = listOf("心爱:xīn’ài", "她:Tā", "的:de", "着:zhe", "擦拭:cāshì", "吉他:jítā", "小心:xiǎoxīn"),
        correctAnswer = "她,小心,擦拭,着,心爱,的,吉他",
        illustrationRes = 0,
        audioToSpeak = "她小心擦拭着心爱的吉他"
    ),

    Exercise(
        id = "u190_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
        targetHanzi = "我 一 眼 就 看中 了 这 件 外套",
        targetPinyin = "Wǒ yì yǎn jiù kànzhòng le zhè jiàn wàitào",
        wordChips = listOf("这:zhè", "外套:wàitào", "就:jiù", "看中:kànzhòng", "眼:yǎn", "一:yì", "我:Wǒ", "件:jiàn", "了:le"),
        correctAnswer = "我,一,眼,就,看中,了,这,件,外套",
        audioToSpeak = "我一眼就看中了这件外套"
    )
)

val bab190Stage4Part2Exercises = listOf(
    Exercise(
        id = "u190_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看中",
        targetPinyin = "kànzhòng",
        targetTranslation = "terpikat",
        correctAnswer = "terpikat",
        audioToSpeak = "看中",
        pictureOptions = listOf(
            PictureOption("u190_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u190_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s4_p2_opt1_1", "terpikat", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u190_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼看",
        targetPinyin = "yǎnkàn",
        targetTranslation = "sebentar lagi",
        correctAnswer = "sebentar lagi",
        audioToSpeak = "眼看",
        pictureOptions = listOf(
            PictureOption("u190_s4_p2_opt2_1", "sebentar lagi", "", R.drawable.art_time_clock, true),
            PictureOption("u190_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u190_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u190_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u190_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心爱",
        targetPinyin = "xīn’ài",
        targetTranslation = "kesayangan / tercinta",
        correctAnswer = "kesayangan / tercinta",
        audioToSpeak = "心爱",
        pictureOptions = listOf(
            PictureOption("u190_s4_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u190_s4_p2_q3_pc1_opt3", "kesayangan / tercinta", "", R.drawable.art_rel_couple, true),
            PictureOption("u190_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u190_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u190_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s4_p2_m3_1", "心爱", "xīn’ài", "kesayangan / tercinta"),
            MatchPairItem("u190_s4_p2_m3_2", "看中", "kànzhòng", "terpikat"),
            MatchPairItem("u190_s4_p2_m3_3", "眼看", "yǎnkàn", "sebentar lagi")
        )
    ),

    Exercise(
        id = "u190_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpikat",
        sentenceWithBlank = "看中 (________)",
        targetHanzi = "看中",
        targetPinyin = "kànzhòng",
        correctAnswer = "kanzhong",
        keyboardKeys = listOf("k", "a", "n", "z", "h", "o", "g", "e", "i", "u", "s", "t"),
        audioToSpeak = "看中"
    ),

    Exercise(
        id = "u190_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar lagi",
        sentenceWithBlank = "眼看 (________)",
        targetHanzi = "眼看",
        targetPinyin = "yǎnkàn",
        correctAnswer = "yankan",
        keyboardKeys = listOf("y", "a", "n", "k", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "眼看"
    ),

    Exercise(
        id = "u190_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "眼看 就 要 下雨 了 快 回家 吧",
        targetPinyin = "Yǎnkàn jiù yào xiàyǔ le kuài huíjiā ba",
        targetTranslation = "Sebentar lagi mau hujan, ayo cepat pulang.",
        correctAnswer = "Sebentar lagi mau hujan, ayo cepat pulang.",
        audioToSpeak = "眼看就要下雨了快回家吧",
        options = listOf(
            "Sebentar lagi mau hujan, ayo cepat pulang.",
            "Keahlian medis dokter ini sangat piawai.",
            "Cara bicara dan sikapnya sangat luwes.",
            "Dia dengan hati-hati mengelap gitar kesayangannya."
        )
    ),

    Exercise(
        id = "u190_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 把 心爱 的 书 借 给 了 我",
        targetPinyin = "Tā bǎ xīn’ài de shū jiè gěi le wǒ",
        targetTranslation = "Dia meminjamkan buku kesayangannya kepadaku.",
        correctAnswer = "Dia meminjamkan buku kesayangannya kepadaku.",
        illustrationRes = 0,
        audioToSpeak = "他把心爱的书借给了我",
        options = listOf(
            "Dia meminjamkan buku kesayangannya kepadaku.",
            "Ini tidak diragukan lagi adalah keputusan yang tepat.",
            "Saya sama sekali tidak punya ingatan tentang hal ini.",
            "Makan mie atau nasi buatku tidak masalah."
        )
    ),

    Exercise(
        id = "u190_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebentar lagi mau hujan, ayo cepat pulang.",
        targetHanzi = "眼看 就 要 下雨 了 快 回家 吧",
        targetPinyin = "Yǎnkàn jiù yào xiàyǔ le kuài huíjiā ba",
        wordChips = listOf("下雨:xiàyǔ", "了:le", "就:jiù", "回家:huíjiā", "快:kuài", "吧:ba", "眼看:Yǎnkàn", "要:yào"),
        correctAnswer = "眼看,就,要,下雨,了,快,回家,吧",
        illustrationRes = 0,
        audioToSpeak = "眼看就要下雨了快回家吧"
    ),

    Exercise(
        id = "u190_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meminjamkan buku kesayangannya kepadaku.",
        targetHanzi = "他 把 心爱 的 书 借 给 了 我",
        targetPinyin = "Tā bǎ xīn’ài de shū jiè gěi le wǒ",
        wordChips = listOf("书:shū", "借:jiè", "了:le", "给:gěi", "他:Tā", "我:wǒ", "把:bǎ", "心爱:xīn’ài", "的:de"),
        correctAnswer = "他,把,心爱,的,书,借,给,了,我",
        audioToSpeak = "他把心爱的书借给了我"
    )
)
