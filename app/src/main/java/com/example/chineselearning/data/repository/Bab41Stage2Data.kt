package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 41 - Stage 2: Kalimat, Paragraf & Halaman
 * Kosakata: 句子 (jùzi), 段 (duàn), 页 (yè)
 */

val bab41Stage2Part1Exercises = listOf(
    Exercise(
        id = "u41_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请用新词造个句子",
        targetPinyin = "Qǐngyòng xīncí zào gè jùzi",
        targetTranslation = "Silakan buat satu kalimat dengan kata baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("个:gè", "句子:jùzi", "造:zào", "请用:Qǐngyòng", "新词:xīncí"),
        correctAnswer = "请用,新词,造,个,句子",
        audioToSpeak = "请用新词造个句子。"
    ),
    Exercise(
        id = "u41_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请翻到第二十页",
        targetPinyin = "Qǐng fāndào dì èrshí yè",
        targetTranslation = "Silakan buka halaman dua puluh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("第:dì", "翻到:fāndào", "页:yè", "请:Qǐng", "二十:èrshí"),
        correctAnswer = "请,翻到,第,二十,页",
        audioToSpeak = "请翻到第二十页。"
    ),
    Exercise(
        id = "u41_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请用新词造个句子",
        targetPinyin = "Qǐngyòng xīncí zào gè jùzi",
        targetTranslation = "Silakan buat satu kalimat dengan kata baru.",
        sentenceWithBlank = "____ 新词 造 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请用:Qǐngyòng", "句子:jùzi", "个:gè", "造:zào"),
        correctAnswer = "请用,句子",
        audioToSpeak = "请用新词造个句子。"
    ),
    Exercise(
        id = "u41_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请翻到第二十页",
        targetPinyin = "Qǐng fāndào dì èrshí yè",
        targetTranslation = "Silakan buka halaman dua puluh.",
        sentenceWithBlank = "____ 翻到 第 二十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "页:yè", "第:dì", "翻到:fāndào"),
        correctAnswer = "请,页",
        audioToSpeak = "请翻到第二十页。"
    ),
    Exercise(
        id = "u41_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "句子",
        targetPinyin = "jùzi",
        targetTranslation = "kalimat",
        correctAnswer = "kalimat",
        audioToSpeak = "句子",
        pictureOptions = listOf(
            PictureOption("u41_s2_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u41_s2_p1_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u41_s2_p1_p1_1", "kalimat", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s2_p1_p1_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u41_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "段",
        targetPinyin = "duàn",
        targetTranslation = "paragraf / petikan",
        correctAnswer = "paragraf / petikan",
        audioToSpeak = "段",
        pictureOptions = listOf(
            PictureOption("u41_s2_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u41_s2_p1_p2_1", "paragraf / petikan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u41_s2_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u41_s2_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u41_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s2_p1_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u41_s2_p1_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u41_s2_p1_q3_pc1_opt2", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s2_p1_q3_pc1_opt1", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u41_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s2_p1_q3_pc2_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u41_s2_p1_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u41_s2_p1_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u41_s2_p1_q3_pc2_opt4", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s2_p1_q3_1", "句子", "jùzi", "kalimat"),
            MatchPairItem("u41_s2_p1_q3_2", "段", "duàn", "paragraf / petikan"),
            MatchPairItem("u41_s2_p1_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s2_p1_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalimat",
        sentenceWithBlank = "句子 (________)",
        targetHanzi = "句子",
        targetPinyin = "jùzi",
        correctAnswer = "juzi",
        keyboardKeys = listOf("j", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "句子"
    ),
    Exercise(
        id = "u41_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paragraf / petikan",
        sentenceWithBlank = "段 (________)",
        targetHanzi = "段",
        targetPinyin = "duàn",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "段"
    ),
    Exercise(
        id = "u41_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请用 新词 造 个 句子",
        targetPinyin = "Qǐngyòng xīncí zào gè jùzi",
        targetTranslation = "Silakan buat satu kalimat dengan kata baru.",
        options = listOf(
            "Silakan buat satu kalimat dengan kata baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan buat satu kalimat dengan kata baru.",
        audioToSpeak = "请用新词造个句子。"
    ),
    Exercise(
        id = "u41_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 翻到 第 二十 页",
        targetPinyin = "Qǐng fāndào dì èrshí yè",
        targetTranslation = "Silakan buka halaman dua puluh.",
        options = listOf(
            "Silakan buka halaman dua puluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan buka halaman dua puluh.",
        audioToSpeak = "请翻到第二十页。"
    ),
    Exercise(
        id = "u41_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请用 新词 造 个 句子",
        targetPinyin = "Qǐngyòng xīncí zào gè jùzi",
        targetTranslation = "Silakan buat satu kalimat dengan kata baru.",
        sentenceWithBlank = "Silakan buat satu ________ dengan kata baru.",
        options = listOf("bahasa", "kalimat (satuan)", "kamus bahasa", "kalimat"),
        correctAnswer = "kalimat",
        audioToSpeak = "请用新词造个句子。"
    ),
    Exercise(
        id = "u41_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan buat satu kalimat dengan kata baru.",
        targetHanzi = "请用 新词 造 个 句子",
        targetPinyin = "Qǐngyòng xīncí zào gè jùzi",
        wordChips = listOf("个:gè", "句子:jùzi", "造:zào", "请用:Qǐngyòng", "新词:xīncí"),
        correctAnswer = "请用,新词,造,个,句子",
        illustrationRes = 0,
        audioToSpeak = "请用新词造个句子。"
    ),
    Exercise(
        id = "u41_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan buka halaman dua puluh.",
        targetHanzi = "请 翻到 第 二十 页",
        targetPinyin = "Qǐng fāndào dì èrshí yè",
        wordChips = listOf("第:dì", "翻到:fāndào", "页:yè", "请:Qǐng", "二十:èrshí"),
        correctAnswer = "请,翻到,第,二十,页",
        audioToSpeak = "请翻到第二十页。"
    )
)

val bab41Stage2Part2Exercises = listOf(
    Exercise(
        id = "u41_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "段",
        targetPinyin = "duàn",
        targetTranslation = "paragraf / petikan",
        correctAnswer = "paragraf / petikan",
        audioToSpeak = "段",
        pictureOptions = listOf(
            PictureOption("u41_s2_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u41_s2_p2_p1_1", "paragraf / petikan", "", R.drawable.art_edu_study, true),
            PictureOption("u41_s2_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u41_s2_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u41_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "页",
        targetPinyin = "yè",
        targetTranslation = "halaman",
        correctAnswer = "halaman",
        audioToSpeak = "页",
        pictureOptions = listOf(
            PictureOption("u41_s2_p2_p2_1", "halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u41_s2_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u41_s2_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u41_s2_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u41_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s2_p2_q3_pc1_opt1", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s2_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u41_s2_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u41_s2_p2_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u41_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s2_p2_q3_pc2_opt3", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s2_p2_q3_pc2_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u41_s2_p2_q3_pc2_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u41_s2_p2_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u41_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s2_p2_q3_1", "段", "duàn", "paragraf / petikan"),
            MatchPairItem("u41_s2_p2_q3_2", "页", "yè", "halaman"),
            MatchPairItem("u41_s2_p2_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s2_p2_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paragraf / petikan",
        sentenceWithBlank = "段 (________)",
        targetHanzi = "段",
        targetPinyin = "duàn",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "段"
    ),
    Exercise(
        id = "u41_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halaman",
        sentenceWithBlank = "页 (________)",
        targetHanzi = "页",
        targetPinyin = "yè",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "页"
    ),
    Exercise(
        id = "u41_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请朗读 这篇 文章的 第三段 注意语调 自然",
        targetPinyin = "Qǐnglǎngdú zhèpiān wénzhāngde dìsānduàn zhùyìyǔdiào zìrán",
        targetTranslation = "Silakan baca lantang paragraf ketiga artikel ini dengan intonasi alami.",
        options = listOf(
            "Silakan baca lantang paragraf ketiga artikel ini dengan intonasi alami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan baca lantang paragraf ketiga artikel ini dengan intonasi alami.",
        audioToSpeak = "请朗读这篇文章的第三段注意语调自然。"
    ),
    Exercise(
        id = "u41_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把优美 的句子 抄在 笔记本 上对写作 很有帮助",
        targetPinyin = "Bǎyōuměi dejùzi chāozài bǐjìběn shàngduìxiězuò hěnyǒubāngzhù",
        targetTranslation = "Menyalin kalimat indah ke buku catatan sangat membantu kemampuan menulis.",
        options = listOf(
            "Menyalin kalimat indah ke buku catatan sangat membantu kemampuan menulis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menyalin kalimat indah ke buku catatan sangat membantu kemampuan menulis.",
        audioToSpeak = "把优美的句子抄在笔记本上对写作很有帮助。"
    ),
    Exercise(
        id = "u41_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请朗读 这篇 文章的 第三段 注意语调 自然",
        targetPinyin = "Qǐnglǎngdú zhèpiān wénzhāngde dìsānduàn zhùyìyǔdiào zìrán",
        targetTranslation = "Silakan baca lantang paragraf ketiga artikel ini dengan intonasi alami.",
        sentenceWithBlank = "Silakan baca lantang ________ ketiga artikel ini dengan intonasi alami.",
        options = listOf("paragraf", "kalimat (satuan)", "kamus bahasa", "bahasa"),
        correctAnswer = "paragraf",
        audioToSpeak = "请朗读这篇文章的第三段注意语调自然。"
    ),
    Exercise(
        id = "u41_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan baca lantang paragraf ketiga artikel ini dengan intonasi alami.",
        targetHanzi = "请朗读 这篇 文章的 第三段 注意语调 自然",
        targetPinyin = "Qǐnglǎngdú zhèpiān wénzhāngde dìsānduàn zhùyìyǔdiào zìrán",
        wordChips = listOf("自然:zìrán", "文章的:wénzhāngde", "第三段:dìsānduàn", "注意语调:zhùyìyǔdiào", "这篇:zhèpiān", "请朗读:Qǐnglǎngdú"),
        correctAnswer = "请朗读,这篇,文章的,第三段,注意语调,自然",
        illustrationRes = 0,
        audioToSpeak = "请朗读这篇文章的第三段注意语调自然。"
    ),
    Exercise(
        id = "u41_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menyalin kalimat indah ke buku catatan sangat membantu kemampuan menulis.",
        targetHanzi = "把优美 的句子 抄在 笔记本 上对写作 很有帮助",
        targetPinyin = "Bǎyōuměi dejùzi chāozài bǐjìběn shàngduìxiězuò hěnyǒubāngzhù",
        wordChips = listOf("把优美:Bǎyōuměi", "很有帮助:hěnyǒubāngzhù", "上对写作:shàngduìxiězuò", "抄在:chāozài", "笔记本:bǐjìběn", "的句子:dejùzi"),
        correctAnswer = "把优美,的句子,抄在,笔记本,上对写作,很有帮助",
        audioToSpeak = "把优美的句子抄在笔记本上对写作很有帮助。"
    )
)
