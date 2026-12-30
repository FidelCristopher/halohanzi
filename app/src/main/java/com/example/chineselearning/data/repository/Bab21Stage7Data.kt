package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 7: Ke Sana, Kembali & Pulang
 * Kosakata: 过去 (guòqù), 回来 (huílái), 回去 (huíqù)
 */

val bab21Stage7Part1Exercises = listOf(
    Exercise(
        id = "u21_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我马上过去找你",
        targetPinyin = "Wǒ mǎshàng guòqù zhǎo nǐ",
        targetTranslation = "Saya segera ke sana menemuimu.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "马上:mǎshàng", "找:zhǎo", "过去:guòqù", "我:Wǒ"),
        correctAnswer = "我,马上,过去,找,你",
        audioToSpeak = "我马上过去找你。"
    ),
    Exercise(
        id = "u21_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸六点回来",
        targetPinyin = "Bàba liù diǎn huílái",
        targetTranslation = "Ayah pulang ke sini pukul enam.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("回来:huílái", "点:diǎn", "六:liù", "爸爸:Bàba"),
        correctAnswer = "爸爸,六,点,回来",
        audioToSpeak = "爸爸六点回来。"
    ),
    Exercise(
        id = "u21_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我马上过去找你",
        targetPinyin = "Wǒ mǎshàng guòqù zhǎo nǐ",
        targetTranslation = "Saya segera ke sana menemuimu.",
        sentenceWithBlank = "____ 马上 过去 找 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你:nǐ", "马上:mǎshàng", "找:zhǎo"),
        correctAnswer = "我,你",
        audioToSpeak = "我马上过去找你。"
    ),
    Exercise(
        id = "u21_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸六点回来",
        targetPinyin = "Bàba liù diǎn huílái",
        targetTranslation = "Ayah pulang ke sini pukul enam.",
        sentenceWithBlank = "____ 六 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "回来:huílái", "点:diǎn", "六:liù"),
        correctAnswer = "爸爸,回来",
        audioToSpeak = "爸爸六点回来。"
    ),
    Exercise(
        id = "u21_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        targetTranslation = "ke sana / masa lalu",
        correctAnswer = "ke sana / masa lalu",
        audioToSpeak = "过去",
        pictureOptions = listOf(
            PictureOption("u21_s7_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u21_s7_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u21_s7_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u21_s7_p1_p1_1", "ke sana / masa lalu", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u21_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回来",
        targetPinyin = "huílái",
        targetTranslation = "kembali ke sini",
        correctAnswer = "kembali ke sini",
        audioToSpeak = "回来",
        pictureOptions = listOf(
            PictureOption("u21_s7_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u21_s7_p1_p2_1", "kembali ke sini", "", R.drawable.art_pos_back, true),
            PictureOption("u21_s7_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u21_s7_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u21_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s7_p1_q3_pc1_opt4", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s7_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u21_s7_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u21_s7_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u21_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s7_p1_q3_pc2_opt3", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s7_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u21_s7_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u21_s7_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u21_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s7_p1_q3_1", "过去", "guòqù", "ke sana / masa lalu"),
            MatchPairItem("u21_s7_p1_q3_2", "回来", "huílái", "kembali ke sini"),
            MatchPairItem("u21_s7_p1_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s7_p1_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ke sana / masa lalu",
        sentenceWithBlank = "过去 (________)",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        correctAnswer = "guoqu",
        keyboardKeys = listOf("g", "u", "o", "q", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "过去"
    ),
    Exercise(
        id = "u21_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kembali ke sini",
        sentenceWithBlank = "回来 (________)",
        targetHanzi = "回来",
        targetPinyin = "huílái",
        correctAnswer = "huilai",
        keyboardKeys = listOf("h", "u", "i", "l", "a", "e", "o", "b", "d", "g", "j", "m"),
        audioToSpeak = "回来"
    ),
    Exercise(
        id = "u21_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 马上 过去 找 你",
        targetPinyin = "Wǒ mǎshàng guòqù zhǎo nǐ",
        targetTranslation = "Saya segera ke sana menemuimu.",
        options = listOf(
            "Saya segera ke sana menemuimu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya segera ke sana menemuimu.",
        audioToSpeak = "我马上过去找你。"
    ),
    Exercise(
        id = "u21_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 六 点 回来",
        targetPinyin = "Bàba liù diǎn huílái",
        targetTranslation = "Ayah pulang ke sini pukul enam.",
        options = listOf(
            "Ayah pulang ke sini pukul enam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah pulang ke sini pukul enam.",
        audioToSpeak = "爸爸六点回来。"
    ),
    Exercise(
        id = "u21_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 马上 过去 找 你",
        targetPinyin = "Wǒ mǎshàng guòqù zhǎo nǐ",
        targetTranslation = "Saya segera ke sana menemuimu.",
        sentenceWithBlank = "Saya segera ________ menemuimu.",
        options = listOf("ke sana", "masuk ke sini", "masuk ke sana", "masuk"),
        correctAnswer = "ke sana",
        audioToSpeak = "我马上过去找你。"
    ),
    Exercise(
        id = "u21_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya segera ke sana menemuimu.",
        targetHanzi = "我 马上 过去 找 你",
        targetPinyin = "Wǒ mǎshàng guòqù zhǎo nǐ",
        wordChips = listOf("你:nǐ", "马上:mǎshàng", "找:zhǎo", "过去:guòqù", "我:Wǒ"),
        correctAnswer = "我,马上,过去,找,你",
        illustrationRes = 0,
        audioToSpeak = "我马上过去找你。"
    ),
    Exercise(
        id = "u21_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayah pulang ke sini pukul enam.",
        targetHanzi = "爸爸 六 点 回来",
        targetPinyin = "Bàba liù diǎn huílái",
        wordChips = listOf("回来:huílái", "点:diǎn", "六:liù", "爸爸:Bàba"),
        correctAnswer = "爸爸,六,点,回来",
        audioToSpeak = "爸爸六点回来。"
    )
)

val bab21Stage7Part2Exercises = listOf(
    Exercise(
        id = "u21_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回来",
        targetPinyin = "huílái",
        targetTranslation = "kembali ke sini",
        correctAnswer = "kembali ke sini",
        audioToSpeak = "回来",
        pictureOptions = listOf(
            PictureOption("u21_s7_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u21_s7_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u21_s7_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u21_s7_p2_p1_1", "kembali ke sini", "", R.drawable.art_pos_back, true)
        )
    ),
    Exercise(
        id = "u21_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回去",
        targetPinyin = "huíqù",
        targetTranslation = "pulang / kembali ke sana",
        correctAnswer = "pulang / kembali ke sana",
        audioToSpeak = "回去",
        pictureOptions = listOf(
            PictureOption("u21_s7_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u21_s7_p2_p2_1", "pulang / kembali ke sana", "", R.drawable.art_pos_back, true),
            PictureOption("u21_s7_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u21_s7_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u21_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s7_p2_q3_pc1_opt4", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s7_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u21_s7_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u21_s7_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u21_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s7_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u21_s7_p2_q3_pc2_opt1", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s7_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u21_s7_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u21_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s7_p2_q3_1", "回来", "huílái", "kembali ke sini"),
            MatchPairItem("u21_s7_p2_q3_2", "回去", "huíqù", "pulang / kembali ke sana"),
            MatchPairItem("u21_s7_p2_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s7_p2_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kembali ke sini",
        sentenceWithBlank = "回来 (________)",
        targetHanzi = "回来",
        targetPinyin = "huílái",
        correctAnswer = "huilai",
        keyboardKeys = listOf("h", "u", "i", "l", "a", "e", "o", "b", "d", "g", "j", "m"),
        audioToSpeak = "回来"
    ),
    Exercise(
        id = "u21_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang / kembali ke sana",
        sentenceWithBlank = "回去 (________)",
        targetHanzi = "回去",
        targetPinyin = "huíqù",
        correctAnswer = "huiqu",
        keyboardKeys = listOf("h", "u", "i", "q", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "回去"
    ),
    Exercise(
        id = "u21_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你先等 一下 我拿 完书 就 过去",
        targetPinyin = "Nǐxiānděng yíxià wǒná wánshū jiù guòqù",
        targetTranslation = "Tunggu sebentar, selesai ambil buku saya langsung ke sana.",
        options = listOf(
            "Tunggu sebentar, selesai ambil buku saya langsung ke sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tunggu sebentar, selesai ambil buku saya langsung ke sana.",
        audioToSpeak = "你先等一下我拿完书就过去。"
    ),
    Exercise(
        id = "u21_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天黑了 咱们 赶紧 回去 休息 吧",
        targetPinyin = "Tiānhēile zánmen gǎnjǐn huíqù xiūxi ba",
        targetTranslation = "Hari sudah gelap, yuk cepat pulang istirahat.",
        options = listOf(
            "Hari sudah gelap, yuk cepat pulang istirahat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari sudah gelap, yuk cepat pulang istirahat.",
        audioToSpeak = "天黑了咱们赶紧回去休息吧。"
    ),
    Exercise(
        id = "u21_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你先等 一下 我拿 完书 就 过去",
        targetPinyin = "Nǐxiānděng yíxià wǒná wánshū jiù guòqù",
        targetTranslation = "Tunggu sebentar, selesai ambil buku saya langsung ke sana.",
        sentenceWithBlank = "Arti dari 「回来」 adalah ________.",
        options = listOf("kembali ke sini", "masuk", "masuk ke sana", "masuk ke sini"),
        correctAnswer = "kembali ke sini",
        audioToSpeak = "你先等一下我拿完书就过去。"
    ),
    Exercise(
        id = "u21_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tunggu sebentar, selesai ambil buku saya langsung ke sana.",
        targetHanzi = "你先等 一下 我拿 完书 就 过去",
        targetPinyin = "Nǐxiānděng yíxià wǒná wánshū jiù guòqù",
        wordChips = listOf("过去:guòqù", "一下:yíxià", "你先等:Nǐxiānděng", "完书:wánshū", "我拿:wǒná", "就:jiù"),
        correctAnswer = "你先等,一下,我拿,完书,就,过去",
        illustrationRes = 0,
        audioToSpeak = "你先等一下我拿完书就过去。"
    ),
    Exercise(
        id = "u21_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari sudah gelap, yuk cepat pulang istirahat.",
        targetHanzi = "天黑了 咱们 赶紧 回去 休息 吧",
        targetPinyin = "Tiānhēile zánmen gǎnjǐn huíqù xiūxi ba",
        wordChips = listOf("赶紧:gǎnjǐn", "吧:ba", "休息:xiūxi", "回去:huíqù", "天黑了:Tiānhēile", "咱们:zánmen"),
        correctAnswer = "天黑了,咱们,赶紧,回去,休息,吧",
        audioToSpeak = "天黑了咱们赶紧回去休息吧。"
    )
)
