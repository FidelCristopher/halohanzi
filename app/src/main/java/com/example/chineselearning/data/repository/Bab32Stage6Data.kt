package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 6: Tidak Merdu, Bersih & Kotor
 * Kosakata: 难听 (nántīng), 干净 (gānjìng), 脏 (zāng)
 */

val bab32Stage6Part1Exercises = listOf(
    Exercise(
        id = "u32_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "房间打扫得真干净",
        targetPinyin = "Fángjiān dǎsǎo de zhēn gānjìng",
        targetTranslation = "Kamarnya dibersihkan hingga sangat bersih.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("真:zhēn", "干净:gānjìng", "得:de", "打扫:dǎsǎo", "房间:Fángjiān"),
        correctAnswer = "房间,打扫,得,真,干净",
        audioToSpeak = "房间打扫得真干净。"
    ),
    Exercise(
        id = "u32_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "衣服弄脏了快洗",
        targetPinyin = "Yīfu nòngzāng le kuài xǐ",
        targetTranslation = "Bajunya kena kotor, cepat dicuci.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("弄脏:nòngzāng", "洗:xǐ", "了:le", "衣服:Yīfu", "快:kuài"),
        correctAnswer = "衣服,弄脏,了,快,洗",
        audioToSpeak = "衣服弄脏了快洗。"
    ),
    Exercise(
        id = "u32_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "房间打扫得真干净",
        targetPinyin = "Fángjiān dǎsǎo de zhēn gānjìng",
        targetTranslation = "Kamarnya dibersihkan hingga sangat bersih.",
        sentenceWithBlank = "____ 打扫 得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("房间:Fángjiān", "干净:gānjìng", "真:zhēn", "得:de"),
        correctAnswer = "房间,干净",
        audioToSpeak = "房间打扫得真干净。"
    ),
    Exercise(
        id = "u32_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "衣服弄脏了快洗",
        targetPinyin = "Yīfu nòngzāng le kuài xǐ",
        targetTranslation = "Bajunya kena kotor, cepat dicuci.",
        sentenceWithBlank = "____ 弄脏 了 快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("衣服:Yīfu", "洗:xǐ", "弄脏:nòngzāng", "了:le"),
        correctAnswer = "衣服,洗",
        audioToSpeak = "衣服弄脏了快洗。"
    ),
    Exercise(
        id = "u32_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难听",
        targetPinyin = "nántīng",
        targetTranslation = "tidak enak didengar",
        correctAnswer = "tidak enak didengar",
        audioToSpeak = "难听",
        pictureOptions = listOf(
            PictureOption("u32_s6_p1_p1_1", "tidak enak didengar", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u32_s6_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u32_s6_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u32_s6_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u32_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        targetTranslation = "bersih",
        correctAnswer = "bersih",
        audioToSpeak = "干净",
        pictureOptions = listOf(
            PictureOption("u32_s6_p1_p2_1", "bersih", "", R.drawable.art_clean_bath, true),
            PictureOption("u32_s6_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u32_s6_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u32_s6_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u32_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s6_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u32_s6_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s6_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u32_s6_p1_q3_pc1_opt4", "pendek (tinggi)", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u32_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s6_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u32_s6_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u32_s6_p1_q3_pc2_opt4", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s6_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u32_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s6_p1_q3_1", "难听", "nántīng", "tidak enak didengar"),
            MatchPairItem("u32_s6_p1_q3_2", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s6_p1_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s6_p1_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak enak didengar",
        sentenceWithBlank = "难听 (________)",
        targetHanzi = "难听",
        targetPinyin = "nántīng",
        correctAnswer = "nanting",
        keyboardKeys = listOf("n", "a", "t", "i", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "难听"
    ),
    Exercise(
        id = "u32_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersih",
        sentenceWithBlank = "干净 (________)",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        correctAnswer = "ganjing",
        keyboardKeys = listOf("g", "a", "n", "j", "i", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "干净"
    ),
    Exercise(
        id = "u32_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房间 打扫 得 真 干净",
        targetPinyin = "Fángjiān dǎsǎo de zhēn gānjìng",
        targetTranslation = "Kamarnya dibersihkan hingga sangat bersih.",
        options = listOf(
            "Kamarnya dibersihkan hingga sangat bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamarnya dibersihkan hingga sangat bersih.",
        audioToSpeak = "房间打扫得真干净。"
    ),
    Exercise(
        id = "u32_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "衣服 弄脏 了 快 洗",
        targetPinyin = "Yīfu nòngzāng le kuài xǐ",
        targetTranslation = "Bajunya kena kotor, cepat dicuci.",
        options = listOf(
            "Bajunya kena kotor, cepat dicuci.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bajunya kena kotor, cepat dicuci.",
        audioToSpeak = "衣服弄脏了快洗。"
    ),
    Exercise(
        id = "u32_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "房间 打扫 得 真 干净",
        targetPinyin = "Fángjiān dǎsǎo de zhēn gānjìng",
        targetTranslation = "Kamarnya dibersihkan hingga sangat bersih.",
        sentenceWithBlank = "Arti dari 「难听」 adalah ________.",
        options = listOf("gemuk", "tidak enak didengar", "pendek (tinggi)", "kurus"),
        correctAnswer = "tidak enak didengar",
        audioToSpeak = "房间打扫得真干净。"
    ),
    Exercise(
        id = "u32_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamarnya dibersihkan hingga sangat bersih.",
        targetHanzi = "房间 打扫 得 真 干净",
        targetPinyin = "Fángjiān dǎsǎo de zhēn gānjìng",
        wordChips = listOf("真:zhēn", "干净:gānjìng", "得:de", "打扫:dǎsǎo", "房间:Fángjiān"),
        correctAnswer = "房间,打扫,得,真,干净",
        illustrationRes = 0,
        audioToSpeak = "房间打扫得真干净。"
    ),
    Exercise(
        id = "u32_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bajunya kena kotor, cepat dicuci.",
        targetHanzi = "衣服 弄脏 了 快 洗",
        targetPinyin = "Yīfu nòngzāng le kuài xǐ",
        wordChips = listOf("弄脏:nòngzāng", "洗:xǐ", "了:le", "衣服:Yīfu", "快:kuài"),
        correctAnswer = "衣服,弄脏,了,快,洗",
        audioToSpeak = "衣服弄脏了快洗。"
    )
)

val bab32Stage6Part2Exercises = listOf(
    Exercise(
        id = "u32_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        targetTranslation = "bersih",
        correctAnswer = "bersih",
        audioToSpeak = "干净",
        pictureOptions = listOf(
            PictureOption("u32_s6_p2_p1_1", "bersih", "", R.drawable.art_clean_bath, true),
            PictureOption("u32_s6_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u32_s6_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u32_s6_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u32_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脏",
        targetPinyin = "zāng",
        targetTranslation = "kotor",
        correctAnswer = "kotor",
        audioToSpeak = "脏",
        pictureOptions = listOf(
            PictureOption("u32_s6_p2_p2_1", "kotor", "", R.drawable.art_clean_bath, true),
            PictureOption("u32_s6_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u32_s6_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u32_s6_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u32_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s6_p2_q3_pc1_opt2", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s6_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u32_s6_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u32_s6_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u32_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s6_p2_q3_pc2_opt1", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s6_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u32_s6_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u32_s6_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u32_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s6_p2_q3_1", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s6_p2_q3_2", "脏", "zāng", "kotor"),
            MatchPairItem("u32_s6_p2_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s6_p2_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersih",
        sentenceWithBlank = "干净 (________)",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        correctAnswer = "ganjing",
        keyboardKeys = listOf("g", "a", "n", "j", "i", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "干净"
    ),
    Exercise(
        id = "u32_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kotor",
        sentenceWithBlank = "脏 (________)",
        targetHanzi = "脏",
        targetPinyin = "zāng",
        correctAnswer = "zang",
        keyboardKeys = listOf("z", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "脏"
    ),
    Exercise(
        id = "u32_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "街上 汽车 喇叭 声音 太吵真 难听",
        targetPinyin = "Jiēshàng qìchē lǎba shēngyīn tàichǎozhēn nántīng",
        targetTranslation = "Suara klakson mobil di jalan terlalu bising, tidak enak didengar.",
        options = listOf(
            "Suara klakson mobil di jalan terlalu bising, tidak enak didengar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suara klakson mobil di jalan terlalu bising, tidak enak didengar.",
        audioToSpeak = "街上汽车喇叭声音太吵真难听。"
    ),
    Exercise(
        id = "u32_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持房间 干净 整洁住 起来 心情 更好",
        targetPinyin = "Bǎochífángjiān gānjìng zhěngjiézhù qǐlái xīnqíng gènghǎo",
        targetTranslation = "Menjaga kamar bersih dan rapi membuat suasana hati lebih baik.",
        options = listOf(
            "Menjaga kamar bersih dan rapi membuat suasana hati lebih baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga kamar bersih dan rapi membuat suasana hati lebih baik.",
        audioToSpeak = "保持房间干净整洁住起来心情更好。"
    ),
    Exercise(
        id = "u32_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "街上 汽车 喇叭 声音 太吵真 难听",
        targetPinyin = "Jiēshàng qìchē lǎba shēngyīn tàichǎozhēn nántīng",
        targetTranslation = "Suara klakson mobil di jalan terlalu bising, tidak enak didengar.",
        sentenceWithBlank = "Arti dari 「干净」 adalah ________.",
        options = listOf("gemuk", "pendek (tinggi)", "kurus", "bersih"),
        correctAnswer = "bersih",
        audioToSpeak = "街上汽车喇叭声音太吵真难听。"
    ),
    Exercise(
        id = "u32_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suara klakson mobil di jalan terlalu bising, tidak enak didengar.",
        targetHanzi = "街上 汽车 喇叭 声音 太吵真 难听",
        targetPinyin = "Jiēshàng qìchē lǎba shēngyīn tàichǎozhēn nántīng",
        wordChips = listOf("太吵真:tàichǎozhēn", "声音:shēngyīn", "汽车:qìchē", "街上:Jiēshàng", "喇叭:lǎba", "难听:nántīng"),
        correctAnswer = "街上,汽车,喇叭,声音,太吵真,难听",
        illustrationRes = 0,
        audioToSpeak = "街上汽车喇叭声音太吵真难听。"
    ),
    Exercise(
        id = "u32_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menjaga kamar bersih dan rapi membuat suasana hati lebih baik.",
        targetHanzi = "保持房间 干净 整洁住 起来 心情 更好",
        targetPinyin = "Bǎochífángjiān gānjìng zhěngjiézhù qǐlái xīnqíng gènghǎo",
        wordChips = listOf("起来:qǐlái", "保持房间:Bǎochífángjiān", "心情:xīnqíng", "干净:gānjìng", "整洁住:zhěngjiézhù", "更好:gènghǎo"),
        correctAnswer = "保持房间,干净,整洁住,起来,心情,更好",
        audioToSpeak = "保持房间干净整洁住起来心情更好。"
    )
)
