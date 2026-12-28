package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 4: Menyentuh Hati, Merdu & Pencerahan
 * Kosakata: 打动 (dǎdòng), 动听 (dòngtīng), 启示 (qǐshì)
 */

val bab272Stage4Part1Exercises = listOf(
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
            PictureOption("u272_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u272_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u272_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u272_s4_p1_p2_1", "merdu didengar", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u272_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u272_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u272_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Pidatonya yang tulus menyentuh hati semua penonton yang hadir. (arti 打动 = ________)",
        options = listOf("menyentuh hati", "memulai", "membuka babak baru", "merintis"),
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
        wordChips = listOf("他真诚:Tāzhēnchéng", "的:de", "演讲:yǎnjiǎng", "深深:shēnshēn", "打动:dǎdòng", "了:le", "在场:zàichǎng", "观众:guānzhòng"),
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
        wordChips = listOf("清晨:Qīngchén", "树林里:shùlínlǐ", "传出:chuánchū", "小鸟:xiǎoniǎo", "清脆:qīngcuì", "动听:dòngtīng", "的:de", "歌声:gēshēng"),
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
            PictureOption("u272_s4_p2_p1_1", "merdu didengar", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u272_s4_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u272_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u272_s4_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u272_s4_p2_p2_1", "inspirasi / pencerahan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u272_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u272_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u272_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Biografi tokoh ini memberi saya pencerahan hidup yang besar. (arti 动听 = ________)",
        options = listOf("merdu didengar", "memulai", "membuka babak baru", "merintis"),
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
        wordChips = listOf("这本:Zhèběn", "名人:míngrén", "传记:zhuànjì", "给了我:gěilewǒ", "很大:hěndà", "的:de", "人生:rénshēng", "启示:qǐshì"),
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
        wordChips = listOf("她:Tā", "唱的:chàngde", "这首:zhèshǒu", "民谣:mínyáo", "旋律:xuánlǜ", "优美:yōuměi", "格外:géwài", "动听:dòngtīng"),
        correctAnswer = "她,唱的,这首,民谣,旋律,优美,格外,动听",
        audioToSpeak = "她唱的这首民谣旋律优美格外动听。"
    )
)
