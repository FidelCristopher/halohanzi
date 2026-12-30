package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 268 - Stage 1: Sangat Amat, Ekstrem & Hebat
 * Kosakata: 极为 (jíwéi), 极端 (jíduān), 剧烈 (jùliè)
 */

val bab268Stage1Part1Exercises = listOf(
    Exercise(
        id = "u268_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "保持良好睡眠对身体健康极为重要",
        targetPinyin = "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào",
        targetTranslation = "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.",
        dialogueSpeakerText = "遇到极端天气时尽量留在室内保证安全",
        dialogueSpeakerPinyin = "Yùdào jíduān tiānqìshí jǐnliàng liúzài shìnèi bǎozhèng ānquán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("身体健康:shēntǐjiànkāng", "重要:zhòngyào", "保持:Bǎochí", "睡眠:shuìmián", "良好:liánghǎo", "极为:jíwéi", "对:duì"),
        correctAnswer = "保持,良好,睡眠,对,身体健康,极为,重要",
        audioToSpeak = "保持良好睡眠对身体健康极为重要。"
    ),
    Exercise(
        id = "u268_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "遇到极端天气时尽量留在室内保证安全",
        targetPinyin = "Yùdào jíduān tiānqìshí jǐnliàng liúzài shìnèi bǎozhèng ānquán",
        targetTranslation = "Saat cuaca ekstrem, usahakan tetap di dalam ruangan demi keamanan.",
        dialogueSpeakerText = "保持良好睡眠对身体健康极为重要",
        dialogueSpeakerPinyin = "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("留在:liúzài", "遇到:Yùdào", "安全:ānquán", "室内:shìnèi", "极端:jíduān", "保证:bǎozhèng", "天气时:tiānqìshí", "尽量:jǐnliàng"),
        correctAnswer = "遇到,极端,天气时,尽量,留在,室内,保证,安全",
        audioToSpeak = "遇到极端天气时尽量留在室内保证安全。"
    ),
    Exercise(
        id = "u268_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "保持良好睡眠对身体健康极为重要",
        targetPinyin = "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào",
        targetTranslation = "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.",
        sentenceWithBlank = "____ 良好 睡眠 对 身体健康 极为 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("保持:Bǎochí", "重要:zhòngyào", "身体健康:shēntǐjiànkāng", "睡眠:shuìmián"),
        correctAnswer = "保持,重要",
        audioToSpeak = "保持良好睡眠对身体健康极为重要。"
    ),
    Exercise(
        id = "u268_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "遇到极端天气时尽量留在室内保证安全",
        targetPinyin = "Yùdào jíduān tiānqìshí jǐnliàng liúzài shìnèi bǎozhèng ānquán",
        targetTranslation = "Saat cuaca ekstrem, usahakan tetap di dalam ruangan demi keamanan.",
        sentenceWithBlank = "____ 极端 天气时 尽量 留在 室内 保证 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("遇到:Yùdào", "安全:ānquán", "留在:liúzài", "室内:shìnèi"),
        correctAnswer = "遇到,安全",
        audioToSpeak = "遇到极端天气时尽量留在室内保证安全。"
    ),
    Exercise(
        id = "u268_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s1_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u268_s1_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u268_s1_p1_p1_1", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s1_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u268_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s1_p1_p2_1", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s1_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u268_s1_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u268_s1_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u268_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧烈",
        targetPinyin = "jùliè",
        targetTranslation = "hebat / intens / keras",
        correctAnswer = "hebat / intens / keras",
        audioToSpeak = "剧烈",
        pictureOptions = listOf(
            PictureOption("u268_s1_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u268_s1_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u268_s1_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u268_s1_p1_q3_pc1_opt2", "hebat / intens / keras", "", R.drawable.art_expr_wow, true)
        )
    ),
    Exercise(
        id = "u268_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十足",
        targetPinyin = "shízú",
        targetTranslation = "penuh / seratus persen",
        correctAnswer = "penuh / seratus persen",
        audioToSpeak = "十足",
        pictureOptions = listOf(
            PictureOption("u268_s1_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u268_s1_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u268_s1_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u268_s1_p1_q3_pc2_opt2", "penuh / seratus persen", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u268_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s1_p1_q3_1", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s1_p1_q3_2", "极端", "jíduān", "ekstrem"),
            MatchPairItem("u268_s1_p1_q3_3", "剧烈", "jùliè", "hebat / intens / keras"),
            MatchPairItem("u268_s1_p1_q3_4", "十足", "shízú", "penuh / seratus persen")
        )
    ),
    Exercise(
        id = "u268_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat amat",
        sentenceWithBlank = "极为 (________)",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        correctAnswer = "jiwei",
        keyboardKeys = listOf("j", "i", "w", "e", "a", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "极为"
    ),
    Exercise(
        id = "u268_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekstrem",
        sentenceWithBlank = "极端 (________)",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        correctAnswer = "jiduan",
        keyboardKeys = listOf("j", "i", "d", "u", "a", "n", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "极端"
    ),
    Exercise(
        id = "u268_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 良好 睡眠 对 身体健康 极为 重要",
        targetPinyin = "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào",
        targetTranslation = "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.",
        options = listOf(
            "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.",
        audioToSpeak = "保持良好睡眠对身体健康极为重要。"
    ),
    Exercise(
        id = "u268_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 极端 天气时 尽量 留在 室内 保证 安全",
        targetPinyin = "Yùdào jíduān tiānqìshí jǐnliàng liúzài shìnèi bǎozhèng ānquán",
        targetTranslation = "Saat cuaca ekstrem, usahakan tetap di dalam ruangan demi keamanan.",
        options = listOf(
            "Saat cuaca ekstrem, usahakan tetap di dalam ruangan demi keamanan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat cuaca ekstrem, usahakan tetap di dalam ruangan demi keamanan.",
        audioToSpeak = "遇到极端天气时尽量留在室内保证安全。"
    ),
    Exercise(
        id = "u268_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "保持 良好 睡眠 对 身体健康 极为 重要",
        targetPinyin = "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào",
        targetTranslation = "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.",
        sentenceWithBlank = "Menjaga tidur yang baik ________ penting bagi kesehatan tubuh.",
        options = listOf("ekstrem", "penuh", "sangat amat", "hebat"),
        correctAnswer = "sangat amat",
        audioToSpeak = "保持良好睡眠对身体健康极为重要。"
    ),
    Exercise(
        id = "u268_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.",
        targetHanzi = "保持 良好 睡眠 对 身体健康 极为 重要",
        targetPinyin = "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào",
        wordChips = listOf("身体健康:shēntǐjiànkāng", "重要:zhòngyào", "保持:Bǎochí", "睡眠:shuìmián", "良好:liánghǎo", "极为:jíwéi", "对:duì"),
        correctAnswer = "保持,良好,睡眠,对,身体健康,极为,重要",
        illustrationRes = 0,
        audioToSpeak = "保持良好睡眠对身体健康极为重要。"
    ),
    Exercise(
        id = "u268_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat cuaca ekstrem, usahakan tetap di dalam ruangan demi keamanan.",
        targetHanzi = "遇到 极端 天气时 尽量 留在 室内 保证 安全",
        targetPinyin = "Yùdào jíduān tiānqìshí jǐnliàng liúzài shìnèi bǎozhèng ānquán",
        wordChips = listOf("留在:liúzài", "遇到:Yùdào", "安全:ānquán", "室内:shìnèi", "极端:jíduān", "保证:bǎozhèng", "天气时:tiānqìshí", "尽量:jǐnliàng"),
        correctAnswer = "遇到,极端,天气时,尽量,留在,室内,保证,安全",
        audioToSpeak = "遇到极端天气时尽量留在室内保证安全。"
    )
)

val bab268Stage1Part2Exercises = listOf(
    Exercise(
        id = "u268_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s1_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u268_s1_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u268_s1_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u268_s1_p2_p1_1", "ekstrem", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u268_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剧烈",
        targetPinyin = "jùliè",
        targetTranslation = "hebat / intens / keras",
        correctAnswer = "hebat / intens / keras",
        audioToSpeak = "剧烈",
        pictureOptions = listOf(
            PictureOption("u268_s1_p2_p2_1", "hebat / intens / keras", "", R.drawable.art_expr_wow, true),
            PictureOption("u268_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u268_s1_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u268_s1_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u268_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s1_p2_q3_pc1_opt3", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s1_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u268_s1_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u268_s1_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u268_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十足",
        targetPinyin = "shízú",
        targetTranslation = "penuh / seratus persen",
        correctAnswer = "penuh / seratus persen",
        audioToSpeak = "十足",
        pictureOptions = listOf(
            PictureOption("u268_s1_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u268_s1_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u268_s1_p2_q3_pc2_opt3", "penuh / seratus persen", "", R.drawable.art_num_digits, true),
            PictureOption("u268_s1_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u268_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s1_p2_q3_1", "极端", "jíduān", "ekstrem"),
            MatchPairItem("u268_s1_p2_q3_2", "剧烈", "jùliè", "hebat / intens / keras"),
            MatchPairItem("u268_s1_p2_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s1_p2_q3_4", "十足", "shízú", "penuh / seratus persen")
        )
    ),
    Exercise(
        id = "u268_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekstrem",
        sentenceWithBlank = "极端 (________)",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        correctAnswer = "jiduan",
        keyboardKeys = listOf("j", "i", "d", "u", "a", "n", "e", "o", "b", "g", "h", "l"),
        audioToSpeak = "极端"
    ),
    Exercise(
        id = "u268_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hebat / intens / keras",
        sentenceWithBlank = "剧烈 (________)",
        targetHanzi = "剧烈",
        targetPinyin = "jùliè",
        correctAnswer = "julie",
        keyboardKeys = listOf("j", "u", "l", "i", "e", "a", "o", "b", "d", "g", "h", "m"),
        audioToSpeak = "剧烈"
    ),
    Exercise(
        id = "u268_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 吃饱 饭 不要 立刻 进行 剧烈 运动",
        targetPinyin = "Gāng chībǎo fàn búyào lìkè jìnxíng jùliè yùndòng",
        targetTranslation = "Baru selesai makan jangan langsung melakukan olahraga berat.",
        options = listOf(
            "Baru selesai makan jangan langsung melakukan olahraga berat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baru selesai makan jangan langsung melakukan olahraga berat.",
        audioToSpeak = "刚吃饱饭不要立刻进行剧烈运动。"
    ),
    Exercise(
        id = "u268_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 老师 讲课 方式 极为 生动 有趣",
        targetPinyin = "Zhèwèi lǎoshī jiǎngkè fāngshì jíwéi shēngdòng yǒuqù",
        targetTranslation = "Cara mengajar guru ini sangat amat hidup dan menarik.",
        options = listOf(
            "Cara mengajar guru ini sangat amat hidup dan menarik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cara mengajar guru ini sangat amat hidup dan menarik.",
        audioToSpeak = "这位老师讲课方式极为生动有趣。"
    ),
    Exercise(
        id = "u268_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚 吃饱 饭 不要 立刻 进行 剧烈 运动",
        targetPinyin = "Gāng chībǎo fàn búyào lìkè jìnxíng jùliè yùndòng",
        targetTranslation = "Baru selesai makan jangan langsung melakukan olahraga berat.",
        sentenceWithBlank = "Arti dari 「极端」 adalah ________.",
        options = listOf("penuh", "hebat", "sangat amat", "ekstrem"),
        correctAnswer = "ekstrem",
        audioToSpeak = "刚吃饱饭不要立刻进行剧烈运动。"
    ),
    Exercise(
        id = "u268_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baru selesai makan jangan langsung melakukan olahraga berat.",
        targetHanzi = "刚 吃饱 饭 不要 立刻 进行 剧烈 运动",
        targetPinyin = "Gāng chībǎo fàn búyào lìkè jìnxíng jùliè yùndòng",
        wordChips = listOf("剧烈:jùliè", "立刻:lìkè", "运动:yùndòng", "不要:búyào", "饭:fàn", "进行:jìnxíng", "吃饱:chībǎo", "刚:Gāng"),
        correctAnswer = "刚,吃饱,饭,不要,立刻,进行,剧烈,运动",
        illustrationRes = 0,
        audioToSpeak = "刚吃饱饭不要立刻进行剧烈运动。"
    ),
    Exercise(
        id = "u268_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cara mengajar guru ini sangat amat hidup dan menarik.",
        targetHanzi = "这位 老师 讲课 方式 极为 生动 有趣",
        targetPinyin = "Zhèwèi lǎoshī jiǎngkè fāngshì jíwéi shēngdòng yǒuqù",
        wordChips = listOf("讲课:jiǎngkè", "极为:jíwéi", "生动:shēngdòng", "方式:fāngshì", "老师:lǎoshī", "有趣:yǒuqù", "这位:Zhèwèi"),
        correctAnswer = "这位,老师,讲课,方式,极为,生动,有趣",
        audioToSpeak = "这位老师讲课方式极为生动有趣。"
    )
)
