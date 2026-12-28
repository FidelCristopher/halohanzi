package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 262 - Stage 3: Jernih, Jelas Tajam & Cerah
 * Kosakata: 清 (qīng), 清晰 (qīngxī), 晴朗 (qínglǎng)
 */

val bab262Stage3Part1Exercises = listOf(
    Exercise(
        id = "u262_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清",
        targetPinyin = "qīng",
        targetTranslation = "jernih / jelas",
        correctAnswer = "jernih / jelas",
        audioToSpeak = "清",
        pictureOptions = listOf(
            PictureOption("u262_s3_p1_p1_1", "jernih / jelas", "", R.drawable.art_two_friends, true),
            PictureOption("u262_s3_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u262_s3_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u262_s3_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u262_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清晰",
        targetPinyin = "qīngxī",
        targetTranslation = "jelas dan tajam",
        correctAnswer = "jelas dan tajam",
        audioToSpeak = "清晰",
        pictureOptions = listOf(
            PictureOption("u262_s3_p1_p2_1", "jelas dan tajam", "", R.drawable.art_time_clock, true),
            PictureOption("u262_s3_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u262_s3_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u262_s3_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u262_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s3_p1_q3_pc1_opt1", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u262_s3_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u262_s3_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u262_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s3_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u262_s3_p1_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u262_s3_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u262_s3_p1_q3_pc2_opt2", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u262_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s3_p1_q3_1", "清", "qīng", "jernih / jelas"),
            MatchPairItem("u262_s3_p1_q3_2", "清晰", "qīngxī", "jelas dan tajam"),
            MatchPairItem("u262_s3_p1_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s3_p1_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jernih / jelas",
        sentenceWithBlank = "清 (________)",
        targetHanzi = "清",
        targetPinyin = "qīng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "清"
    ),
    Exercise(
        id = "u262_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas dan tajam",
        sentenceWithBlank = "清晰 (________)",
        targetHanzi = "清晰",
        targetPinyin = "qīngxī",
        correctAnswer = "qingxi",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "清晰"
    ),
    Exercise(
        id = "u262_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山间 小溪 的 泉水 非常 清能 看见 小鱼",
        targetPinyin = "Shānjiān xiǎoxī de quánshuǐ fēicháng qīngnéng kànjiàn xiǎoyú",
        targetTranslation = "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.",
        options = listOf(
            "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.",
        audioToSpeak = "山间小溪的泉水非常清能看见小鱼。"
    ),
    Exercise(
        id = "u262_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 新 相机 拍 出来的 照片 非常 清晰",
        targetPinyin = "Zhèbù xīn xiàngjī pāi chūláide zhàopiàn fēicháng qīngxī",
        targetTranslation = "Foto yang diambil kamera baru ini sangat jelas dan tajam.",
        options = listOf(
            "Foto yang diambil kamera baru ini sangat jelas dan tajam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Foto yang diambil kamera baru ini sangat jelas dan tajam.",
        audioToSpeak = "这部新相机拍出来的照片非常清晰。"
    ),
    Exercise(
        id = "u262_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "山间 小溪 的 泉水 非常 清能 看见 小鱼",
        targetPinyin = "Shānjiān xiǎoxī de quánshuǐ fēicháng qīngnéng kànjiàn xiǎoyú",
        targetTranslation = "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.",
        sentenceWithBlank = "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat. (arti 清 = ________)",
        options = listOf("jernih", "tertulis", "bahasa ibu", "profil singkat"),
        correctAnswer = "jernih",
        audioToSpeak = "山间小溪的泉水非常清能看见小鱼。"
    ),
    Exercise(
        id = "u262_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.",
        targetHanzi = "山间 小溪 的 泉水 非常 清能 看见 小鱼",
        targetPinyin = "Shānjiān xiǎoxī de quánshuǐ fēicháng qīngnéng kànjiàn xiǎoyú",
        wordChips = listOf("非常:fēicháng", "清能:qīngnéng", "的:de", "泉水:quánshuǐ", "看见:kànjiàn", "小溪:xiǎoxī", "山间:Shānjiān", "小鱼:xiǎoyú"),
        correctAnswer = "山间,小溪,的,泉水,非常,清能,看见,小鱼",
        illustrationRes = 0,
        audioToSpeak = "山间小溪的泉水非常清能看见小鱼。"
    ),
    Exercise(
        id = "u262_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Foto yang diambil kamera baru ini sangat jelas dan tajam.",
        targetHanzi = "这部 新 相机 拍 出来的 照片 非常 清晰",
        targetPinyin = "Zhèbù xīn xiàngjī pāi chūláide zhàopiàn fēicháng qīngxī",
        wordChips = listOf("非常:fēicháng", "清晰:qīngxī", "相机:xiàngjī", "照片:zhàopiàn", "新:xīn", "出来的:chūláide", "这部:Zhèbù", "拍:pāi"),
        correctAnswer = "这部,新,相机,拍,出来的,照片,非常,清晰",
        audioToSpeak = "这部新相机拍出来的照片非常清晰。"
    )
)

val bab262Stage3Part2Exercises = listOf(
    Exercise(
        id = "u262_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清晰",
        targetPinyin = "qīngxī",
        targetTranslation = "jelas dan tajam",
        correctAnswer = "jelas dan tajam",
        audioToSpeak = "清晰",
        pictureOptions = listOf(
            PictureOption("u262_s3_p2_p1_1", "jelas dan tajam", "", R.drawable.art_time_clock, true),
            PictureOption("u262_s3_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u262_s3_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u262_s3_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u262_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晴朗",
        targetPinyin = "qínglǎng",
        targetTranslation = "cerah berawan bersih",
        correctAnswer = "cerah berawan bersih",
        audioToSpeak = "晴朗",
        pictureOptions = listOf(
            PictureOption("u262_s3_p2_p2_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u262_s3_p2_p2_1", "cerah berawan bersih", "", R.drawable.art_clean_bath, true),
            PictureOption("u262_s3_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u262_s3_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u262_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s3_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u262_s3_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u262_s3_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u262_s3_p2_q3_pc1_opt1", "bahasa ibu", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u262_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s3_p2_q3_pc2_opt4", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s3_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u262_s3_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u262_s3_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u262_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s3_p2_q3_1", "清晰", "qīngxī", "jelas dan tajam"),
            MatchPairItem("u262_s3_p2_q3_2", "晴朗", "qínglǎng", "cerah berawan bersih"),
            MatchPairItem("u262_s3_p2_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s3_p2_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas dan tajam",
        sentenceWithBlank = "清晰 (________)",
        targetHanzi = "清晰",
        targetPinyin = "qīngxī",
        correctAnswer = "qingxi",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "清晰"
    ),
    Exercise(
        id = "u262_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerah berawan bersih",
        sentenceWithBlank = "晴朗 (________)",
        targetHanzi = "晴朗",
        targetPinyin = "qínglǎng",
        correctAnswer = "qinglang",
        keyboardKeys = listOf("q", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "晴朗"
    ),
    Exercise(
        id = "u262_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 晴朗 非常 适合 去 郊外 放风筝",
        targetPinyin = "Jīntiān tiānqì qínglǎng fēicháng shìhé qù jiāowài fàngfēngzheng",
        targetTranslation = "Cuaca hari ini cerah, sangat cocok bermain layang-layang di luar kota.",
        options = listOf(
            "Cuaca hari ini cerah, sangat cocok bermain layang-layang di luar kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini cerah, sangat cocok bermain layang-layang di luar kota.",
        audioToSpeak = "今天天气晴朗非常适合去郊外放风筝。"
    ),
    Exercise(
        id = "u262_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 过去 多年 这段 回忆 依然 很 清晰",
        targetPinyin = "Suīrán guòqù duōnián zhèduàn huíyì yīrán hěn qīngxī",
        targetTranslation = "Meski sudah bertahun-tahun berlalu, kenangan ini tetap sangat jelas.",
        options = listOf(
            "Meski sudah bertahun-tahun berlalu, kenangan ini tetap sangat jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski sudah bertahun-tahun berlalu, kenangan ini tetap sangat jelas.",
        audioToSpeak = "虽然过去多年这段回忆依然很清晰。"
    ),
    Exercise(
        id = "u262_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气 晴朗 非常 适合 去 郊外 放风筝",
        targetPinyin = "Jīntiān tiānqì qínglǎng fēicháng shìhé qù jiāowài fàngfēngzheng",
        targetTranslation = "Cuaca hari ini cerah, sangat cocok bermain layang-layang di luar kota.",
        sentenceWithBlank = "Cuaca hari ini cerah, sangat cocok bermain layang-layang di luar kota. (arti 清晰 = ________)",
        options = listOf("tertulis", "bahasa ibu", "jelas dan tajam", "profil singkat"),
        correctAnswer = "jelas dan tajam",
        audioToSpeak = "今天天气晴朗非常适合去郊外放风筝。"
    ),
    Exercise(
        id = "u262_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini cerah, sangat cocok bermain layang-layang di luar kota.",
        targetHanzi = "今天 天气 晴朗 非常 适合 去 郊外 放风筝",
        targetPinyin = "Jīntiān tiānqì qínglǎng fēicháng shìhé qù jiāowài fàngfēngzheng",
        wordChips = listOf("非常:fēicháng", "天气:tiānqì", "去:qù", "今天:Jīntiān", "适合:shìhé", "郊外:jiāowài", "晴朗:qínglǎng", "放风筝:fàngfēngzheng"),
        correctAnswer = "今天,天气,晴朗,非常,适合,去,郊外,放风筝",
        illustrationRes = 0,
        audioToSpeak = "今天天气晴朗非常适合去郊外放风筝。"
    ),
    Exercise(
        id = "u262_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meski sudah bertahun-tahun berlalu, kenangan ini tetap sangat jelas.",
        targetHanzi = "虽然 过去 多年 这段 回忆 依然 很 清晰",
        targetPinyin = "Suīrán guòqù duōnián zhèduàn huíyì yīrán hěn qīngxī",
        wordChips = listOf("清晰:qīngxī", "回忆:huíyì", "很:hěn", "依然:yīrán", "这段:zhèduàn", "多年:duōnián", "虽然:Suīrán", "过去:guòqù"),
        correctAnswer = "虽然,过去,多年,这段,回忆,依然,很,清晰",
        audioToSpeak = "虽然过去多年这段回忆依然很清晰。"
    )
)
