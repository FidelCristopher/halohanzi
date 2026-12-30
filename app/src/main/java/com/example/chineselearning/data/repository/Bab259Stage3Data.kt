package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 259 - Stage 3: Gembira, Menginspirasi & Suka Menolong
 * Kosakata: 欢乐 (huānlè), 鼓舞 (gǔwǔ), 乐于 (lèyú)
 */

val bab259Stage3Part1Exercises = listOf(
    Exercise(
        id = "u259_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "游乐园里到处充满了孩子们的欢乐笑声",
        targetPinyin = "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng",
        targetTranslation = "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.",
        dialogueSpeakerText = "教练的话极大地鼓舞了队员们的士气",
        dialogueSpeakerPinyin = "Jiàoliàn dehuà jídàde gǔwǔ le duìyuánmen de shìqì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("里:lǐ", "笑声:xiàoshēng", "孩子们的:háizimende", "到处:dàochù", "了:le", "欢乐:huānlè", "充满:chōngmǎn", "游乐园:Yóulèyuán"),
        correctAnswer = "游乐园,里,到处,充满,了,孩子们的,欢乐,笑声",
        audioToSpeak = "游乐园里到处充满了孩子们的欢乐笑声。"
    ),
    Exercise(
        id = "u259_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教练的话极大地鼓舞了队员们的士气",
        targetPinyin = "Jiàoliàn dehuà jídàde gǔwǔ le duìyuánmen de shìqì",
        targetTranslation = "Kata-kata pelatih sangat membangkitkan semangat para pemain.",
        dialogueSpeakerText = "游乐园里到处充满了孩子们的欢乐笑声",
        dialogueSpeakerPinyin = "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "了:le", "队员们:duìyuánmen", "极大地:jídàde", "教练:Jiàoliàn", "士气:shìqì", "鼓舞:gǔwǔ", "的话:dehuà"),
        correctAnswer = "教练,的话,极大地,鼓舞,了,队员们,的,士气",
        audioToSpeak = "教练的话极大地鼓舞了队员们的士气。"
    ),
    Exercise(
        id = "u259_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "游乐园里到处充满了孩子们的欢乐笑声",
        targetPinyin = "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng",
        targetTranslation = "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.",
        sentenceWithBlank = "____ 里 到处 充满 了 孩子们的 欢乐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("游乐园:Yóulèyuán", "笑声:xiàoshēng", "里:lǐ", "孩子们的:háizimende"),
        correctAnswer = "游乐园,笑声",
        audioToSpeak = "游乐园里到处充满了孩子们的欢乐笑声。"
    ),
    Exercise(
        id = "u259_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教练的话极大地鼓舞了队员们的士气",
        targetPinyin = "Jiàoliàn dehuà jídàde gǔwǔ le duìyuánmen de shìqì",
        targetTranslation = "Kata-kata pelatih sangat membangkitkan semangat para pemain.",
        sentenceWithBlank = "____ 的话 极大地 鼓舞 了 队员们 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教练:Jiàoliàn", "士气:shìqì", "的:de", "了:le"),
        correctAnswer = "教练,士气",
        audioToSpeak = "教练的话极大地鼓舞了队员们的士气。"
    ),
    Exercise(
        id = "u259_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欢乐",
        targetPinyin = "huānlè",
        targetTranslation = "riang gembira",
        correctAnswer = "riang gembira",
        audioToSpeak = "欢乐",
        pictureOptions = listOf(
            PictureOption("u259_s3_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u259_s3_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u259_s3_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u259_s3_p1_p1_1", "riang gembira", "", R.drawable.art_expr_cheer_yay, true)
        )
    ),
    Exercise(
        id = "u259_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓舞",
        targetPinyin = "gǔwǔ",
        targetTranslation = "menyemangati / menginspirasi",
        correctAnswer = "menyemangati / menginspirasi",
        audioToSpeak = "鼓舞",
        pictureOptions = listOf(
            PictureOption("u259_s3_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u259_s3_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u259_s3_p1_p2_1", "menyemangati / menginspirasi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u259_s3_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u259_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s3_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u259_s3_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u259_s3_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u259_s3_p1_q3_pc1_opt2", "memerankan tokoh", "", R.drawable.art_shop_store, true)
        )
    ),
    Exercise(
        id = "u259_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s3_p1_q3_pc2_opt4", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s3_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u259_s3_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u259_s3_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u259_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s3_p1_q3_1", "欢乐", "huānlè", "riang gembira"),
            MatchPairItem("u259_s3_p1_q3_2", "鼓舞", "gǔwǔ", "menyemangati / menginspirasi"),
            MatchPairItem("u259_s3_p1_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s3_p1_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "riang gembira",
        sentenceWithBlank = "欢乐 (________)",
        targetHanzi = "欢乐",
        targetPinyin = "huānlè",
        correctAnswer = "huanle",
        keyboardKeys = listOf("h", "u", "a", "n", "l", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "欢乐"
    ),
    Exercise(
        id = "u259_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyemangati / menginspirasi",
        sentenceWithBlank = "鼓舞 (________)",
        targetHanzi = "鼓舞",
        targetPinyin = "gǔwǔ",
        correctAnswer = "guwu",
        keyboardKeys = listOf("g", "u", "w", "a", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "鼓舞"
    ),
    Exercise(
        id = "u259_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "游乐园 里 到处 充满 了 孩子们的 欢乐 笑声",
        targetPinyin = "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng",
        targetTranslation = "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.",
        options = listOf(
            "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.",
        audioToSpeak = "游乐园里到处充满了孩子们的欢乐笑声。"
    ),
    Exercise(
        id = "u259_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教练 的话 极大地 鼓舞 了 队员们 的 士气",
        targetPinyin = "Jiàoliàn dehuà jídàde gǔwǔ le duìyuánmen de shìqì",
        targetTranslation = "Kata-kata pelatih sangat membangkitkan semangat para pemain.",
        options = listOf(
            "Kata-kata pelatih sangat membangkitkan semangat para pemain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kata-kata pelatih sangat membangkitkan semangat para pemain.",
        audioToSpeak = "教练的话极大地鼓舞了队员们的士气。"
    ),
    Exercise(
        id = "u259_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "游乐园 里 到处 充满 了 孩子们的 欢乐 笑声",
        targetPinyin = "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng",
        targetTranslation = "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.",
        sentenceWithBlank = "Arti dari 「欢乐」 adalah ________.",
        options = listOf("memerankan tokoh", "riang gembira", "naik ke atas panggung", "pemeran utama"),
        correctAnswer = "riang gembira",
        audioToSpeak = "游乐园里到处充满了孩子们的欢乐笑声。"
    ),
    Exercise(
        id = "u259_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.",
        targetHanzi = "游乐园 里 到处 充满 了 孩子们的 欢乐 笑声",
        targetPinyin = "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng",
        wordChips = listOf("里:lǐ", "笑声:xiàoshēng", "孩子们的:háizimende", "到处:dàochù", "了:le", "欢乐:huānlè", "充满:chōngmǎn", "游乐园:Yóulèyuán"),
        correctAnswer = "游乐园,里,到处,充满,了,孩子们的,欢乐,笑声",
        illustrationRes = 0,
        audioToSpeak = "游乐园里到处充满了孩子们的欢乐笑声。"
    ),
    Exercise(
        id = "u259_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kata-kata pelatih sangat membangkitkan semangat para pemain.",
        targetHanzi = "教练 的话 极大地 鼓舞 了 队员们 的 士气",
        targetPinyin = "Jiàoliàn dehuà jídàde gǔwǔ le duìyuánmen de shìqì",
        wordChips = listOf("的:de", "了:le", "队员们:duìyuánmen", "极大地:jídàde", "教练:Jiàoliàn", "士气:shìqì", "鼓舞:gǔwǔ", "的话:dehuà"),
        correctAnswer = "教练,的话,极大地,鼓舞,了,队员们,的,士气",
        audioToSpeak = "教练的话极大地鼓舞了队员们的士气。"
    )
)

val bab259Stage3Part2Exercises = listOf(
    Exercise(
        id = "u259_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓舞",
        targetPinyin = "gǔwǔ",
        targetTranslation = "menyemangati / menginspirasi",
        correctAnswer = "menyemangati / menginspirasi",
        audioToSpeak = "鼓舞",
        pictureOptions = listOf(
            PictureOption("u259_s3_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u259_s3_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u259_s3_p2_p1_1", "menyemangati / menginspirasi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u259_s3_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u259_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐于",
        targetPinyin = "lèyú",
        targetTranslation = "senang hati / bersedia",
        correctAnswer = "senang hati / bersedia",
        audioToSpeak = "乐于",
        pictureOptions = listOf(
            PictureOption("u259_s3_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u259_s3_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u259_s3_p2_p2_1", "senang hati / bersedia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u259_s3_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u259_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s3_p2_q3_pc1_opt3", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s3_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u259_s3_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u259_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u259_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s3_p2_q3_pc2_opt3", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s3_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u259_s3_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u259_s3_p2_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u259_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s3_p2_q3_1", "鼓舞", "gǔwǔ", "menyemangati / menginspirasi"),
            MatchPairItem("u259_s3_p2_q3_2", "乐于", "lèyú", "senang hati / bersedia"),
            MatchPairItem("u259_s3_p2_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s3_p2_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyemangati / menginspirasi",
        sentenceWithBlank = "鼓舞 (________)",
        targetHanzi = "鼓舞",
        targetPinyin = "gǔwǔ",
        correctAnswer = "guwu",
        keyboardKeys = listOf("g", "u", "w", "a", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "鼓舞"
    ),
    Exercise(
        id = "u259_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senang hati / bersedia",
        sentenceWithBlank = "乐于 (________)",
        targetHanzi = "乐于",
        targetPinyin = "lèyú",
        correctAnswer = "leyu",
        keyboardKeys = listOf("l", "e", "y", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "乐于"
    ),
    Exercise(
        id = "u259_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 性格 开朗 平时 总是 乐于 帮助 邻居",
        targetPinyin = "Tā xìnggé kāilǎng píngshí zǒngshì lèyú bāngzhù línjū",
        targetTranslation = "Dia berkarakter ceria dan selalu senang hati membantu tetangga.",
        options = listOf(
            "Dia berkarakter ceria dan selalu senang hati membantu tetangga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia berkarakter ceria dan selalu senang hati membantu tetangga.",
        audioToSpeak = "他性格开朗平时总是乐于帮助邻居。"
    ),
    Exercise(
        id = "u259_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一起 聚餐 度过了 一个 欢乐 的 周末",
        targetPinyin = "Dàjiā yìqǐ jùcān dùguòle yígè huānlè de zhōumò",
        targetTranslation = "Semua makan bersama melewati akhir pekan yang gembira.",
        options = listOf(
            "Semua makan bersama melewati akhir pekan yang gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua makan bersama melewati akhir pekan yang gembira.",
        audioToSpeak = "大家一起聚餐度过了一个欢乐的周末。"
    ),
    Exercise(
        id = "u259_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 性格 开朗 平时 总是 乐于 帮助 邻居",
        targetPinyin = "Tā xìnggé kāilǎng píngshí zǒngshì lèyú bāngzhù línjū",
        targetTranslation = "Dia berkarakter ceria dan selalu senang hati membantu tetangga.",
        sentenceWithBlank = "Arti dari 「鼓舞」 adalah ________.",
        options = listOf("pemeran utama", "naik ke atas panggung", "menyemangati", "memerankan tokoh"),
        correctAnswer = "menyemangati",
        audioToSpeak = "他性格开朗平时总是乐于帮助邻居。"
    ),
    Exercise(
        id = "u259_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berkarakter ceria dan selalu senang hati membantu tetangga.",
        targetHanzi = "他 性格 开朗 平时 总是 乐于 帮助 邻居",
        targetPinyin = "Tā xìnggé kāilǎng píngshí zǒngshì lèyú bāngzhù línjū",
        wordChips = listOf("平时:píngshí", "帮助:bāngzhù", "开朗:kāilǎng", "他:Tā", "邻居:línjū", "总是:zǒngshì", "性格:xìnggé", "乐于:lèyú"),
        correctAnswer = "他,性格,开朗,平时,总是,乐于,帮助,邻居",
        illustrationRes = 0,
        audioToSpeak = "他性格开朗平时总是乐于帮助邻居。"
    ),
    Exercise(
        id = "u259_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua makan bersama melewati akhir pekan yang gembira.",
        targetHanzi = "大家 一起 聚餐 度过了 一个 欢乐 的 周末",
        targetPinyin = "Dàjiā yìqǐ jùcān dùguòle yígè huānlè de zhōumò",
        wordChips = listOf("一个:yígè", "欢乐:huānlè", "大家:Dàjiā", "周末:zhōumò", "一起:yìqǐ", "度过了:dùguòle", "聚餐:jùcān", "的:de"),
        correctAnswer = "大家,一起,聚餐,度过了,一个,欢乐,的,周末",
        audioToSpeak = "大家一起聚餐度过了一个欢乐的周末。"
    )
)
