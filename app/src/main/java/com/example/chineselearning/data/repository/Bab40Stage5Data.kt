package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 5: Kamus Karakter, Papan Tulis & PR
 * Kosakata: 字典 (zìdiǎn), 黑板 (hēibǎn), 作业 (zuòyè)
 */

val bab40Stage5Part1Exercises = listOf(
    Exercise(
        id = "u40_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不认识的字查字典",
        targetPinyin = "Búrènshi de zì chá zìdiǎn",
        targetTranslation = "Karakter yang belum dikenal cari di kamus.",
        dialogueSpeakerText = "今晚的作业写完了",
        dialogueSpeakerPinyin = "Jīnwǎn de zuòyè xiěwán le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "字典:zìdiǎn", "查:chá", "不认识:Búrènshi", "字:zì"),
        correctAnswer = "不认识,的,字,查,字典",
        audioToSpeak = "不认识的字查字典。"
    ),
    Exercise(
        id = "u40_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚的作业写完了",
        targetPinyin = "Jīnwǎn de zuòyè xiěwán le",
        targetTranslation = "Tugas PR malam ini sudah selesai ditulis.",
        dialogueSpeakerText = "不认识的字查字典",
        dialogueSpeakerPinyin = "Búrènshi de zì chá zìdiǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今晚:Jīnwǎn", "写完:xiěwán", "的:de", "了:le", "作业:zuòyè"),
        correctAnswer = "今晚,的,作业,写完,了",
        audioToSpeak = "今晚的作业写完了。"
    ),
    Exercise(
        id = "u40_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不认识的字查字典",
        targetPinyin = "Búrènshi de zì chá zìdiǎn",
        targetTranslation = "Karakter yang belum dikenal cari di kamus.",
        sentenceWithBlank = "____ 的 字 查 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不认识:Búrènshi", "字典:zìdiǎn", "的:de", "查:chá"),
        correctAnswer = "不认识,字典",
        audioToSpeak = "不认识的字查字典。"
    ),
    Exercise(
        id = "u40_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚的作业写完了",
        targetPinyin = "Jīnwǎn de zuòyè xiěwán le",
        targetTranslation = "Tugas PR malam ini sudah selesai ditulis.",
        sentenceWithBlank = "____ 的 作业 写完 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "了:le", "写完:xiěwán", "的:de"),
        correctAnswer = "今晚,了",
        audioToSpeak = "今晚的作业写完了。"
    ),
    Exercise(
        id = "u40_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字典",
        targetPinyin = "zìdiǎn",
        targetTranslation = "kamus karakter",
        correctAnswer = "kamus karakter",
        audioToSpeak = "字典",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u40_s5_p1_p1_1", "kamus karakter", "", R.drawable.art_person_single, true),
            PictureOption("u40_s5_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u40_s5_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u40_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        targetTranslation = "papan tulis",
        correctAnswer = "papan tulis",
        audioToSpeak = "黑板",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_p2_1", "papan tulis", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s5_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u40_s5_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u40_s5_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u40_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u40_s5_p1_q3_pc1_opt2", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s5_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u40_s5_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u40_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s5_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u40_s5_p1_q3_pc2_opt4", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s5_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u40_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p1_q3_1", "字典", "zìdiǎn", "kamus karakter"),
            MatchPairItem("u40_s5_p1_q3_2", "黑板", "hēibǎn", "papan tulis"),
            MatchPairItem("u40_s5_p1_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s5_p1_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamus karakter",
        sentenceWithBlank = "字典 (________)",
        targetHanzi = "字典",
        targetPinyin = "zìdiǎn",
        correctAnswer = "zidian",
        keyboardKeys = listOf("z", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "字典"
    ),
    Exercise(
        id = "u40_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "papan tulis",
        sentenceWithBlank = "黑板 (________)",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        correctAnswer = "heiban",
        keyboardKeys = listOf("h", "e", "i", "b", "a", "n", "o", "u", "d", "g", "j", "l"),
        audioToSpeak = "黑板"
    ),
    Exercise(
        id = "u40_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不认识 的 字 查 字典",
        targetPinyin = "Búrènshi de zì chá zìdiǎn",
        targetTranslation = "Karakter yang belum dikenal cari di kamus.",
        options = listOf(
            "Karakter yang belum dikenal cari di kamus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karakter yang belum dikenal cari di kamus.",
        audioToSpeak = "不认识的字查字典。"
    ),
    Exercise(
        id = "u40_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 的 作业 写完 了",
        targetPinyin = "Jīnwǎn de zuòyè xiěwán le",
        targetTranslation = "Tugas PR malam ini sudah selesai ditulis.",
        options = listOf(
            "Tugas PR malam ini sudah selesai ditulis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tugas PR malam ini sudah selesai ditulis.",
        audioToSpeak = "今晚的作业写完了。"
    ),
    Exercise(
        id = "u40_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "不认识 的 字 查 字典",
        targetPinyin = "Búrènshi de zì chá zìdiǎn",
        targetTranslation = "Karakter yang belum dikenal cari di kamus.",
        sentenceWithBlank = "Arti dari 「字典」 adalah ________.",
        options = listOf("kamus karakter", "SMP", "rombongan belajar", "tingkat kelas"),
        correctAnswer = "kamus karakter",
        audioToSpeak = "不认识的字查字典。"
    ),
    Exercise(
        id = "u40_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karakter yang belum dikenal cari di kamus.",
        targetHanzi = "不认识 的 字 查 字典",
        targetPinyin = "Búrènshi de zì chá zìdiǎn",
        wordChips = listOf("的:de", "字典:zìdiǎn", "查:chá", "不认识:Búrènshi", "字:zì"),
        correctAnswer = "不认识,的,字,查,字典",
        illustrationRes = 0,
        audioToSpeak = "不认识的字查字典。"
    ),
    Exercise(
        id = "u40_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tugas PR malam ini sudah selesai ditulis.",
        targetHanzi = "今晚 的 作业 写完 了",
        targetPinyin = "Jīnwǎn de zuòyè xiěwán le",
        wordChips = listOf("今晚:Jīnwǎn", "写完:xiěwán", "的:de", "了:le", "作业:zuòyè"),
        correctAnswer = "今晚,的,作业,写完,了",
        audioToSpeak = "今晚的作业写完了。"
    )
)

val bab40Stage5Part2Exercises = listOf(
    Exercise(
        id = "u40_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        targetTranslation = "papan tulis",
        correctAnswer = "papan tulis",
        audioToSpeak = "黑板",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u40_s5_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u40_s5_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s5_p2_p1_1", "papan tulis", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作业",
        targetPinyin = "zuòyè",
        targetTranslation = "tugas PR",
        correctAnswer = "tugas PR",
        audioToSpeak = "作业",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u40_s5_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u40_s5_p2_p2_1", "tugas PR", "", R.drawable.art_work_clipboard, true),
            PictureOption("u40_s5_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u40_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s5_p2_q3_pc1_opt3", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s5_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u40_s5_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u40_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_q3_pc2_opt2", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s5_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s5_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s5_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u40_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p2_q3_1", "黑板", "hēibǎn", "papan tulis"),
            MatchPairItem("u40_s5_p2_q3_2", "作业", "zuòyè", "tugas PR"),
            MatchPairItem("u40_s5_p2_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s5_p2_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "papan tulis",
        sentenceWithBlank = "黑板 (________)",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        correctAnswer = "heiban",
        keyboardKeys = listOf("h", "e", "i", "b", "a", "n", "o", "u", "d", "g", "j", "l"),
        audioToSpeak = "黑板"
    ),
    Exercise(
        id = "u40_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tugas PR",
        sentenceWithBlank = "作业 (________)",
        targetHanzi = "作业",
        targetPinyin = "zuòyè",
        correctAnswer = "zuoye",
        keyboardKeys = listOf("z", "u", "o", "y", "e", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "作业"
    ),
    Exercise(
        id = "u40_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师在 黑板上 仔细写下 了这 道题的 解题步骤",
        targetPinyin = "Lǎoshīzài hēibǎnshàng zǐxìxiěxià lezhè dàotíde jiětíbùzhòu",
        targetTranslation = "Guru menuliskan langkah penyelesaian soal ini dengan teliti di papan tulis.",
        options = listOf(
            "Guru menuliskan langkah penyelesaian soal ini dengan teliti di papan tulis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru menuliskan langkah penyelesaian soal ini dengan teliti di papan tulis.",
        audioToSpeak = "老师在黑板上仔细写下了这道题的解题步骤。"
    ),
    Exercise(
        id = "u40_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "放学回家 后先认真 完成 作业 再看 课外书",
        targetPinyin = "Fàngxuéhuíjiā hòuxiānrènzhēn wánchéng zuòyè zàikàn kèwàishū",
        targetTranslation = "Pulang sekolah selesaikan dulu PR dengan tekun baru baca buku tambahan.",
        options = listOf(
            "Pulang sekolah selesaikan dulu PR dengan tekun baru baca buku tambahan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pulang sekolah selesaikan dulu PR dengan tekun baru baca buku tambahan.",
        audioToSpeak = "放学回家后先认真完成作业再看课外书。"
    ),
    Exercise(
        id = "u40_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师在 黑板上 仔细写下 了这 道题的 解题步骤",
        targetPinyin = "Lǎoshīzài hēibǎnshàng zǐxìxiěxià lezhè dàotíde jiětíbùzhòu",
        targetTranslation = "Guru menuliskan langkah penyelesaian soal ini dengan teliti di papan tulis.",
        sentenceWithBlank = "Guru menuliskan langkah penyelesaian soal ini dengan teliti di ________.",
        options = listOf("rombongan belajar", "tingkat kelas", "SMP", "papan tulis"),
        correctAnswer = "papan tulis",
        audioToSpeak = "老师在黑板上仔细写下了这道题的解题步骤。"
    ),
    Exercise(
        id = "u40_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menuliskan langkah penyelesaian soal ini dengan teliti di papan tulis.",
        targetHanzi = "老师在 黑板上 仔细写下 了这 道题的 解题步骤",
        targetPinyin = "Lǎoshīzài hēibǎnshàng zǐxìxiěxià lezhè dàotíde jiětíbùzhòu",
        wordChips = listOf("解题步骤:jiětíbùzhòu", "老师在:Lǎoshīzài", "了这:lezhè", "道题的:dàotíde", "仔细写下:zǐxìxiěxià", "黑板上:hēibǎnshàng"),
        correctAnswer = "老师在,黑板上,仔细写下,了这,道题的,解题步骤",
        illustrationRes = 0,
        audioToSpeak = "老师在黑板上仔细写下了这道题的解题步骤。"
    ),
    Exercise(
        id = "u40_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pulang sekolah selesaikan dulu PR dengan tekun baru baca buku tambahan.",
        targetHanzi = "放学回家 后先认真 完成 作业 再看 课外书",
        targetPinyin = "Fàngxuéhuíjiā hòuxiānrènzhēn wánchéng zuòyè zàikàn kèwàishū",
        wordChips = listOf("完成:wánchéng", "后先认真:hòuxiānrènzhēn", "再看:zàikàn", "课外书:kèwàishū", "作业:zuòyè", "放学回家:Fàngxuéhuíjiā"),
        correctAnswer = "放学回家,后先认真,完成,作业,再看,课外书",
        audioToSpeak = "放学回家后先认真完成作业再看课外书。"
    )
)
