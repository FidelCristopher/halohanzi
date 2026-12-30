package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 5: Mengajar & Mengerti
 * Kosakata: 教 (jiāo), 懂 (dǒng)
 */

val bab24Stage5Part1Exercises = listOf(
    Exercise(
        id = "u24_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "王老师教我们汉语",
        targetPinyin = "Wáng lǎoshī jiāo wǒmen Hànyǔ",
        targetTranslation = "Guru Wang mengajar kami bahasa Mandarin.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("老师:lǎoshī", "王:Wáng", "教:jiāo", "汉语:Hànyǔ", "我们:wǒmen"),
        correctAnswer = "王,老师,教,我们,汉语",
        audioToSpeak = "王老师教我们汉语。"
    ),
    Exercise(
        id = "u24_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个语法我懂了",
        targetPinyin = "Zhègè yǔfǎ wǒ dǒng le",
        targetTranslation = "Tata bahasa ini saya sudah paham.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("懂:dǒng", "了:le", "我:wǒ", "这个:Zhègè", "语法:yǔfǎ"),
        correctAnswer = "这个,语法,我,懂,了",
        audioToSpeak = "这个语法我懂了。"
    ),
    Exercise(
        id = "u24_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "王老师教我们汉语",
        targetPinyin = "Wáng lǎoshī jiāo wǒmen Hànyǔ",
        targetTranslation = "Guru Wang mengajar kami bahasa Mandarin.",
        sentenceWithBlank = "____ 老师 教 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("王:Wáng", "汉语:Hànyǔ", "老师:lǎoshī", "教:jiāo"),
        correctAnswer = "王,汉语",
        audioToSpeak = "王老师教我们汉语。"
    ),
    Exercise(
        id = "u24_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个语法我懂了",
        targetPinyin = "Zhègè yǔfǎ wǒ dǒng le",
        targetTranslation = "Tata bahasa ini saya sudah paham.",
        sentenceWithBlank = "____ 语法 我 懂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhègè", "了:le", "懂:dǒng", "我:wǒ"),
        correctAnswer = "这个,了",
        audioToSpeak = "这个语法我懂了。"
    ),
    Exercise(
        id = "u24_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教",
        targetPinyin = "jiāo",
        targetTranslation = "mengajar",
        correctAnswer = "mengajar",
        audioToSpeak = "教",
        pictureOptions = listOf(
            PictureOption("u24_s5_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u24_s5_p1_p1_1", "mengajar", "", R.drawable.art_person_guru, true),
            PictureOption("u24_s5_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u24_s5_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u24_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懂",
        targetPinyin = "dǒng",
        targetTranslation = "mengerti / paham",
        correctAnswer = "mengerti / paham",
        audioToSpeak = "懂",
        pictureOptions = listOf(
            PictureOption("u24_s5_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u24_s5_p1_p2_1", "mengerti / paham", "", R.drawable.art_edu_study, true),
            PictureOption("u24_s5_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u24_s5_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u24_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s5_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u24_s5_p1_q3_pc1_opt4", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s5_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u24_s5_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u24_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s5_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u24_s5_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u24_s5_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u24_s5_p1_q3_pc2_opt4", "kelas / rombongan", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u24_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s5_p1_q3_1", "教", "jiāo", "mengajar"),
            MatchPairItem("u24_s5_p1_q3_2", "懂", "dǒng", "mengerti / paham"),
            MatchPairItem("u24_s5_p1_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s5_p1_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengajar",
        sentenceWithBlank = "教 (________)",
        targetHanzi = "教",
        targetPinyin = "jiāo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "教"
    ),
    Exercise(
        id = "u24_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengerti / paham",
        sentenceWithBlank = "懂 (________)",
        targetHanzi = "懂",
        targetPinyin = "dǒng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "懂"
    ),
    Exercise(
        id = "u24_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 老师 教 我们 汉语",
        targetPinyin = "Wáng lǎoshī jiāo wǒmen Hànyǔ",
        targetTranslation = "Guru Wang mengajar kami bahasa Mandarin.",
        options = listOf(
            "Guru Wang mengajar kami bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru Wang mengajar kami bahasa Mandarin.",
        audioToSpeak = "王老师教我们汉语。"
    ),
    Exercise(
        id = "u24_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 语法 我 懂 了",
        targetPinyin = "Zhègè yǔfǎ wǒ dǒng le",
        targetTranslation = "Tata bahasa ini saya sudah paham.",
        options = listOf(
            "Tata bahasa ini saya sudah paham.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tata bahasa ini saya sudah paham.",
        audioToSpeak = "这个语法我懂了。"
    ),
    Exercise(
        id = "u24_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "王 老师 教 我们 汉语",
        targetPinyin = "Wáng lǎoshī jiāo wǒmen Hànyǔ",
        targetTranslation = "Guru Wang mengajar kami bahasa Mandarin.",
        sentenceWithBlank = "Guru Wang ________ kami bahasa Mandarin.",
        options = listOf("ruang kelas", "SMA", "mengajar", "kelas"),
        correctAnswer = "mengajar",
        audioToSpeak = "王老师教我们汉语。"
    ),
    Exercise(
        id = "u24_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru Wang mengajar kami bahasa Mandarin.",
        targetHanzi = "王 老师 教 我们 汉语",
        targetPinyin = "Wáng lǎoshī jiāo wǒmen Hànyǔ",
        wordChips = listOf("老师:lǎoshī", "王:Wáng", "教:jiāo", "汉语:Hànyǔ", "我们:wǒmen"),
        correctAnswer = "王,老师,教,我们,汉语",
        illustrationRes = 0,
        audioToSpeak = "王老师教我们汉语。"
    ),
    Exercise(
        id = "u24_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tata bahasa ini saya sudah paham.",
        targetHanzi = "这个 语法 我 懂 了",
        targetPinyin = "Zhègè yǔfǎ wǒ dǒng le",
        wordChips = listOf("懂:dǒng", "了:le", "我:wǒ", "这个:Zhègè", "语法:yǔfǎ"),
        correctAnswer = "这个,语法,我,懂,了",
        audioToSpeak = "这个语法我懂了。"
    )
)

val bab24Stage5Part2Exercises = listOf(
    Exercise(
        id = "u24_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教",
        targetPinyin = "jiāo",
        targetTranslation = "mengajar",
        correctAnswer = "mengajar",
        audioToSpeak = "教",
        pictureOptions = listOf(
            PictureOption("u24_s5_p2_p1_1", "mengajar", "", R.drawable.art_person_guru, true),
            PictureOption("u24_s5_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u24_s5_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u24_s5_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懂",
        targetPinyin = "dǒng",
        targetTranslation = "mengerti / paham",
        correctAnswer = "mengerti / paham",
        audioToSpeak = "懂",
        pictureOptions = listOf(
            PictureOption("u24_s5_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u24_s5_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u24_s5_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u24_s5_p2_p2_1", "mengerti / paham", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u24_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s5_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u24_s5_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u24_s5_p2_q3_pc1_opt2", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s5_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u24_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s5_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u24_s5_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u24_s5_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u24_s5_p2_q3_pc2_opt4", "kelas / rombongan", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u24_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s5_p2_q3_1", "教", "jiāo", "mengajar"),
            MatchPairItem("u24_s5_p2_q3_2", "懂", "dǒng", "mengerti / paham"),
            MatchPairItem("u24_s5_p2_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s5_p2_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengajar",
        sentenceWithBlank = "教 (________)",
        targetHanzi = "教",
        targetPinyin = "jiāo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "教"
    ),
    Exercise(
        id = "u24_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengerti / paham",
        sentenceWithBlank = "懂 (________)",
        targetHanzi = "懂",
        targetPinyin = "dǒng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "懂"
    ),
    Exercise(
        id = "u24_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "李老师 教得很 清楚 大家 一听 就懂",
        targetPinyin = "Lǐlǎoshī jiāodehěn qīngchu dàjiā yìtīng jiùdǒng",
        targetTranslation = "Guru Li mengajar sangat jelas, semua langsung paham.",
        options = listOf(
            "Guru Li mengajar sangat jelas, semua langsung paham.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru Li mengajar sangat jelas, semua langsung paham.",
        audioToSpeak = "李老师教得很清楚大家一听就懂。"
    ),
    Exercise(
        id = "u24_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 有没 听懂的 地方请 随时 举手",
        targetPinyin = "Rúguǒ yǒuméi tīngdǒngde dìfangqǐng suíshí jǔshǒu",
        targetTranslation = "Kalau ada bagian yang belum dipahami silakan angkat tangan.",
        options = listOf(
            "Kalau ada bagian yang belum dipahami silakan angkat tangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau ada bagian yang belum dipahami silakan angkat tangan.",
        audioToSpeak = "如果有没听懂的地方请随时举手。"
    ),
    Exercise(
        id = "u24_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "李老师 教得很 清楚 大家 一听 就懂",
        targetPinyin = "Lǐlǎoshī jiāodehěn qīngchu dàjiā yìtīng jiùdǒng",
        targetTranslation = "Guru Li mengajar sangat jelas, semua langsung paham.",
        sentenceWithBlank = "Guru Li ________ sangat jelas, semua langsung paham.",
        options = listOf("kelas", "SMA", "ruang kelas", "mengajar"),
        correctAnswer = "mengajar",
        audioToSpeak = "李老师教得很清楚大家一听就懂。"
    ),
    Exercise(
        id = "u24_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru Li mengajar sangat jelas, semua langsung paham.",
        targetHanzi = "李老师 教得很 清楚 大家 一听 就懂",
        targetPinyin = "Lǐlǎoshī jiāodehěn qīngchu dàjiā yìtīng jiùdǒng",
        wordChips = listOf("李老师:Lǐlǎoshī", "一听:yìtīng", "大家:dàjiā", "教得很:jiāodehěn", "就懂:jiùdǒng", "清楚:qīngchu"),
        correctAnswer = "李老师,教得很,清楚,大家,一听,就懂",
        illustrationRes = 0,
        audioToSpeak = "李老师教得很清楚大家一听就懂。"
    ),
    Exercise(
        id = "u24_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau ada bagian yang belum dipahami silakan angkat tangan.",
        targetHanzi = "如果 有没 听懂的 地方请 随时 举手",
        targetPinyin = "Rúguǒ yǒuméi tīngdǒngde dìfangqǐng suíshí jǔshǒu",
        wordChips = listOf("如果:Rúguǒ", "地方请:dìfangqǐng", "举手:jǔshǒu", "听懂的:tīngdǒngde", "有没:yǒuméi", "随时:suíshí"),
        correctAnswer = "如果,有没,听懂的,地方请,随时,举手",
        audioToSpeak = "如果有没听懂的地方请随时举手。"
    )
)
