package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 37 - Stage 7: Tepi Jalan & Persimpangan
 * Kosakata: 路边 (lùbiān), 路口 (lùkǒu)
 */

val bab37Stage7Part1Exercises = listOf(
    Exercise(
        id = "u37_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路边停着几辆车",
        targetPinyin = "Lùbiān tíngzhe jǐ liàng chē",
        targetTranslation = "Di tepi jalan terparkir beberapa mobil.",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("几:jǐ", "路边:Lùbiān", "车:chē", "辆:liàng", "停着:tíngzhe"),
        correctAnswer = "路边,停着,几,辆,车",
        audioToSpeak = "路边停着几辆车。"
    ),
    Exercise(
        id = "u37_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面路口往右拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng yòu guǎi",
        targetTranslation = "Di persimpangan depan belok ke kanan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("右:yòu", "前面:Qiánmiàn", "拐:guǎi", "往:wǎng", "路口:lùkǒu"),
        correctAnswer = "前面,路口,往,右,拐",
        audioToSpeak = "前面路口往右拐。"
    ),
    Exercise(
        id = "u37_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路边停着几辆车",
        targetPinyin = "Lùbiān tíngzhe jǐ liàng chē",
        targetTranslation = "Di tepi jalan terparkir beberapa mobil.",
        sentenceWithBlank = "____ 停着 几 辆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路边:Lùbiān", "车:chē", "几:jǐ", "辆:liàng"),
        correctAnswer = "路边,车",
        audioToSpeak = "路边停着几辆车。"
    ),
    Exercise(
        id = "u37_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面路口往右拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng yòu guǎi",
        targetTranslation = "Di persimpangan depan belok ke kanan.",
        sentenceWithBlank = "____ 路口 往 右 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "拐:guǎi", "右:yòu", "往:wǎng"),
        correctAnswer = "前面,拐",
        audioToSpeak = "前面路口往右拐。"
    ),
    Exercise(
        id = "u37_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        targetTranslation = "tepi jalan",
        correctAnswer = "tepi jalan",
        audioToSpeak = "路边",
        pictureOptions = listOf(
            PictureOption("u37_s7_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u37_s7_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u37_s7_p1_p1_1", "tepi jalan", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s7_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u37_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        targetTranslation = "persimpangan",
        correctAnswer = "persimpangan",
        audioToSpeak = "路口",
        pictureOptions = listOf(
            PictureOption("u37_s7_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u37_s7_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u37_s7_p1_p2_1", "persimpangan", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s7_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u37_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s7_p1_q3_pc1_opt4", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s7_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s7_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u37_s7_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u37_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s7_p1_q3_pc2_opt1", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s7_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u37_s7_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u37_s7_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u37_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s7_p1_q3_1", "路边", "lùbiān", "tepi jalan"),
            MatchPairItem("u37_s7_p1_q3_2", "路口", "lùkǒu", "persimpangan"),
            MatchPairItem("u37_s7_p1_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s7_p1_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepi jalan",
        sentenceWithBlank = "路边 (________)",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        correctAnswer = "lubian",
        keyboardKeys = listOf("l", "u", "b", "i", "a", "n", "e", "o", "d", "g", "h", "j"),
        audioToSpeak = "路边"
    ),
    Exercise(
        id = "u37_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persimpangan",
        sentenceWithBlank = "路口 (________)",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        correctAnswer = "lukou",
        keyboardKeys = listOf("l", "u", "k", "o", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "路口"
    ),
    Exercise(
        id = "u37_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路边 停着 几 辆 车",
        targetPinyin = "Lùbiān tíngzhe jǐ liàng chē",
        targetTranslation = "Di tepi jalan terparkir beberapa mobil.",
        options = listOf(
            "Di tepi jalan terparkir beberapa mobil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di tepi jalan terparkir beberapa mobil.",
        audioToSpeak = "路边停着几辆车。"
    ),
    Exercise(
        id = "u37_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路口 往 右 拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng yòu guǎi",
        targetTranslation = "Di persimpangan depan belok ke kanan.",
        options = listOf(
            "Di persimpangan depan belok ke kanan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di persimpangan depan belok ke kanan.",
        audioToSpeak = "前面路口往右拐。"
    ),
    Exercise(
        id = "u37_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "路边 停着 几 辆 车",
        targetPinyin = "Lùbiān tíngzhe jǐ liàng chē",
        targetTranslation = "Di tepi jalan terparkir beberapa mobil.",
        sentenceWithBlank = "Di ________ terparkir beberapa mobil.",
        options = listOf("barat", "arah timur", "timur", "tepi jalan"),
        correctAnswer = "tepi jalan",
        audioToSpeak = "路边停着几辆车。"
    ),
    Exercise(
        id = "u37_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tepi jalan terparkir beberapa mobil.",
        targetHanzi = "路边 停着 几 辆 车",
        targetPinyin = "Lùbiān tíngzhe jǐ liàng chē",
        wordChips = listOf("几:jǐ", "路边:Lùbiān", "车:chē", "辆:liàng", "停着:tíngzhe"),
        correctAnswer = "路边,停着,几,辆,车",
        illustrationRes = 0,
        audioToSpeak = "路边停着几辆车。"
    ),
    Exercise(
        id = "u37_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di persimpangan depan belok ke kanan.",
        targetHanzi = "前面 路口 往 右 拐",
        targetPinyin = "Qiánmiàn lùkǒu wǎng yòu guǎi",
        wordChips = listOf("右:yòu", "前面:Qiánmiàn", "拐:guǎi", "往:wǎng", "路口:lùkǒu"),
        correctAnswer = "前面,路口,往,右,拐",
        audioToSpeak = "前面路口往右拐。"
    )
)

val bab37Stage7Part2Exercises = listOf(
    Exercise(
        id = "u37_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        targetTranslation = "tepi jalan",
        correctAnswer = "tepi jalan",
        audioToSpeak = "路边",
        pictureOptions = listOf(
            PictureOption("u37_s7_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u37_s7_p2_p1_1", "tepi jalan", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s7_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u37_s7_p2_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u37_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        targetTranslation = "persimpangan",
        correctAnswer = "persimpangan",
        audioToSpeak = "路口",
        pictureOptions = listOf(
            PictureOption("u37_s7_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u37_s7_p2_p2_1", "persimpangan", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s7_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u37_s7_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u37_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s7_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u37_s7_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u37_s7_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u37_s7_p2_q3_pc1_opt3", "timur", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u37_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s7_p2_q3_pc2_opt2", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s7_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u37_s7_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u37_s7_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u37_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s7_p2_q3_1", "路边", "lùbiān", "tepi jalan"),
            MatchPairItem("u37_s7_p2_q3_2", "路口", "lùkǒu", "persimpangan"),
            MatchPairItem("u37_s7_p2_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s7_p2_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepi jalan",
        sentenceWithBlank = "路边 (________)",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        correctAnswer = "lubian",
        keyboardKeys = listOf("l", "u", "b", "i", "a", "n", "e", "o", "d", "g", "h", "j"),
        audioToSpeak = "路边"
    ),
    Exercise(
        id = "u37_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persimpangan",
        sentenceWithBlank = "路口 (________)",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        correctAnswer = "lukou",
        keyboardKeys = listOf("l", "u", "k", "o", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "路口"
    ),
    Exercise(
        id = "u37_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天路边 落满了 金黄色的 银杏叶 非常 好看",
        targetPinyin = "Qiūtiānlùbiān luòmǎnle jīnhuángsède yínxìngyè fēicháng hǎokàn",
        targetTranslation = "Musim gugur tepi jalan dipenuhi daun ginkgo kuning keemasan yang indah.",
        options = listOf(
            "Musim gugur tepi jalan dipenuhi daun ginkgo kuning keemasan yang indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim gugur tepi jalan dipenuhi daun ginkgo kuning keemasan yang indah.",
        audioToSpeak = "秋天路边落满了金黄色的银杏叶非常好看。"
    ),
    Exercise(
        id = "u37_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在下一个 十字路口 左转 就能 看到 医院",
        targetPinyin = "Zàixiàyígè shízìlùkǒu zuǒzhuǎn jiùnéng kàndào yīyuàn",
        targetTranslation = "Di persimpangan berikutnya belok kiri langsung terlihat rumah sakit.",
        options = listOf(
            "Di persimpangan berikutnya belok kiri langsung terlihat rumah sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di persimpangan berikutnya belok kiri langsung terlihat rumah sakit.",
        audioToSpeak = "在下一个十字路口左转就能看到医院。"
    ),
    Exercise(
        id = "u37_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天路边 落满了 金黄色的 银杏叶 非常 好看",
        targetPinyin = "Qiūtiānlùbiān luòmǎnle jīnhuángsède yínxìngyè fēicháng hǎokàn",
        targetTranslation = "Musim gugur tepi jalan dipenuhi daun ginkgo kuning keemasan yang indah.",
        sentenceWithBlank = "Musim gugur ________ dipenuhi daun ginkgo kuning keemasan yang indah.",
        options = listOf("timur", "arah timur", "tepi jalan", "barat"),
        correctAnswer = "tepi jalan",
        audioToSpeak = "秋天路边落满了金黄色的银杏叶非常好看。"
    ),
    Exercise(
        id = "u37_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur tepi jalan dipenuhi daun ginkgo kuning keemasan yang indah.",
        targetHanzi = "秋天路边 落满了 金黄色的 银杏叶 非常 好看",
        targetPinyin = "Qiūtiānlùbiān luòmǎnle jīnhuángsède yínxìngyè fēicháng hǎokàn",
        wordChips = listOf("金黄色的:jīnhuángsède", "银杏叶:yínxìngyè", "好看:hǎokàn", "非常:fēicháng", "秋天路边:Qiūtiānlùbiān", "落满了:luòmǎnle"),
        correctAnswer = "秋天路边,落满了,金黄色的,银杏叶,非常,好看",
        illustrationRes = 0,
        audioToSpeak = "秋天路边落满了金黄色的银杏叶非常好看。"
    ),
    Exercise(
        id = "u37_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di persimpangan berikutnya belok kiri langsung terlihat rumah sakit.",
        targetHanzi = "在下一个 十字路口 左转 就能 看到 医院",
        targetPinyin = "Zàixiàyígè shízìlùkǒu zuǒzhuǎn jiùnéng kàndào yīyuàn",
        wordChips = listOf("十字路口:shízìlùkǒu", "左转:zuǒzhuǎn", "医院:yīyuàn", "看到:kàndào", "就能:jiùnéng", "在下一个:Zàixiàyígè"),
        correctAnswer = "在下一个,十字路口,左转,就能,看到,医院",
        audioToSpeak = "在下一个十字路口左转就能看到医院。"
    )
)
