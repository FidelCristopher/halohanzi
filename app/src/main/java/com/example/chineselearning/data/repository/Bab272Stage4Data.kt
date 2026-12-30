package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 4: Menyentuh Hati, Merdu & Pencerahan
 * Kosakata: 打动 (dǎdòng), 动听 (dòngtīng), 启示 (qǐshì)
 */

val bab272Stage4Part1Exercises = listOf(
    Exercise(
        id = "u272_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他真诚的演讲深深打动了在场观众",
        targetPinyin = "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng",
        targetTranslation = "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.",
        dialogueSpeakerText = "清晨树林里传出小鸟清脆动听的歌声",
        dialogueSpeakerPinyin = "Qīngchén shùlínlǐ chuánchū xiǎoniǎo qīngcuì dòngtīng de gēshēng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他真诚:Tāzhēnchéng", "的:de", "了:le", "深深:shēnshēn", "打动:dǎdòng", "观众:guānzhòng", "演讲:yǎnjiǎng", "在场:zàichǎng"),
        correctAnswer = "他真诚,的,演讲,深深,打动,了,在场,观众",
        audioToSpeak = "他真诚的演讲深深打动了在场观众。"
    ),
    Exercise(
        id = "u272_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清晨树林里传出小鸟清脆动听的歌声",
        targetPinyin = "Qīngchén shùlínlǐ chuánchū xiǎoniǎo qīngcuì dòngtīng de gēshēng",
        targetTranslation = "Pagi hari dari hutan terdengar kicauan burung yang jernih dan merdu.",
        dialogueSpeakerText = "他真诚的演讲深深打动了在场观众",
        dialogueSpeakerPinyin = "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("清晨:Qīngchén", "动听:dòngtīng", "的:de", "树林里:shùlínlǐ", "小鸟:xiǎoniǎo", "清脆:qīngcuì", "歌声:gēshēng", "传出:chuánchū"),
        correctAnswer = "清晨,树林里,传出,小鸟,清脆,动听,的,歌声",
        audioToSpeak = "清晨树林里传出小鸟清脆动听的歌声。"
    ),
    Exercise(
        id = "u272_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他真诚的演讲深深打动了在场观众",
        targetPinyin = "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng",
        targetTranslation = "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.",
        sentenceWithBlank = "____ 的 演讲 深深 打动 了 在场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他真诚:Tāzhēnchéng", "观众:guānzhòng", "的:de", "了:le"),
        correctAnswer = "他真诚,观众",
        audioToSpeak = "他真诚的演讲深深打动了在场观众。"
    ),
    Exercise(
        id = "u272_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清晨树林里传出小鸟清脆动听的歌声",
        targetPinyin = "Qīngchén shùlínlǐ chuánchū xiǎoniǎo qīngcuì dòngtīng de gēshēng",
        targetTranslation = "Pagi hari dari hutan terdengar kicauan burung yang jernih dan merdu.",
        sentenceWithBlank = "____ 树林里 传出 小鸟 清脆 动听 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清晨:Qīngchén", "歌声:gēshēng", "动听:dòngtīng", "的:de"),
        correctAnswer = "清晨,歌声",
        audioToSpeak = "清晨树林里传出小鸟清脆动听的歌声。"
    ),
    Exercise(
        id = "u272_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打动",
        targetPinyin = "dǎdòng",
        targetTranslation = "menyentuh hati",
        correctAnswer = "menyentuh hati",
        audioToSpeak = "打动",
        pictureOptions = listOf(
            PictureOption("u272_s4_p1_p1_1", "menyentuh hati", "", R.drawable.art_work_clipboard, true),
            PictureOption("u272_s4_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u272_s4_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u272_s4_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u272_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动听",
        targetPinyin = "dòngtīng",
        targetTranslation = "merdu didengar",
        correctAnswer = "merdu didengar",
        audioToSpeak = "动听",
        pictureOptions = listOf(
            PictureOption("u272_s4_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u272_s4_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u272_s4_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u272_s4_p1_p2_1", "merdu didengar", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u272_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s4_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u272_s4_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u272_s4_p1_q3_pc1_opt2", "memulai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s4_p1_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u272_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s4_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u272_s4_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u272_s4_p1_q3_pc2_opt1", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s4_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u272_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s4_p1_q3_1", "打动", "dǎdòng", "menyentuh hati"),
            MatchPairItem("u272_s4_p1_q3_2", "动听", "dòngtīng", "merdu didengar"),
            MatchPairItem("u272_s4_p1_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s4_p1_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyentuh hati",
        sentenceWithBlank = "打动 (________)",
        targetHanzi = "打动",
        targetPinyin = "dǎdòng",
        correctAnswer = "dadong",
        keyboardKeys = listOf("d", "a", "o", "n", "g", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "打动"
    ),
    Exercise(
        id = "u272_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merdu didengar",
        sentenceWithBlank = "动听 (________)",
        targetHanzi = "动听",
        targetPinyin = "dòngtīng",
        correctAnswer = "dongting",
        keyboardKeys = listOf("d", "o", "n", "g", "t", "i", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "动听"
    ),
    Exercise(
        id = "u272_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他真诚 的 演讲 深深 打动 了 在场 观众",
        targetPinyin = "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng",
        targetTranslation = "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.",
        options = listOf(
            "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.",
        audioToSpeak = "他真诚的演讲深深打动了在场观众。"
    ),
    Exercise(
        id = "u272_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 树林里 传出 小鸟 清脆 动听 的 歌声",
        targetPinyin = "Qīngchén shùlínlǐ chuánchū xiǎoniǎo qīngcuì dòngtīng de gēshēng",
        targetTranslation = "Pagi hari dari hutan terdengar kicauan burung yang jernih dan merdu.",
        options = listOf(
            "Pagi hari dari hutan terdengar kicauan burung yang jernih dan merdu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari dari hutan terdengar kicauan burung yang jernih dan merdu.",
        audioToSpeak = "清晨树林里传出小鸟清脆动听的歌声。"
    ),
    Exercise(
        id = "u272_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他真诚 的 演讲 深深 打动 了 在场 观众",
        targetPinyin = "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng",
        targetTranslation = "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.",
        sentenceWithBlank = "Pidatonya yang tulus ________ semua penonton yang hadir.",
        options = listOf("menyentuh hati", "membuka babak baru", "memulai", "merintis"),
        correctAnswer = "menyentuh hati",
        audioToSpeak = "他真诚的演讲深深打动了在场观众。"
    ),
    Exercise(
        id = "u272_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.",
        targetHanzi = "他真诚 的 演讲 深深 打动 了 在场 观众",
        targetPinyin = "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng",
        wordChips = listOf("他真诚:Tāzhēnchéng", "的:de", "了:le", "深深:shēnshēn", "打动:dǎdòng", "观众:guānzhòng", "演讲:yǎnjiǎng", "在场:zàichǎng"),
        correctAnswer = "他真诚,的,演讲,深深,打动,了,在场,观众",
        illustrationRes = 0,
        audioToSpeak = "他真诚的演讲深深打动了在场观众。"
    ),
    Exercise(
        id = "u272_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi hari dari hutan terdengar kicauan burung yang jernih dan merdu.",
        targetHanzi = "清晨 树林里 传出 小鸟 清脆 动听 的 歌声",
        targetPinyin = "Qīngchén shùlínlǐ chuánchū xiǎoniǎo qīngcuì dòngtīng de gēshēng",
        wordChips = listOf("清晨:Qīngchén", "动听:dòngtīng", "的:de", "树林里:shùlínlǐ", "小鸟:xiǎoniǎo", "清脆:qīngcuì", "歌声:gēshēng", "传出:chuánchū"),
        correctAnswer = "清晨,树林里,传出,小鸟,清脆,动听,的,歌声",
        audioToSpeak = "清晨树林里传出小鸟清脆动听的歌声。"
    )
)

val bab272Stage4Part2Exercises = listOf(
    Exercise(
        id = "u272_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动听",
        targetPinyin = "dòngtīng",
        targetTranslation = "merdu didengar",
        correctAnswer = "merdu didengar",
        audioToSpeak = "动听",
        pictureOptions = listOf(
            PictureOption("u272_s4_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u272_s4_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u272_s4_p2_p1_1", "merdu didengar", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u272_s4_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u272_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启示",
        targetPinyin = "qǐshì",
        targetTranslation = "inspirasi / pencerahan",
        correctAnswer = "inspirasi / pencerahan",
        audioToSpeak = "启示",
        pictureOptions = listOf(
            PictureOption("u272_s4_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u272_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u272_s4_p2_p2_1", "inspirasi / pencerahan", "", R.drawable.art_edu_study, true),
            PictureOption("u272_s4_p2_p2_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u272_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s4_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u272_s4_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u272_s4_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u272_s4_p2_q3_pc1_opt3", "memulai / meluncurkan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s4_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u272_s4_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u272_s4_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u272_s4_p2_q3_pc2_opt2", "membuka babak baru", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s4_p2_q3_1", "动听", "dòngtīng", "merdu didengar"),
            MatchPairItem("u272_s4_p2_q3_2", "启示", "qǐshì", "inspirasi / pencerahan"),
            MatchPairItem("u272_s4_p2_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s4_p2_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merdu didengar",
        sentenceWithBlank = "动听 (________)",
        targetHanzi = "动听",
        targetPinyin = "dòngtīng",
        correctAnswer = "dongting",
        keyboardKeys = listOf("d", "o", "n", "g", "t", "i", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "动听"
    ),
    Exercise(
        id = "u272_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "inspirasi / pencerahan",
        sentenceWithBlank = "启示 (________)",
        targetHanzi = "启示",
        targetPinyin = "qǐshì",
        correctAnswer = "qishi",
        keyboardKeys = listOf("q", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "启示"
    ),
    Exercise(
        id = "u272_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 名人 传记 给了我 很大 的 人生 启示",
        targetPinyin = "Zhèběn míngrén zhuànjì gěilewǒ hěndà de rénshēng qǐshì",
        targetTranslation = "Biografi tokoh ini memberi saya pencerahan hidup yang besar.",
        options = listOf(
            "Biografi tokoh ini memberi saya pencerahan hidup yang besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Biografi tokoh ini memberi saya pencerahan hidup yang besar.",
        audioToSpeak = "这本名人传记给了我很大的人生启示。"
    ),
    Exercise(
        id = "u272_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 唱的 这首 民谣 旋律 优美 格外 动听",
        targetPinyin = "Tā chàngde zhèshǒu mínyáo xuánlǜ yōuměi géwài dòngtīng",
        targetTranslation = "Lagu folk yang dia nyanyikan melodinya indah dan sangat merdu.",
        options = listOf(
            "Lagu folk yang dia nyanyikan melodinya indah dan sangat merdu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lagu folk yang dia nyanyikan melodinya indah dan sangat merdu.",
        audioToSpeak = "她唱的这首民谣旋律优美格外动听。"
    ),
    Exercise(
        id = "u272_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这本 名人 传记 给了我 很大 的 人生 启示",
        targetPinyin = "Zhèběn míngrén zhuànjì gěilewǒ hěndà de rénshēng qǐshì",
        targetTranslation = "Biografi tokoh ini memberi saya pencerahan hidup yang besar.",
        sentenceWithBlank = "Arti dari 「动听」 adalah ________.",
        options = listOf("merdu didengar", "membuka babak baru", "memulai", "merintis"),
        correctAnswer = "merdu didengar",
        audioToSpeak = "这本名人传记给了我很大的人生启示。"
    ),
    Exercise(
        id = "u272_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Biografi tokoh ini memberi saya pencerahan hidup yang besar.",
        targetHanzi = "这本 名人 传记 给了我 很大 的 人生 启示",
        targetPinyin = "Zhèběn míngrén zhuànjì gěilewǒ hěndà de rénshēng qǐshì",
        wordChips = listOf("给了我:gěilewǒ", "名人:míngrén", "很大:hěndà", "传记:zhuànjì", "这本:Zhèběn", "人生:rénshēng", "启示:qǐshì", "的:de"),
        correctAnswer = "这本,名人,传记,给了我,很大,的,人生,启示",
        illustrationRes = 0,
        audioToSpeak = "这本名人传记给了我很大的人生启示。"
    ),
    Exercise(
        id = "u272_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lagu folk yang dia nyanyikan melodinya indah dan sangat merdu.",
        targetHanzi = "她 唱的 这首 民谣 旋律 优美 格外 动听",
        targetPinyin = "Tā chàngde zhèshǒu mínyáo xuánlǜ yōuměi géwài dòngtīng",
        wordChips = listOf("这首:zhèshǒu", "动听:dòngtīng", "优美:yōuměi", "民谣:mínyáo", "她:Tā", "唱的:chàngde", "旋律:xuánlǜ", "格外:géwài"),
        correctAnswer = "她,唱的,这首,民谣,旋律,优美,格外,动听",
        audioToSpeak = "她唱的这首民谣旋律优美格外动听。"
    )
)
