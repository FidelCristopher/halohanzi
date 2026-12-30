package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 18 - Stage 5: Jam Tangan & Postur
 * Kosakata: 手表 (shǒubiǎo), 个子 (gèzi)
 */

val bab18Stage5Part1Exercises = listOf(
    Exercise(
        id = "u18_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这块手表很精致",
        targetPinyin = "Zhè kuài shǒubiǎo hěn jīngzhì",
        targetTranslation = "Jam tangan ini sangat elegan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "手表:shǒubiǎo", "这:Zhè", "精致:jīngzhì", "块:kuài"),
        correctAnswer = "这,块,手表,很,精致",
        audioToSpeak = "这块手表很精致。"
    ),
    Exercise(
        id = "u18_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥个子非常高",
        targetPinyin = "Gēge gèzi fēicháng gāo",
        targetTranslation = "Postur kakak laki-laki sangat tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("高:gāo", "非常:fēicháng", "个子:gèzi", "哥哥:Gēge"),
        correctAnswer = "哥哥,个子,非常,高",
        audioToSpeak = "哥哥个子非常高。"
    ),
    Exercise(
        id = "u18_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这块手表很精致",
        targetPinyin = "Zhè kuài shǒubiǎo hěn jīngzhì",
        targetTranslation = "Jam tangan ini sangat elegan.",
        sentenceWithBlank = "____ 块 手表 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "精致:jīngzhì", "很:hěn", "手表:shǒubiǎo"),
        correctAnswer = "这,精致",
        audioToSpeak = "这块手表很精致。"
    ),
    Exercise(
        id = "u18_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥个子非常高",
        targetPinyin = "Gēge gèzi fēicháng gāo",
        targetTranslation = "Postur kakak laki-laki sangat tinggi.",
        sentenceWithBlank = "____ 个子 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "高:gāo", "非常:fēicháng", "个子:gèzi"),
        correctAnswer = "哥哥,高",
        audioToSpeak = "哥哥个子非常高。"
    ),
    Exercise(
        id = "u18_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手表",
        targetPinyin = "shǒubiǎo",
        targetTranslation = "jam tangan",
        correctAnswer = "jam tangan",
        audioToSpeak = "手表",
        pictureOptions = listOf(
            PictureOption("u18_s5_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u18_s5_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u18_s5_p1_p1_1", "jam tangan", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u18_s5_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u18_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个子",
        targetPinyin = "gèzi",
        targetTranslation = "tinggi badan / postur",
        correctAnswer = "tinggi badan / postur",
        audioToSpeak = "个子",
        pictureOptions = listOf(
            PictureOption("u18_s5_p1_p2_1", "tinggi badan / postur", "", R.drawable.art_body_height, true),
            PictureOption("u18_s5_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u18_s5_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u18_s5_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u18_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s5_p1_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u18_s5_p1_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u18_s5_p1_q3_pc1_opt1", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u18_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s5_p1_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u18_s5_p1_q3_pc2_opt1", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s5_p1_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u18_s5_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u18_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s5_p1_q3_1", "手表", "shǒubiǎo", "jam tangan"),
            MatchPairItem("u18_s5_p1_q3_2", "个子", "gèzi", "tinggi badan / postur"),
            MatchPairItem("u18_s5_p1_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s5_p1_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam tangan",
        sentenceWithBlank = "手表 (________)",
        targetHanzi = "手表",
        targetPinyin = "shǒubiǎo",
        correctAnswer = "shoubiao",
        keyboardKeys = listOf("s", "h", "o", "u", "b", "i", "a", "e", "d", "g", "j", "l"),
        audioToSpeak = "手表"
    ),
    Exercise(
        id = "u18_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi badan / postur",
        sentenceWithBlank = "个子 (________)",
        targetHanzi = "个子",
        targetPinyin = "gèzi",
        correctAnswer = "gezi",
        keyboardKeys = listOf("g", "e", "z", "i", "a", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "个子"
    ),
    Exercise(
        id = "u18_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 块 手表 很 精致",
        targetPinyin = "Zhè kuài shǒubiǎo hěn jīngzhì",
        targetTranslation = "Jam tangan ini sangat elegan.",
        options = listOf(
            "Jam tangan ini sangat elegan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jam tangan ini sangat elegan.",
        audioToSpeak = "这块手表很精致。"
    ),
    Exercise(
        id = "u18_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 个子 非常 高",
        targetPinyin = "Gēge gèzi fēicháng gāo",
        targetTranslation = "Postur kakak laki-laki sangat tinggi.",
        options = listOf(
            "Postur kakak laki-laki sangat tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Postur kakak laki-laki sangat tinggi.",
        audioToSpeak = "哥哥个子非常高。"
    ),
    Exercise(
        id = "u18_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 块 手表 很 精致",
        targetPinyin = "Zhè kuài shǒubiǎo hěn jīngzhì",
        targetTranslation = "Jam tangan ini sangat elegan.",
        sentenceWithBlank = "________ ini sangat elegan.",
        options = listOf("warna merah", "warna putih", "warna", "jam tangan"),
        correctAnswer = "jam tangan",
        audioToSpeak = "这块手表很精致。"
    ),
    Exercise(
        id = "u18_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jam tangan ini sangat elegan.",
        targetHanzi = "这 块 手表 很 精致",
        targetPinyin = "Zhè kuài shǒubiǎo hěn jīngzhì",
        wordChips = listOf("很:hěn", "手表:shǒubiǎo", "这:Zhè", "精致:jīngzhì", "块:kuài"),
        correctAnswer = "这,块,手表,很,精致",
        illustrationRes = 0,
        audioToSpeak = "这块手表很精致。"
    ),
    Exercise(
        id = "u18_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Postur kakak laki-laki sangat tinggi.",
        targetHanzi = "哥哥 个子 非常 高",
        targetPinyin = "Gēge gèzi fēicháng gāo",
        wordChips = listOf("高:gāo", "非常:fēicháng", "个子:gèzi", "哥哥:Gēge"),
        correctAnswer = "哥哥,个子,非常,高",
        audioToSpeak = "哥哥个子非常高。"
    )
)

val bab18Stage5Part2Exercises = listOf(
    Exercise(
        id = "u18_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手表",
        targetPinyin = "shǒubiǎo",
        targetTranslation = "jam tangan",
        correctAnswer = "jam tangan",
        audioToSpeak = "手表",
        pictureOptions = listOf(
            PictureOption("u18_s5_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u18_s5_p2_p1_1", "jam tangan", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u18_s5_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u18_s5_p2_p1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u18_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个子",
        targetPinyin = "gèzi",
        targetTranslation = "tinggi badan / postur",
        correctAnswer = "tinggi badan / postur",
        audioToSpeak = "个子",
        pictureOptions = listOf(
            PictureOption("u18_s5_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s5_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u18_s5_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u18_s5_p2_p2_1", "tinggi badan / postur", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u18_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颜色",
        targetPinyin = "yánsè",
        targetTranslation = "warna",
        correctAnswer = "warna",
        audioToSpeak = "颜色",
        pictureOptions = listOf(
            PictureOption("u18_s5_p2_q3_pc1_opt3", "warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s5_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u18_s5_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u18_s5_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u18_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "红色",
        targetPinyin = "hóngsè",
        targetTranslation = "warna merah",
        correctAnswer = "warna merah",
        audioToSpeak = "红色",
        pictureOptions = listOf(
            PictureOption("u18_s5_p2_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u18_s5_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u18_s5_p2_q3_pc2_opt3", "warna merah", "", R.drawable.art_hobby_painting, true),
            PictureOption("u18_s5_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u18_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u18_s5_p2_q3_1", "手表", "shǒubiǎo", "jam tangan"),
            MatchPairItem("u18_s5_p2_q3_2", "个子", "gèzi", "tinggi badan / postur"),
            MatchPairItem("u18_s5_p2_q3_3", "颜色", "yánsè", "warna"),
            MatchPairItem("u18_s5_p2_q3_4", "红色", "hóngsè", "warna merah")
        )
    ),
    Exercise(
        id = "u18_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam tangan",
        sentenceWithBlank = "手表 (________)",
        targetHanzi = "手表",
        targetPinyin = "shǒubiǎo",
        correctAnswer = "shoubiao",
        keyboardKeys = listOf("s", "h", "o", "u", "b", "i", "a", "e", "d", "g", "j", "l"),
        audioToSpeak = "手表"
    ),
    Exercise(
        id = "u18_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi badan / postur",
        sentenceWithBlank = "个子 (________)",
        targetHanzi = "个子",
        targetPinyin = "gèzi",
        correctAnswer = "gezi",
        keyboardKeys = listOf("g", "e", "z", "i", "a", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "个子"
    ),
    Exercise(
        id = "u18_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 送给 我一 块 机械 手表",
        targetPinyin = "Yéye sònggěi wǒyí kuài jīxiè shǒubiǎo",
        targetTranslation = "Kakek menghadiahi saya sebuah jam tangan mekanik.",
        options = listOf(
            "Kakek menghadiahi saya sebuah jam tangan mekanik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek menghadiahi saya sebuah jam tangan mekanik.",
        audioToSpeak = "爷爷送给我一块机械手表。"
    ),
    Exercise(
        id = "u18_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 个子 很高 是校 篮球队 队员",
        targetPinyin = "Tā gèzi hěngāo shìxiào lánqiúduì duìyuán",
        targetTranslation = "Badannya sangat tinggi, dia anggota tim basket sekolah.",
        options = listOf(
            "Badannya sangat tinggi, dia anggota tim basket sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Badannya sangat tinggi, dia anggota tim basket sekolah.",
        audioToSpeak = "他个子很高是校篮球队队员。"
    ),
    Exercise(
        id = "u18_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 送给 我一 块 机械 手表",
        targetPinyin = "Yéye sònggěi wǒyí kuài jīxiè shǒubiǎo",
        targetTranslation = "Kakek menghadiahi saya sebuah jam tangan mekanik.",
        sentenceWithBlank = "Kakek menghadiahi saya sebuah ________ mekanik.",
        options = listOf("warna merah", "warna", "warna putih", "jam tangan"),
        correctAnswer = "jam tangan",
        audioToSpeak = "爷爷送给我一块机械手表。"
    ),
    Exercise(
        id = "u18_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek menghadiahi saya sebuah jam tangan mekanik.",
        targetHanzi = "爷爷 送给 我一 块 机械 手表",
        targetPinyin = "Yéye sònggěi wǒyí kuài jīxiè shǒubiǎo",
        wordChips = listOf("我一:wǒyí", "爷爷:Yéye", "送给:sònggěi", "块:kuài", "机械:jīxiè", "手表:shǒubiǎo"),
        correctAnswer = "爷爷,送给,我一,块,机械,手表",
        illustrationRes = 0,
        audioToSpeak = "爷爷送给我一块机械手表。"
    ),
    Exercise(
        id = "u18_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Badannya sangat tinggi, dia anggota tim basket sekolah.",
        targetHanzi = "他 个子 很高 是校 篮球队 队员",
        targetPinyin = "Tā gèzi hěngāo shìxiào lánqiúduì duìyuán",
        wordChips = listOf("是校:shìxiào", "他:Tā", "个子:gèzi", "队员:duìyuán", "很高:hěngāo", "篮球队:lánqiúduì"),
        correctAnswer = "他,个子,很高,是校,篮球队,队员",
        audioToSpeak = "他个子很高是校篮球队队员。"
    )
)
