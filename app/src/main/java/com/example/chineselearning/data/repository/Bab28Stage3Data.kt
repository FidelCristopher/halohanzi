package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 3: Sebegitu & Seperti Itu
 * Kosakata: 那么 (nàme), 那样 (nàyàng)
 */

val bab28Stage3Part1Exercises = listOf(
    Exercise(
        id = "u28_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那么",
        targetPinyin = "nàme",
        targetTranslation = "sebegitu / kalau begitu",
        correctAnswer = "sebegitu / kalau begitu",
        audioToSpeak = "那么",
        pictureOptions = listOf(
            PictureOption("u28_s3_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u28_s3_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u28_s3_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u28_s3_p1_p1_1", "sebegitu / kalau begitu", "", R.drawable.art_gram_pointer_far, true)
        )
    ),
    Exercise(
        id = "u28_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那样",
        targetPinyin = "nàyàng",
        targetTranslation = "seperti itu",
        correctAnswer = "seperti itu",
        audioToSpeak = "那样",
        pictureOptions = listOf(
            PictureOption("u28_s3_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u28_s3_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u28_s3_p1_p2_1", "seperti itu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u28_s3_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u28_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s3_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s3_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u28_s3_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u28_s3_p1_q3_pc1_opt2", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u28_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s3_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u28_s3_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u28_s3_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s3_p1_q3_pc2_opt2", "paling", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u28_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s3_p1_q3_1", "那么", "nàme", "sebegitu / kalau begitu"),
            MatchPairItem("u28_s3_p1_q3_2", "那样", "nàyàng", "seperti itu"),
            MatchPairItem("u28_s3_p1_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s3_p1_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebegitu / kalau begitu",
        sentenceWithBlank = "那么 (________)",
        targetHanzi = "那么",
        targetPinyin = "nàme",
        correctAnswer = "name",
        keyboardKeys = listOf("n", "a", "m", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "那么"
    ),
    Exercise(
        id = "u28_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperti itu",
        sentenceWithBlank = "那样 (________)",
        targetHanzi = "那样",
        targetPinyin = "nàyàng",
        correctAnswer = "nayang",
        keyboardKeys = listOf("n", "a", "y", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "那样"
    ),
    Exercise(
        id = "u28_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 风 那么 大",
        targetPinyin = "Wàimiàn fēng nàme dà",
        targetTranslation = "Angin di luar sebegitu kencang.",
        options = listOf(
            "Angin di luar sebegitu kencang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Angin di luar sebegitu kencang.",
        audioToSpeak = "外面风那么大。"
    ),
    Exercise(
        id = "u28_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "像 那样 做 就 对了",
        targetPinyin = "Xiàng nàyàng zuò jiù duìle",
        targetTranslation = "Lakukan seperti itu sudah benar.",
        options = listOf(
            "Lakukan seperti itu sudah benar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lakukan seperti itu sudah benar.",
        audioToSpeak = "像那样做就对了。"
    ),
    Exercise(
        id = "u28_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面 风 那么 大",
        targetPinyin = "Wàimiàn fēng nàme dà",
        targetTranslation = "Angin di luar sebegitu kencang.",
        sentenceWithBlank = "Angin di luar sebegitu kencang. (arti 那么 = ________)",
        options = listOf("sebegitu", "partikel derajat", "paling", "dibandingkan dengan"),
        correctAnswer = "sebegitu",
        audioToSpeak = "外面风那么大。"
    ),
    Exercise(
        id = "u28_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Angin di luar sebegitu kencang.",
        targetHanzi = "外面 风 那么 大",
        targetPinyin = "Wàimiàn fēng nàme dà",
        wordChips = listOf("外面:Wàimiàn", "大:dà", "风:fēng", "那么:nàme"),
        correctAnswer = "外面,风,那么,大",
        illustrationRes = 0,
        audioToSpeak = "外面风那么大。"
    ),
    Exercise(
        id = "u28_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lakukan seperti itu sudah benar.",
        targetHanzi = "像 那样 做 就 对了",
        targetPinyin = "Xiàng nàyàng zuò jiù duìle",
        wordChips = listOf("对了:duìle", "像:Xiàng", "那样:nàyàng", "做:zuò", "就:jiù"),
        correctAnswer = "像,那样,做,就,对了",
        audioToSpeak = "像那样做就对了。"
    )
)

val bab28Stage3Part2Exercises = listOf(
    Exercise(
        id = "u28_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那么",
        targetPinyin = "nàme",
        targetTranslation = "sebegitu / kalau begitu",
        correctAnswer = "sebegitu / kalau begitu",
        audioToSpeak = "那么",
        pictureOptions = listOf(
            PictureOption("u28_s3_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u28_s3_p2_p1_1", "sebegitu / kalau begitu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u28_s3_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u28_s3_p2_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u28_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那样",
        targetPinyin = "nàyàng",
        targetTranslation = "seperti itu",
        correctAnswer = "seperti itu",
        audioToSpeak = "那样",
        pictureOptions = listOf(
            PictureOption("u28_s3_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u28_s3_p2_p2_1", "seperti itu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u28_s3_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u28_s3_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u28_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s3_p2_q3_pc1_opt3", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s3_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u28_s3_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u28_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u28_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s3_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s3_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u28_s3_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u28_s3_p2_q3_pc2_opt2", "paling", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u28_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s3_p2_q3_1", "那么", "nàme", "sebegitu / kalau begitu"),
            MatchPairItem("u28_s3_p2_q3_2", "那样", "nàyàng", "seperti itu"),
            MatchPairItem("u28_s3_p2_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s3_p2_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebegitu / kalau begitu",
        sentenceWithBlank = "那么 (________)",
        targetHanzi = "那么",
        targetPinyin = "nàme",
        correctAnswer = "name",
        keyboardKeys = listOf("n", "a", "m", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "那么"
    ),
    Exercise(
        id = "u28_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperti itu",
        sentenceWithBlank = "那样 (________)",
        targetHanzi = "那样",
        targetPinyin = "nàyàng",
        correctAnswer = "nayang",
        keyboardKeys = listOf("n", "a", "y", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "那样"
    ),
    Exercise(
        id = "u28_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "既然 你累了 那么 咱们 明天 再聊吧",
        targetPinyin = "Jìrán nǐlèile nàme zánmen míngtiān zàiliáoba",
        targetTranslation = "Kalau kamu sudah lelah, kita lanjut ngobrol besok saja ya.",
        options = listOf(
            "Kalau kamu sudah lelah, kita lanjut ngobrol besok saja ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau kamu sudah lelah, kita lanjut ngobrol besok saja ya.",
        audioToSpeak = "既然你累了那么咱们明天再聊吧。"
    ),
    Exercise(
        id = "u28_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我希望 将来能像 老师 那样 博学 耐心",
        targetPinyin = "Wǒxīwàng jiāngláinéngxiàng lǎoshī nàyàng bóxué nàixīn",
        targetTranslation = "Saya berharap kelak bisa berilmu dan sabar seperti guru.",
        options = listOf(
            "Saya berharap kelak bisa berilmu dan sabar seperti guru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya berharap kelak bisa berilmu dan sabar seperti guru.",
        audioToSpeak = "我希望将来能像老师那样博学耐心。"
    ),
    Exercise(
        id = "u28_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "既然 你累了 那么 咱们 明天 再聊吧",
        targetPinyin = "Jìrán nǐlèile nàme zánmen míngtiān zàiliáoba",
        targetTranslation = "Kalau kamu sudah lelah, kita lanjut ngobrol besok saja ya.",
        sentenceWithBlank = "Kalau kamu sudah lelah, kita lanjut ngobrol besok saja ya. (arti 那么 = ________)",
        options = listOf("dibandingkan dengan", "paling", "sebegitu", "partikel derajat"),
        correctAnswer = "sebegitu",
        audioToSpeak = "既然你累了那么咱们明天再聊吧。"
    ),
    Exercise(
        id = "u28_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau kamu sudah lelah, kita lanjut ngobrol besok saja ya.",
        targetHanzi = "既然 你累了 那么 咱们 明天 再聊吧",
        targetPinyin = "Jìrán nǐlèile nàme zánmen míngtiān zàiliáoba",
        wordChips = listOf("再聊吧:zàiliáoba", "明天:míngtiān", "你累了:nǐlèile", "那么:nàme", "咱们:zánmen", "既然:Jìrán"),
        correctAnswer = "既然,你累了,那么,咱们,明天,再聊吧",
        illustrationRes = 0,
        audioToSpeak = "既然你累了那么咱们明天再聊吧。"
    ),
    Exercise(
        id = "u28_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya berharap kelak bisa berilmu dan sabar seperti guru.",
        targetHanzi = "我希望 将来能像 老师 那样 博学 耐心",
        targetPinyin = "Wǒxīwàng jiāngláinéngxiàng lǎoshī nàyàng bóxué nàixīn",
        wordChips = listOf("老师:lǎoshī", "将来能像:jiāngláinéngxiàng", "耐心:nàixīn", "我希望:Wǒxīwàng", "那样:nàyàng", "博学:bóxué"),
        correctAnswer = "我希望,将来能像,老师,那样,博学,耐心",
        audioToSpeak = "我希望将来能像老师那样博学耐心。"
    )
)
