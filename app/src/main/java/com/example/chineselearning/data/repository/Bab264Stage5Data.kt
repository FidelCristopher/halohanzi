package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 264 - Stage 5: Menengadah, Jejak Kaki & Menikah
 * Kosakata: 仰 (yǎng), 脚印 (jiǎoyìn), 嫁 (jià)
 */

val bab264Stage5Part1Exercises = listOf(
    Exercise(
        id = "u264_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仰",
        targetPinyin = "yǎng",
        targetTranslation = "menengadah / melihat ke atas",
        correctAnswer = "menengadah / melihat ke atas",
        audioToSpeak = "仰",
        pictureOptions = listOf(
            PictureOption("u264_s5_p1_p1_1", "menengadah / melihat ke atas", "", R.drawable.art_pos_up, true),
            PictureOption("u264_s5_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u264_s5_p1_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u264_s5_p1_p1_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u264_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚印",
        targetPinyin = "jiǎoyìn",
        targetTranslation = "jejak kaki",
        correctAnswer = "jejak kaki",
        audioToSpeak = "脚印",
        pictureOptions = listOf(
            PictureOption("u264_s5_p1_p2_1", "jejak kaki", "", R.drawable.art_search_magnifier, true),
            PictureOption("u264_s5_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u264_s5_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u264_s5_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u264_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s5_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u264_s5_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u264_s5_p1_q3_pc1_opt3", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u264_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s5_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u264_s5_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u264_s5_p1_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u264_s5_p1_q3_pc2_opt4", "keyakinan teguh", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u264_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s5_p1_q3_1", "仰", "yǎng", "menengadah / melihat ke atas"),
            MatchPairItem("u264_s5_p1_q3_2", "脚印", "jiǎoyìn", "jejak kaki"),
            MatchPairItem("u264_s5_p1_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s5_p1_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menengadah / melihat ke atas",
        sentenceWithBlank = "仰 (________)",
        targetHanzi = "仰",
        targetPinyin = "yǎng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "仰"
    ),
    Exercise(
        id = "u264_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jejak kaki",
        sentenceWithBlank = "脚印 (________)",
        targetHanzi = "脚印",
        targetPinyin = "jiǎoyìn",
        correctAnswer = "jiaoyin",
        keyboardKeys = listOf("j", "i", "a", "o", "y", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "脚印"
    ),
    Exercise(
        id = "u264_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜晚 我们 躺在 草地 上仰 望 满天 繁星",
        targetPinyin = "Yèwǎn wǒmen tǎngzài cǎodì shàngyǎng wàng mǎntiān fánxīng",
        targetTranslation = "Malam hari kami berbaring di rumput menengadah memandang bintang.",
        options = listOf(
            "Malam hari kami berbaring di rumput menengadah memandang bintang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam hari kami berbaring di rumput menengadah memandang bintang.",
        audioToSpeak = "夜晚我们躺在草地上仰望满天繁星。"
    ),
    Exercise(
        id = "u264_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "海边 湿润的 沙滩 上 留下了 一串 脚印",
        targetPinyin = "Hǎibiān shīrùnde shātān shàng liúxiàle yíchuàn jiǎoyìn",
        targetTranslation = "Di pasir pantai yang basah tertinggal serangkaian jejak kaki.",
        options = listOf(
            "Di pasir pantai yang basah tertinggal serangkaian jejak kaki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pasir pantai yang basah tertinggal serangkaian jejak kaki.",
        audioToSpeak = "海边湿润的沙滩上留下了一串脚印。"
    ),
    Exercise(
        id = "u264_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夜晚 我们 躺在 草地 上仰 望 满天 繁星",
        targetPinyin = "Yèwǎn wǒmen tǎngzài cǎodì shàngyǎng wàng mǎntiān fánxīng",
        targetTranslation = "Malam hari kami berbaring di rumput menengadah memandang bintang.",
        sentenceWithBlank = "Malam hari kami berbaring di rumput menengadah memandang bintang. (arti 仰 = ________)",
        options = listOf("keyakinan teguh", "ajaib", "menengadah", "jiwa"),
        correctAnswer = "menengadah",
        audioToSpeak = "夜晚我们躺在草地上仰望满天繁星。"
    ),
    Exercise(
        id = "u264_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam hari kami berbaring di rumput menengadah memandang bintang.",
        targetHanzi = "夜晚 我们 躺在 草地 上仰 望 满天 繁星",
        targetPinyin = "Yèwǎn wǒmen tǎngzài cǎodì shàngyǎng wàng mǎntiān fánxīng",
        wordChips = listOf("望:wàng", "上仰:shàngyǎng", "草地:cǎodì", "夜晚:Yèwǎn", "满天:mǎntiān", "躺在:tǎngzài", "我们:wǒmen", "繁星:fánxīng"),
        correctAnswer = "夜晚,我们,躺在,草地,上仰,望,满天,繁星",
        illustrationRes = 0,
        audioToSpeak = "夜晚我们躺在草地上仰望满天繁星。"
    ),
    Exercise(
        id = "u264_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di pasir pantai yang basah tertinggal serangkaian jejak kaki.",
        targetHanzi = "海边 湿润的 沙滩 上 留下了 一串 脚印",
        targetPinyin = "Hǎibiān shīrùnde shātān shàng liúxiàle yíchuàn jiǎoyìn",
        wordChips = listOf("留下了:liúxiàle", "沙滩:shātān", "脚印:jiǎoyìn", "海边:Hǎibiān", "湿润的:shīrùnde", "上:shàng", "一串:yíchuàn"),
        correctAnswer = "海边,湿润的,沙滩,上,留下了,一串,脚印",
        audioToSpeak = "海边湿润的沙滩上留下了一串脚印。"
    )
)

val bab264Stage5Part2Exercises = listOf(
    Exercise(
        id = "u264_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚印",
        targetPinyin = "jiǎoyìn",
        targetTranslation = "jejak kaki",
        correctAnswer = "jejak kaki",
        audioToSpeak = "脚印",
        pictureOptions = listOf(
            PictureOption("u264_s5_p2_p1_1", "jejak kaki", "", R.drawable.art_search_magnifier, true),
            PictureOption("u264_s5_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u264_s5_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u264_s5_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u264_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嫁",
        targetPinyin = "jià",
        targetTranslation = "menikah (bagi wanita)",
        correctAnswer = "menikah (bagi wanita)",
        audioToSpeak = "嫁",
        pictureOptions = listOf(
            PictureOption("u264_s5_p2_p2_1", "menikah (bagi wanita)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u264_s5_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u264_s5_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u264_s5_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u264_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s5_p2_q3_pc1_opt1", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s5_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u264_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u264_s5_p2_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u264_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s5_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u264_s5_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u264_s5_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u264_s5_p2_q3_pc2_opt4", "keyakinan teguh", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u264_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s5_p2_q3_1", "脚印", "jiǎoyìn", "jejak kaki"),
            MatchPairItem("u264_s5_p2_q3_2", "嫁", "jià", "menikah (bagi wanita)"),
            MatchPairItem("u264_s5_p2_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s5_p2_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jejak kaki",
        sentenceWithBlank = "脚印 (________)",
        targetHanzi = "脚印",
        targetPinyin = "jiǎoyìn",
        correctAnswer = "jiaoyin",
        keyboardKeys = listOf("j", "i", "a", "o", "y", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "脚印"
    ),
    Exercise(
        id = "u264_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikah (bagi wanita)",
        sentenceWithBlank = "嫁 (________)",
        targetHanzi = "嫁",
        targetPinyin = "jià",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "嫁"
    ),
    Exercise(
        id = "u264_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "表姐 去年嫁 给了 一位 温柔 体贴 的 医生",
        targetPinyin = "Biǎojiě qùniánjià gěile yíwèi wēnróu tǐtiē de yīshēng",
        targetTranslation = "Sepupu perempuan tahun lalu menikah dengan seorang dokter yang lembut.",
        options = listOf(
            "Sepupu perempuan tahun lalu menikah dengan seorang dokter yang lembut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepupu perempuan tahun lalu menikah dengan seorang dokter yang lembut.",
        audioToSpeak = "表姐去年嫁给了一位温柔体贴的医生。"
    ),
    Exercise(
        id = "u264_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成长 要 一步 一个 脚印 踏踏实实 往前走",
        targetPinyin = "Chéngzhǎng yào yíbù yígè jiǎoyìn tātāshíshí wǎngqiánzǒu",
        targetTranslation = "Bertumbuh harus selangkah demi selangkah dengan mantap maju ke depan.",
        options = listOf(
            "Bertumbuh harus selangkah demi selangkah dengan mantap maju ke depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bertumbuh harus selangkah demi selangkah dengan mantap maju ke depan.",
        audioToSpeak = "成长要一步一个脚印踏踏实实往前走。"
    ),
    Exercise(
        id = "u264_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "表姐 去年嫁 给了 一位 温柔 体贴 的 医生",
        targetPinyin = "Biǎojiě qùniánjià gěile yíwèi wēnróu tǐtiē de yīshēng",
        targetTranslation = "Sepupu perempuan tahun lalu menikah dengan seorang dokter yang lembut.",
        sentenceWithBlank = "Sepupu perempuan tahun lalu menikah dengan seorang dokter yang lembut. (arti 脚印 = ________)",
        options = listOf("jiwa", "jejak kaki", "keyakinan teguh", "ajaib"),
        correctAnswer = "jejak kaki",
        audioToSpeak = "表姐去年嫁给了一位温柔体贴的医生。"
    ),
    Exercise(
        id = "u264_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepupu perempuan tahun lalu menikah dengan seorang dokter yang lembut.",
        targetHanzi = "表姐 去年嫁 给了 一位 温柔 体贴 的 医生",
        targetPinyin = "Biǎojiě qùniánjià gěile yíwèi wēnróu tǐtiē de yīshēng",
        wordChips = listOf("去年嫁:qùniánjià", "表姐:Biǎojiě", "温柔:wēnróu", "医生:yīshēng", "体贴:tǐtiē", "给了:gěile", "的:de", "一位:yíwèi"),
        correctAnswer = "表姐,去年嫁,给了,一位,温柔,体贴,的,医生",
        illustrationRes = 0,
        audioToSpeak = "表姐去年嫁给了一位温柔体贴的医生。"
    ),
    Exercise(
        id = "u264_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bertumbuh harus selangkah demi selangkah dengan mantap maju ke depan.",
        targetHanzi = "成长 要 一步 一个 脚印 踏踏实实 往前走",
        targetPinyin = "Chéngzhǎng yào yíbù yígè jiǎoyìn tātāshíshí wǎngqiánzǒu",
        wordChips = listOf("往前走:wǎngqiánzǒu", "成长:Chéngzhǎng", "踏踏实实:tātāshíshí", "一个:yígè", "一步:yíbù", "要:yào", "脚印:jiǎoyìn"),
        correctAnswer = "成长,要,一步,一个,脚印,踏踏实实,往前走",
        audioToSpeak = "成长要一步一个脚印踏踏实实往前走。"
    )
)
