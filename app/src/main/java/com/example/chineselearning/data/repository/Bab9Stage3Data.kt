package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 3: Depan & Di Depan
 * Kosakata: 前 (qián), 前面 (qiánmiàn)
 */

val bab9Stage3Part1Exercises = listOf(
    Exercise(
        id = "u9_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前边是公园",
        targetPinyin = "Qián biān shì gōngyuán",
        targetTranslation = "Di depan adalah taman.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "前:Qián", "边:biān", "公园:gōngyuán"),
        correctAnswer = "前,边,是,公园",
        audioToSpeak = "前边是公园。"
    ),
    Exercise(
        id = "u9_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面有个超市",
        targetPinyin = "Qiánmiàn yǒu gè chāoshì",
        targetTranslation = "Di depan ada sebuah supermarket.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "前面:Qiánmiàn", "个:gè", "超市:chāoshì"),
        correctAnswer = "前面,有,个,超市",
        audioToSpeak = "前面有个超市。"
    ),
    Exercise(
        id = "u9_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前边是公园",
        targetPinyin = "Qián biān shì gōngyuán",
        targetTranslation = "Di depan adalah taman.",
        sentenceWithBlank = "____ 边 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前:Qián", "公园:gōngyuán", "是:shì", "边:biān"),
        correctAnswer = "前,公园",
        audioToSpeak = "前边是公园。"
    ),
    Exercise(
        id = "u9_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面有个超市",
        targetPinyin = "Qiánmiàn yǒu gè chāoshì",
        targetTranslation = "Di depan ada sebuah supermarket.",
        sentenceWithBlank = "____ 有 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "超市:chāoshì", "有:yǒu", "个:gè"),
        correctAnswer = "前面,超市",
        audioToSpeak = "前面有个超市。"
    ),
    Exercise(
        id = "u9_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前",
        targetPinyin = "qián",
        targetTranslation = "depan / sebelum",
        correctAnswer = "depan / sebelum",
        audioToSpeak = "前",
        pictureOptions = listOf(
            PictureOption("u9_s3_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u9_s3_p1_p1_1", "depan / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u9_s3_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u9_s3_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u9_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        targetTranslation = "di depan",
        correctAnswer = "di depan",
        audioToSpeak = "前面",
        pictureOptions = listOf(
            PictureOption("u9_s3_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u9_s3_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u9_s3_p1_p2_1", "di depan", "", R.drawable.art_pos_front, true),
            PictureOption("u9_s3_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u9_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s3_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u9_s3_p1_q3_pc1_opt1", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s3_p1_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u9_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u9_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s3_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u9_s3_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u9_s3_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u9_s3_p1_q3_pc2_opt4", "bawah", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u9_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s3_p1_q3_1", "前", "qián", "depan / sebelum"),
            MatchPairItem("u9_s3_p1_q3_2", "前面", "qiánmiàn", "di depan"),
            MatchPairItem("u9_s3_p1_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s3_p1_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "depan / sebelum",
        sentenceWithBlank = "前 (________)",
        targetHanzi = "前",
        targetPinyin = "qián",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "前"
    ),
    Exercise(
        id = "u9_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di depan",
        sentenceWithBlank = "前面 (________)",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        correctAnswer = "qianmian",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前面"
    ),
    Exercise(
        id = "u9_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前 边 是 公园",
        targetPinyin = "Qián biān shì gōngyuán",
        targetTranslation = "Di depan adalah taman.",
        options = listOf(
            "Di depan adalah taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di depan adalah taman.",
        audioToSpeak = "前边是公园。"
    ),
    Exercise(
        id = "u9_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 有 个 超市",
        targetPinyin = "Qiánmiàn yǒu gè chāoshì",
        targetTranslation = "Di depan ada sebuah supermarket.",
        options = listOf(
            "Di depan ada sebuah supermarket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di depan ada sebuah supermarket.",
        audioToSpeak = "前面有个超市。"
    ),
    Exercise(
        id = "u9_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前 边 是 公园",
        targetPinyin = "Qián biān shì gōngyuán",
        targetTranslation = "Di depan adalah taman.",
        sentenceWithBlank = "Di ________ adalah taman.",
        options = listOf("bawah", "depan", "atas", "dalam"),
        correctAnswer = "depan",
        audioToSpeak = "前边是公园。"
    ),
    Exercise(
        id = "u9_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan adalah taman.",
        targetHanzi = "前 边 是 公园",
        targetPinyin = "Qián biān shì gōngyuán",
        wordChips = listOf("是:shì", "前:Qián", "边:biān", "公园:gōngyuán"),
        correctAnswer = "前,边,是,公园",
        illustrationRes = 0,
        audioToSpeak = "前边是公园。"
    ),
    Exercise(
        id = "u9_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di depan ada sebuah supermarket.",
        targetHanzi = "前面 有 个 超市",
        targetPinyin = "Qiánmiàn yǒu gè chāoshì",
        wordChips = listOf("有:yǒu", "前面:Qiánmiàn", "个:gè", "超市:chāoshì"),
        correctAnswer = "前面,有,个,超市",
        audioToSpeak = "前面有个超市。"
    )
)

val bab9Stage3Part2Exercises = listOf(
    Exercise(
        id = "u9_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前",
        targetPinyin = "qián",
        targetTranslation = "depan / sebelum",
        correctAnswer = "depan / sebelum",
        audioToSpeak = "前",
        pictureOptions = listOf(
            PictureOption("u9_s3_p2_p1_1", "depan / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u9_s3_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u9_s3_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u9_s3_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u9_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        targetTranslation = "di depan",
        correctAnswer = "di depan",
        audioToSpeak = "前面",
        pictureOptions = listOf(
            PictureOption("u9_s3_p2_p2_1", "di depan", "", R.drawable.art_pos_front, true),
            PictureOption("u9_s3_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u9_s3_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u9_s3_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u9_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s3_p2_q3_pc1_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u9_s3_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u9_s3_p2_q3_pc1_opt2", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s3_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u9_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s3_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u9_s3_p2_q3_pc2_opt1", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s3_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u9_s3_p2_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u9_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s3_p2_q3_1", "前", "qián", "depan / sebelum"),
            MatchPairItem("u9_s3_p2_q3_2", "前面", "qiánmiàn", "di depan"),
            MatchPairItem("u9_s3_p2_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s3_p2_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "depan / sebelum",
        sentenceWithBlank = "前 (________)",
        targetHanzi = "前",
        targetPinyin = "qián",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "前"
    ),
    Exercise(
        id = "u9_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di depan",
        sentenceWithBlank = "前面 (________)",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        correctAnswer = "qianmian",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前面"
    ),
    Exercise(
        id = "u9_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请往 前 走 两 百 米",
        targetPinyin = "Qǐngwǎng qián zǒu liǎng bǎi mǐ",
        targetTranslation = "Silakan jalan lurus ke depan dua ratus meter.",
        options = listOf(
            "Silakan jalan lurus ke depan dua ratus meter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan jalan lurus ke depan dua ratus meter.",
        audioToSpeak = "请往前走两百米。"
    ),
    Exercise(
        id = "u9_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 前面 那家 书店 很 大",
        targetPinyin = "Xuéxiào qiánmiàn nàjiā shūdiàn hěn dà",
        targetTranslation = "Toko buku di depan sekolah itu sangat besar.",
        options = listOf(
            "Toko buku di depan sekolah itu sangat besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko buku di depan sekolah itu sangat besar.",
        audioToSpeak = "学校前面那家书店很大。"
    ),
    Exercise(
        id = "u9_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请往 前 走 两 百 米",
        targetPinyin = "Qǐngwǎng qián zǒu liǎng bǎi mǐ",
        targetTranslation = "Silakan jalan lurus ke depan dua ratus meter.",
        sentenceWithBlank = "Silakan jalan lurus ke ________ dua ratus meter.",
        options = listOf("dalam", "bawah", "atas", "depan"),
        correctAnswer = "depan",
        audioToSpeak = "请往前走两百米。"
    ),
    Exercise(
        id = "u9_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan jalan lurus ke depan dua ratus meter.",
        targetHanzi = "请往 前 走 两 百 米",
        targetPinyin = "Qǐngwǎng qián zǒu liǎng bǎi mǐ",
        wordChips = listOf("两:liǎng", "走:zǒu", "百:bǎi", "请往:Qǐngwǎng", "前:qián", "米:mǐ"),
        correctAnswer = "请往,前,走,两,百,米",
        illustrationRes = 0,
        audioToSpeak = "请往前走两百米。"
    ),
    Exercise(
        id = "u9_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko buku di depan sekolah itu sangat besar.",
        targetHanzi = "学校 前面 那家 书店 很 大",
        targetPinyin = "Xuéxiào qiánmiàn nàjiā shūdiàn hěn dà",
        wordChips = listOf("大:dà", "那家:nàjiā", "书店:shūdiàn", "很:hěn", "前面:qiánmiàn", "学校:Xuéxiào"),
        correctAnswer = "学校,前面,那家,书店,很,大",
        audioToSpeak = "学校前面那家书店很大。"
    )
)
