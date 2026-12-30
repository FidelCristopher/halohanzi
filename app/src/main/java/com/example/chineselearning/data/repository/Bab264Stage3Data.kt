package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 264 - Stage 3: Mengajarkan, Menjelaskan & Pelajaran Hidup
 * Kosakata: 传授 (chuánshòu), 解说 (jiěshuō), 教训 (jiàoxùn)
 */

val bab264Stage3Part1Exercises = listOf(
    Exercise(
        id = "u264_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师傅毫无保留地把手艺传授给徒弟",
        targetPinyin = "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì",
        targetTranslation = "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.",
        dialogueSpeakerText = "这位体育解说员的现场解说非常专业",
        dialogueSpeakerPinyin = "Zhèwèi tǐyù jiěshuōyuán de xiànchǎng jiěshuō fēicháng zhuānyè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("老:Lǎo", "给:gěi", "师傅:shīfu", "毫无保留:háowúbǎoliú", "地把:debǎ", "传授:chuánshòu", "徒弟:túdì", "手艺:shǒuyì"),
        correctAnswer = "老,师傅,毫无保留,地把,手艺,传授,给,徒弟",
        audioToSpeak = "老师傅毫无保留地把手艺传授给徒弟。"
    ),
    Exercise(
        id = "u264_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这位体育解说员的现场解说非常专业",
        targetPinyin = "Zhèwèi tǐyù jiěshuōyuán de xiànchǎng jiěshuō fēicháng zhuānyè",
        targetTranslation = "Ulasan langsung komentator olahraga ini sangat profesional.",
        dialogueSpeakerText = "老师傅毫无保留地把手艺传授给徒弟",
        dialogueSpeakerPinyin = "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("解说:jiěshuō", "专业:zhuānyè", "现场:xiànchǎng", "非常:fēicháng", "的:de", "这位:Zhèwèi", "解说员:jiěshuōyuán", "体育:tǐyù"),
        correctAnswer = "这位,体育,解说员,的,现场,解说,非常,专业",
        audioToSpeak = "这位体育解说员的现场解说非常专业。"
    ),
    Exercise(
        id = "u264_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师傅毫无保留地把手艺传授给徒弟",
        targetPinyin = "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì",
        targetTranslation = "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.",
        sentenceWithBlank = "____ 师傅 毫无保留 地把 手艺 传授 给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老:Lǎo", "徒弟:túdì", "给:gěi", "师傅:shīfu"),
        correctAnswer = "老,徒弟",
        audioToSpeak = "老师傅毫无保留地把手艺传授给徒弟。"
    ),
    Exercise(
        id = "u264_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这位体育解说员的现场解说非常专业",
        targetPinyin = "Zhèwèi tǐyù jiěshuōyuán de xiànchǎng jiěshuō fēicháng zhuānyè",
        targetTranslation = "Ulasan langsung komentator olahraga ini sangat profesional.",
        sentenceWithBlank = "____ 体育 解说员 的 现场 解说 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这位:Zhèwèi", "专业:zhuānyè", "解说:jiěshuō", "现场:xiànchǎng"),
        correctAnswer = "这位,专业",
        audioToSpeak = "这位体育解说员的现场解说非常专业。"
    ),
    Exercise(
        id = "u264_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传授",
        targetPinyin = "chuánshòu",
        targetTranslation = "mewariskan ilmu / mengajarkan",
        correctAnswer = "mewariskan ilmu / mengajarkan",
        audioToSpeak = "传授",
        pictureOptions = listOf(
            PictureOption("u264_s3_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u264_s3_p1_p1_1", "mewariskan ilmu / mengajarkan", "", R.drawable.art_edu_study, true),
            PictureOption("u264_s3_p1_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u264_s3_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u264_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解说",
        targetPinyin = "jiěshuō",
        targetTranslation = "komentator / menjelaskan",
        correctAnswer = "komentator / menjelaskan",
        audioToSpeak = "解说",
        pictureOptions = listOf(
            PictureOption("u264_s3_p1_p2_1", "komentator / menjelaskan", "", R.drawable.art_gram_podium, true),
            PictureOption("u264_s3_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u264_s3_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u264_s3_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u264_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s3_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u264_s3_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u264_s3_p1_q3_pc1_opt3", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s3_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u264_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s3_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u264_s3_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u264_s3_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u264_s3_p1_q3_pc2_opt2", "keyakinan teguh", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u264_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s3_p1_q3_1", "传授", "chuánshòu", "mewariskan ilmu / mengajarkan"),
            MatchPairItem("u264_s3_p1_q3_2", "解说", "jiěshuō", "komentator / menjelaskan"),
            MatchPairItem("u264_s3_p1_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s3_p1_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewariskan ilmu / mengajarkan",
        sentenceWithBlank = "传授 (________)",
        targetHanzi = "传授",
        targetPinyin = "chuánshòu",
        correctAnswer = "chuanshou",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "s", "o", "e", "i", "b", "d", "g"),
        audioToSpeak = "传授"
    ),
    Exercise(
        id = "u264_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komentator / menjelaskan",
        sentenceWithBlank = "解说 (________)",
        targetHanzi = "解说",
        targetPinyin = "jiěshuō",
        correctAnswer = "jieshuo",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "u", "o", "a", "b", "d", "g", "l"),
        audioToSpeak = "解说"
    ),
    Exercise(
        id = "u264_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 师傅 毫无保留 地把 手艺 传授 给 徒弟",
        targetPinyin = "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì",
        targetTranslation = "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.",
        options = listOf(
            "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.",
        audioToSpeak = "老师傅毫无保留地把手艺传授给徒弟。"
    ),
    Exercise(
        id = "u264_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 体育 解说员 的 现场 解说 非常 专业",
        targetPinyin = "Zhèwèi tǐyù jiěshuōyuán de xiànchǎng jiěshuō fēicháng zhuānyè",
        targetTranslation = "Ulasan langsung komentator olahraga ini sangat profesional.",
        options = listOf(
            "Ulasan langsung komentator olahraga ini sangat profesional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ulasan langsung komentator olahraga ini sangat profesional.",
        audioToSpeak = "这位体育解说员的现场解说非常专业。"
    ),
    Exercise(
        id = "u264_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老 师傅 毫无保留 地把 手艺 传授 给 徒弟",
        targetPinyin = "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì",
        targetTranslation = "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.",
        sentenceWithBlank = "Arti dari 「传授」 adalah ________.",
        options = listOf("ajaib", "jiwa", "mewariskan ilmu", "keyakinan teguh"),
        correctAnswer = "mewariskan ilmu",
        audioToSpeak = "老师傅毫无保留地把手艺传授给徒弟。"
    ),
    Exercise(
        id = "u264_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.",
        targetHanzi = "老 师傅 毫无保留 地把 手艺 传授 给 徒弟",
        targetPinyin = "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì",
        wordChips = listOf("老:Lǎo", "给:gěi", "师傅:shīfu", "毫无保留:háowúbǎoliú", "地把:debǎ", "传授:chuánshòu", "徒弟:túdì", "手艺:shǒuyì"),
        correctAnswer = "老,师傅,毫无保留,地把,手艺,传授,给,徒弟",
        illustrationRes = 0,
        audioToSpeak = "老师傅毫无保留地把手艺传授给徒弟。"
    ),
    Exercise(
        id = "u264_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ulasan langsung komentator olahraga ini sangat profesional.",
        targetHanzi = "这位 体育 解说员 的 现场 解说 非常 专业",
        targetPinyin = "Zhèwèi tǐyù jiěshuōyuán de xiànchǎng jiěshuō fēicháng zhuānyè",
        wordChips = listOf("解说:jiěshuō", "专业:zhuānyè", "现场:xiànchǎng", "非常:fēicháng", "的:de", "这位:Zhèwèi", "解说员:jiěshuōyuán", "体育:tǐyù"),
        correctAnswer = "这位,体育,解说员,的,现场,解说,非常,专业",
        audioToSpeak = "这位体育解说员的现场解说非常专业。"
    )
)

val bab264Stage3Part2Exercises = listOf(
    Exercise(
        id = "u264_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解说",
        targetPinyin = "jiěshuō",
        targetTranslation = "komentator / menjelaskan",
        correctAnswer = "komentator / menjelaskan",
        audioToSpeak = "解说",
        pictureOptions = listOf(
            PictureOption("u264_s3_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u264_s3_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u264_s3_p2_p1_1", "komentator / menjelaskan", "", R.drawable.art_gram_podium, true),
            PictureOption("u264_s3_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u264_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教训",
        targetPinyin = "jiàoxùn",
        targetTranslation = "pelajaran berharga",
        correctAnswer = "pelajaran berharga",
        audioToSpeak = "教训",
        pictureOptions = listOf(
            PictureOption("u264_s3_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u264_s3_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u264_s3_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u264_s3_p2_p2_1", "pelajaran berharga", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u264_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s3_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u264_s3_p2_q3_pc1_opt3", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s3_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u264_s3_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u264_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s3_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u264_s3_p2_q3_pc2_opt3", "keyakinan teguh", "", R.drawable.art_action_think, true),
            PictureOption("u264_s3_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u264_s3_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u264_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s3_p2_q3_1", "解说", "jiěshuō", "komentator / menjelaskan"),
            MatchPairItem("u264_s3_p2_q3_2", "教训", "jiàoxùn", "pelajaran berharga"),
            MatchPairItem("u264_s3_p2_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s3_p2_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komentator / menjelaskan",
        sentenceWithBlank = "解说 (________)",
        targetHanzi = "解说",
        targetPinyin = "jiěshuō",
        correctAnswer = "jieshuo",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "u", "o", "a", "b", "d", "g", "l"),
        audioToSpeak = "解说"
    ),
    Exercise(
        id = "u264_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelajaran berharga",
        sentenceWithBlank = "教训 (________)",
        targetHanzi = "教训",
        targetPinyin = "jiàoxùn",
        correctAnswer = "jiaoxun",
        keyboardKeys = listOf("j", "i", "a", "o", "x", "u", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "教训"
    ),
    Exercise(
        id = "u264_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们要 从 这次 失误 中 认真 吸取 教训",
        targetPinyin = "Wǒmenyào cóng zhècì shīwù zhōng rènzhēn xīqǔ jiàoxùn",
        targetTranslation = "Kita harus mengambil pelajaran berharga dari kesalahan kali ini.",
        options = listOf(
            "Kita harus mengambil pelajaran berharga dari kesalahan kali ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita harus mengambil pelajaran berharga dari kesalahan kali ini.",
        audioToSpeak = "我们要从这次失误中认真吸取教训。"
    ),
    Exercise(
        id = "u264_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 耐心 传授给 我们 很多 实用 学习 方法",
        targetPinyin = "Lǎoshī nàixīn chuánshòugěi wǒmen hěnduō shíyòng xuéxí fāngfǎ",
        targetTranslation = "Guru dengan sabar mengajarkan banyak metode belajar praktis kepada kami.",
        options = listOf(
            "Guru dengan sabar mengajarkan banyak metode belajar praktis kepada kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru dengan sabar mengajarkan banyak metode belajar praktis kepada kami.",
        audioToSpeak = "老师耐心传授给我们很多实用学习方法。"
    ),
    Exercise(
        id = "u264_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们要 从 这次 失误 中 认真 吸取 教训",
        targetPinyin = "Wǒmenyào cóng zhècì shīwù zhōng rènzhēn xīqǔ jiàoxùn",
        targetTranslation = "Kita harus mengambil pelajaran berharga dari kesalahan kali ini.",
        sentenceWithBlank = "Arti dari 「解说」 adalah ________.",
        options = listOf("keyakinan teguh", "jiwa", "ajaib", "komentator"),
        correctAnswer = "komentator",
        audioToSpeak = "我们要从这次失误中认真吸取教训。"
    ),
    Exercise(
        id = "u264_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mengambil pelajaran berharga dari kesalahan kali ini.",
        targetHanzi = "我们要 从 这次 失误 中 认真 吸取 教训",
        targetPinyin = "Wǒmenyào cóng zhècì shīwù zhōng rènzhēn xīqǔ jiàoxùn",
        wordChips = listOf("吸取:xīqǔ", "认真:rènzhēn", "失误:shīwù", "这次:zhècì", "中:zhōng", "教训:jiàoxùn", "我们要:Wǒmenyào", "从:cóng"),
        correctAnswer = "我们要,从,这次,失误,中,认真,吸取,教训",
        illustrationRes = 0,
        audioToSpeak = "我们要从这次失误中认真吸取教训。"
    ),
    Exercise(
        id = "u264_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru dengan sabar mengajarkan banyak metode belajar praktis kepada kami.",
        targetHanzi = "老师 耐心 传授给 我们 很多 实用 学习 方法",
        targetPinyin = "Lǎoshī nàixīn chuánshòugěi wǒmen hěnduō shíyòng xuéxí fāngfǎ",
        wordChips = listOf("实用:shíyòng", "很多:hěnduō", "老师:Lǎoshī", "传授给:chuánshòugěi", "方法:fāngfǎ", "耐心:nàixīn", "学习:xuéxí", "我们:wǒmen"),
        correctAnswer = "老师,耐心,传授给,我们,很多,实用,学习,方法",
        audioToSpeak = "老师耐心传授给我们很多实用学习方法。"
    )
)
