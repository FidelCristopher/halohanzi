package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 5: Ratusan & Ribuan
 * Kosakata: 百 (bǎi), 千 (qiān)
 */

val bab3Stage5Part1Exercises = listOf(
    Exercise(
        id = "u3_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件一百块",
        targetPinyin = "Zhè jiàn yì bǎi kuài",
        targetTranslation = "Baju ini seratus yuan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yì", "块:kuài", "这:Zhè", "百:bǎi", "件:jiàn"),
        correctAnswer = "这,件,一,百,块",
        audioToSpeak = "这件一百块。"
    ),
    Exercise(
        id = "u3_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这台电脑三千",
        targetPinyin = "Zhè tái diànnǎo sān qiān",
        targetTranslation = "Komputer ini tiga ribu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("台:tái", "这:Zhè", "三:sān", "千:qiān", "电脑:diànnǎo"),
        correctAnswer = "这,台,电脑,三,千",
        audioToSpeak = "这台电脑三千。"
    ),
    Exercise(
        id = "u3_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件一百块",
        targetPinyin = "Zhè jiàn yì bǎi kuài",
        targetTranslation = "Baju ini seratus yuan.",
        sentenceWithBlank = "____ 件 一 百 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "块:kuài", "一:yì", "百:bǎi"),
        correctAnswer = "这,块",
        audioToSpeak = "这件一百块。"
    ),
    Exercise(
        id = "u3_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这台电脑三千",
        targetPinyin = "Zhè tái diànnǎo sān qiān",
        targetTranslation = "Komputer ini tiga ribu.",
        sentenceWithBlank = "____ 台 电脑 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "千:qiān", "台:tái", "三:sān"),
        correctAnswer = "这,千",
        audioToSpeak = "这台电脑三千。"
    ),
    Exercise(
        id = "u3_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "百",
        targetPinyin = "bǎi",
        targetTranslation = "ratus",
        correctAnswer = "ratus",
        audioToSpeak = "百",
        pictureOptions = listOf(
            PictureOption("u3_s5_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u3_s5_p1_p1_1", "ratus", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s5_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u3_s5_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u3_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千",
        targetPinyin = "qiān",
        targetTranslation = "ribu",
        correctAnswer = "ribu",
        audioToSpeak = "千",
        pictureOptions = listOf(
            PictureOption("u3_s5_p1_p2_1", "ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s5_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u3_s5_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u3_s5_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u3_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s5_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u3_s5_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u3_s5_p1_q3_pc1_opt4", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s5_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u3_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s5_p1_q3_pc2_opt1", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s5_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u3_s5_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u3_s5_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u3_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s5_p1_q3_1", "百", "bǎi", "ratus"),
            MatchPairItem("u3_s5_p1_q3_2", "千", "qiān", "ribu"),
            MatchPairItem("u3_s5_p1_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s5_p1_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ratus",
        sentenceWithBlank = "百 (________)",
        targetHanzi = "百",
        targetPinyin = "bǎi",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "百"
    ),
    Exercise(
        id = "u3_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ribu",
        sentenceWithBlank = "千 (________)",
        targetHanzi = "千",
        targetPinyin = "qiān",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "千"
    ),
    Exercise(
        id = "u3_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 一 百 块",
        targetPinyin = "Zhè jiàn yì bǎi kuài",
        targetTranslation = "Baju ini seratus yuan.",
        options = listOf(
            "Baju ini seratus yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baju ini seratus yuan.",
        audioToSpeak = "这件一百块。"
    ),
    Exercise(
        id = "u3_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 电脑 三 千",
        targetPinyin = "Zhè tái diànnǎo sān qiān",
        targetTranslation = "Komputer ini tiga ribu.",
        options = listOf(
            "Komputer ini tiga ribu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komputer ini tiga ribu.",
        audioToSpeak = "这台电脑三千。"
    ),
    Exercise(
        id = "u3_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 件 一 百 块",
        targetPinyin = "Zhè jiàn yì bǎi kuài",
        targetTranslation = "Baju ini seratus yuan.",
        sentenceWithBlank = "Baju ini se________ yuan.",
        options = listOf("dua", "ratus", "tiga", "satu"),
        correctAnswer = "ratus",
        audioToSpeak = "这件一百块。"
    ),
    Exercise(
        id = "u3_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baju ini seratus yuan.",
        targetHanzi = "这 件 一 百 块",
        targetPinyin = "Zhè jiàn yì bǎi kuài",
        wordChips = listOf("一:yì", "块:kuài", "这:Zhè", "百:bǎi", "件:jiàn"),
        correctAnswer = "这,件,一,百,块",
        illustrationRes = 0,
        audioToSpeak = "这件一百块。"
    ),
    Exercise(
        id = "u3_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Komputer ini tiga ribu.",
        targetHanzi = "这 台 电脑 三 千",
        targetPinyin = "Zhè tái diànnǎo sān qiān",
        wordChips = listOf("台:tái", "这:Zhè", "三:sān", "千:qiān", "电脑:diànnǎo"),
        correctAnswer = "这,台,电脑,三,千",
        audioToSpeak = "这台电脑三千。"
    )
)

val bab3Stage5Part2Exercises = listOf(
    Exercise(
        id = "u3_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "百",
        targetPinyin = "bǎi",
        targetTranslation = "ratus",
        correctAnswer = "ratus",
        audioToSpeak = "百",
        pictureOptions = listOf(
            PictureOption("u3_s5_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u3_s5_p2_p1_1", "ratus", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s5_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u3_s5_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u3_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千",
        targetPinyin = "qiān",
        targetTranslation = "ribu",
        correctAnswer = "ribu",
        audioToSpeak = "千",
        pictureOptions = listOf(
            PictureOption("u3_s5_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u3_s5_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u3_s5_p2_p2_1", "ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s5_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u3_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s5_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u3_s5_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u3_s5_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u3_s5_p2_q3_pc1_opt1", "satu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s5_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u3_s5_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u3_s5_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u3_s5_p2_q3_pc2_opt3", "dua", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s5_p2_q3_1", "百", "bǎi", "ratus"),
            MatchPairItem("u3_s5_p2_q3_2", "千", "qiān", "ribu"),
            MatchPairItem("u3_s5_p2_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s5_p2_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ratus",
        sentenceWithBlank = "百 (________)",
        targetHanzi = "百",
        targetPinyin = "bǎi",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "百"
    ),
    Exercise(
        id = "u3_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ribu",
        sentenceWithBlank = "千 (________)",
        targetHanzi = "千",
        targetPinyin = "qiān",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "千"
    ),
    Exercise(
        id = "u3_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这双 运动鞋 只卖 两 百 块",
        targetPinyin = "Zhèshuāng yùndòngxié zhǐmài liǎng bǎi kuài",
        targetTranslation = "Sepatu olahraga ini hanya dijual dua ratus yuan.",
        options = listOf(
            "Sepatu olahraga ini hanya dijual dua ratus yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepatu olahraga ini hanya dijual dua ratus yuan.",
        audioToSpeak = "这双运动鞋只卖两百块。"
    ),
    Exercise(
        id = "u3_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 学校 有两 千 名 学生",
        targetPinyin = "Wǒmen xuéxiào yǒuliǎng qiān míng xuéshēng",
        targetTranslation = "Sekolah kami memiliki dua ribu siswa.",
        options = listOf(
            "Sekolah kami memiliki dua ribu siswa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah kami memiliki dua ribu siswa.",
        audioToSpeak = "我们学校有两千名学生。"
    ),
    Exercise(
        id = "u3_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这双 运动鞋 只卖 两 百 块",
        targetPinyin = "Zhèshuāng yùndòngxié zhǐmài liǎng bǎi kuài",
        targetTranslation = "Sepatu olahraga ini hanya dijual dua ratus yuan.",
        sentenceWithBlank = "Sepatu olahraga ini hanya dijual dua ________ yuan.",
        options = listOf("tiga", "satu", "dua", "ratus"),
        correctAnswer = "ratus",
        audioToSpeak = "这双运动鞋只卖两百块。"
    ),
    Exercise(
        id = "u3_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepatu olahraga ini hanya dijual dua ratus yuan.",
        targetHanzi = "这双 运动鞋 只卖 两 百 块",
        targetPinyin = "Zhèshuāng yùndòngxié zhǐmài liǎng bǎi kuài",
        wordChips = listOf("百:bǎi", "两:liǎng", "块:kuài", "只卖:zhǐmài", "运动鞋:yùndòngxié", "这双:Zhèshuāng"),
        correctAnswer = "这双,运动鞋,只卖,两,百,块",
        illustrationRes = 0,
        audioToSpeak = "这双运动鞋只卖两百块。"
    ),
    Exercise(
        id = "u3_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekolah kami memiliki dua ribu siswa.",
        targetHanzi = "我们 学校 有两 千 名 学生",
        targetPinyin = "Wǒmen xuéxiào yǒuliǎng qiān míng xuéshēng",
        wordChips = listOf("千:qiān", "学生:xuéshēng", "我们:Wǒmen", "学校:xuéxiào", "有两:yǒuliǎng", "名:míng"),
        correctAnswer = "我们,学校,有两,千,名,学生",
        audioToSpeak = "我们学校有两千名学生。"
    )
)
