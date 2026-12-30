package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 17 - Stage 3: Anak Laki-laki & Perempuan
 * Kosakata: 男孩儿 (nánháiér), 女孩儿 (nǚháiér)
 */

val bab17Stage3Part1Exercises = listOf(
    Exercise(
        id = "u17_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那个男孩儿很活泼",
        targetPinyin = "Nàge nánháiér hěn huópō",
        targetTranslation = "Anak laki-laki itu sangat aktif.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("活泼:huópō", "很:hěn", "男孩儿:nánháiér", "那个:Nàge"),
        correctAnswer = "那个,男孩儿,很,活泼",
        audioToSpeak = "那个男孩儿很活泼。"
    ),
    Exercise(
        id = "u17_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个女孩儿爱画画",
        targetPinyin = "Zhège nǚháiér ài huàhuà",
        targetTranslation = "Anak perempuan ini suka melukis.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("画画:huàhuà", "女孩儿:nǚháiér", "这个:Zhège", "爱:ài"),
        correctAnswer = "这个,女孩儿,爱,画画",
        audioToSpeak = "这个女孩儿爱画画。"
    ),
    Exercise(
        id = "u17_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那个男孩儿很活泼",
        targetPinyin = "Nàge nánháiér hěn huópō",
        targetTranslation = "Anak laki-laki itu sangat aktif.",
        sentenceWithBlank = "____ 男孩儿 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那个:Nàge", "活泼:huópō", "很:hěn", "男孩儿:nánháiér"),
        correctAnswer = "那个,活泼",
        audioToSpeak = "那个男孩儿很活泼。"
    ),
    Exercise(
        id = "u17_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个女孩儿爱画画",
        targetPinyin = "Zhège nǚháiér ài huàhuà",
        targetTranslation = "Anak perempuan ini suka melukis.",
        sentenceWithBlank = "____ 女孩儿 爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "画画:huàhuà", "女孩儿:nǚháiér", "爱:ài"),
        correctAnswer = "这个,画画",
        audioToSpeak = "这个女孩儿爱画画。"
    ),
    Exercise(
        id = "u17_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男孩儿",
        targetPinyin = "nánháiér",
        targetTranslation = "anak laki-laki",
        correctAnswer = "anak laki-laki",
        audioToSpeak = "男孩儿",
        pictureOptions = listOf(
            PictureOption("u17_s3_p1_p1_1", "anak laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u17_s3_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u17_s3_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u17_s3_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u17_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女孩儿",
        targetPinyin = "nǚháiér",
        targetTranslation = "anak perempuan",
        correctAnswer = "anak perempuan",
        audioToSpeak = "女孩儿",
        pictureOptions = listOf(
            PictureOption("u17_s3_p1_p2_1", "anak perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u17_s3_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u17_s3_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u17_s3_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u17_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s3_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u17_s3_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u17_s3_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u17_s3_p1_q3_pc1_opt1", "kakek", "", R.drawable.art_fam_grandfather, true)
        )
    ),
    Exercise(
        id = "u17_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s3_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u17_s3_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u17_s3_p1_q3_pc2_opt2", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s3_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u17_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s3_p1_q3_1", "男孩儿", "nánháiér", "anak laki-laki"),
            MatchPairItem("u17_s3_p1_q3_2", "女孩儿", "nǚháiér", "anak perempuan"),
            MatchPairItem("u17_s3_p1_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s3_p1_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak laki-laki",
        sentenceWithBlank = "男孩儿 (________)",
        targetHanzi = "男孩儿",
        targetPinyin = "nánháiér",
        correctAnswer = "nanhaier",
        keyboardKeys = listOf("n", "a", "h", "i", "e", "r", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "男孩儿"
    ),
    Exercise(
        id = "u17_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak perempuan",
        sentenceWithBlank = "女孩儿 (________)",
        targetHanzi = "女孩儿",
        targetPinyin = "nǚháiér",
        correctAnswer = "nvhaier",
        keyboardKeys = listOf("n", "v", "h", "a", "i", "e", "r", "o", "u", "b", "d", "g"),
        audioToSpeak = "女孩儿"
    ),
    Exercise(
        id = "u17_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那个 男孩儿 很 活泼",
        targetPinyin = "Nàge nánháiér hěn huópō",
        targetTranslation = "Anak laki-laki itu sangat aktif.",
        options = listOf(
            "Anak laki-laki itu sangat aktif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak laki-laki itu sangat aktif.",
        audioToSpeak = "那个男孩儿很活泼。"
    ),
    Exercise(
        id = "u17_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 女孩儿 爱 画画",
        targetPinyin = "Zhège nǚháiér ài huàhuà",
        targetTranslation = "Anak perempuan ini suka melukis.",
        options = listOf(
            "Anak perempuan ini suka melukis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak perempuan ini suka melukis.",
        audioToSpeak = "这个女孩儿爱画画。"
    ),
    Exercise(
        id = "u17_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "那个 男孩儿 很 活泼",
        targetPinyin = "Nàge nánháiér hěn huópō",
        targetTranslation = "Anak laki-laki itu sangat aktif.",
        sentenceWithBlank = "________ itu sangat aktif.",
        options = listOf("kakek", "suami", "nenek", "anak laki-laki"),
        correctAnswer = "anak laki-laki",
        audioToSpeak = "那个男孩儿很活泼。"
    ),
    Exercise(
        id = "u17_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak laki-laki itu sangat aktif.",
        targetHanzi = "那个 男孩儿 很 活泼",
        targetPinyin = "Nàge nánháiér hěn huópō",
        wordChips = listOf("活泼:huópō", "很:hěn", "男孩儿:nánháiér", "那个:Nàge"),
        correctAnswer = "那个,男孩儿,很,活泼",
        illustrationRes = 0,
        audioToSpeak = "那个男孩儿很活泼。"
    ),
    Exercise(
        id = "u17_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak perempuan ini suka melukis.",
        targetHanzi = "这个 女孩儿 爱 画画",
        targetPinyin = "Zhège nǚháiér ài huàhuà",
        wordChips = listOf("画画:huàhuà", "女孩儿:nǚháiér", "这个:Zhège", "爱:ài"),
        correctAnswer = "这个,女孩儿,爱,画画",
        audioToSpeak = "这个女孩儿爱画画。"
    )
)

val bab17Stage3Part2Exercises = listOf(
    Exercise(
        id = "u17_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男孩儿",
        targetPinyin = "nánháiér",
        targetTranslation = "anak laki-laki",
        correctAnswer = "anak laki-laki",
        audioToSpeak = "男孩儿",
        pictureOptions = listOf(
            PictureOption("u17_s3_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u17_s3_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u17_s3_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u17_s3_p2_p1_1", "anak laki-laki", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u17_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女孩儿",
        targetPinyin = "nǚháiér",
        targetTranslation = "anak perempuan",
        correctAnswer = "anak perempuan",
        audioToSpeak = "女孩儿",
        pictureOptions = listOf(
            PictureOption("u17_s3_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u17_s3_p2_p2_1", "anak perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u17_s3_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u17_s3_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u17_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s3_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u17_s3_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u17_s3_p2_q3_pc1_opt4", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s3_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u17_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s3_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u17_s3_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u17_s3_p2_q3_pc2_opt3", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s3_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u17_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s3_p2_q3_1", "男孩儿", "nánháiér", "anak laki-laki"),
            MatchPairItem("u17_s3_p2_q3_2", "女孩儿", "nǚháiér", "anak perempuan"),
            MatchPairItem("u17_s3_p2_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s3_p2_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak laki-laki",
        sentenceWithBlank = "男孩儿 (________)",
        targetHanzi = "男孩儿",
        targetPinyin = "nánháiér",
        correctAnswer = "nanhaier",
        keyboardKeys = listOf("n", "a", "h", "i", "e", "r", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "男孩儿"
    ),
    Exercise(
        id = "u17_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak perempuan",
        sentenceWithBlank = "女孩儿 (________)",
        targetHanzi = "女孩儿",
        targetPinyin = "nǚháiér",
        correctAnswer = "nvhaier",
        keyboardKeys = listOf("n", "v", "h", "a", "i", "e", "r", "o", "u", "b", "d", "g"),
        audioToSpeak = "女孩儿"
    ),
    Exercise(
        id = "u17_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "操场上 踢球 的 男孩儿 是我 弟弟",
        targetPinyin = "Cāochǎngshàng tīqiú de nánháiér shìwǒ dìdi",
        targetTranslation = "Anak laki-laki yang main bola di lapangan itu adik saya.",
        options = listOf(
            "Anak laki-laki yang main bola di lapangan itu adik saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak laki-laki yang main bola di lapangan itu adik saya.",
        audioToSpeak = "操场上踢球的男孩儿是我弟弟。"
    ),
    Exercise(
        id = "u17_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那个穿 红裙子 的 女孩儿 很 可爱",
        targetPinyin = "Nàgechuān hóngqúnzi de nǚháiér hěn kěài",
        targetTranslation = "Anak perempuan bergaun merah itu sangat manis.",
        options = listOf(
            "Anak perempuan bergaun merah itu sangat manis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak perempuan bergaun merah itu sangat manis.",
        audioToSpeak = "那个穿红裙子的女孩儿很可爱。"
    ),
    Exercise(
        id = "u17_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "操场上 踢球 的 男孩儿 是我 弟弟",
        targetPinyin = "Cāochǎngshàng tīqiú de nánháiér shìwǒ dìdi",
        targetTranslation = "Anak laki-laki yang main bola di lapangan itu adik saya.",
        sentenceWithBlank = "________ yang main bola di lapangan itu adik saya.",
        options = listOf("nenek", "kakek", "anak laki-laki", "suami"),
        correctAnswer = "anak laki-laki",
        audioToSpeak = "操场上踢球的男孩儿是我弟弟。"
    ),
    Exercise(
        id = "u17_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak laki-laki yang main bola di lapangan itu adik saya.",
        targetHanzi = "操场上 踢球 的 男孩儿 是我 弟弟",
        targetPinyin = "Cāochǎngshàng tīqiú de nánháiér shìwǒ dìdi",
        wordChips = listOf("的:de", "操场上:Cāochǎngshàng", "男孩儿:nánháiér", "弟弟:dìdi", "是我:shìwǒ", "踢球:tīqiú"),
        correctAnswer = "操场上,踢球,的,男孩儿,是我,弟弟",
        illustrationRes = 0,
        audioToSpeak = "操场上踢球的男孩儿是我弟弟。"
    ),
    Exercise(
        id = "u17_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak perempuan bergaun merah itu sangat manis.",
        targetHanzi = "那个穿 红裙子 的 女孩儿 很 可爱",
        targetPinyin = "Nàgechuān hóngqúnzi de nǚháiér hěn kěài",
        wordChips = listOf("红裙子:hóngqúnzi", "的:de", "女孩儿:nǚháiér", "很:hěn", "可爱:kěài", "那个穿:Nàgechuān"),
        correctAnswer = "那个穿,红裙子,的,女孩儿,很,可爱",
        audioToSpeak = "那个穿红裙子的女孩儿很可爱。"
    )
)
