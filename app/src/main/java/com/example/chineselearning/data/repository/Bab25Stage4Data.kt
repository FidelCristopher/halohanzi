package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 25 - Stage 4: Bola & Bermain (Tangan)
 * Kosakata: 球 (qiú), 打 (dǎ)
 */

val bab25Stage4Part1Exercises = listOf(
    Exercise(
        id = "u25_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把球传给我",
        targetPinyin = "Qǐngbǎ qiú chuán gěi wǒ",
        targetTranslation = "Tolong oper bolanya kepadaku.",
        dialogueSpeakerText = "周末我们去打羽毛球",
        dialogueSpeakerPinyin = "Zhōumò wǒmen qù dǎ yǔmáoqiú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("球:qiú", "我:wǒ", "请把:Qǐngbǎ", "传:chuán", "给:gěi"),
        correctAnswer = "请把,球,传,给,我",
        audioToSpeak = "请把球传给我。"
    ),
    Exercise(
        id = "u25_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我们去打羽毛球",
        targetPinyin = "Zhōumò wǒmen qù dǎ yǔmáoqiú",
        targetTranslation = "Akhir pekan kita pergi main bulu tangkis.",
        dialogueSpeakerText = "请把球传给我",
        dialogueSpeakerPinyin = "Qǐngbǎ qiú chuán gěi wǒ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("羽毛球:yǔmáoqiú", "打:dǎ", "我们:wǒmen", "去:qù", "周末:Zhōumò"),
        correctAnswer = "周末,我们,去,打,羽毛球",
        audioToSpeak = "周末我们去打羽毛球。"
    ),
    Exercise(
        id = "u25_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把球传给我",
        targetPinyin = "Qǐngbǎ qiú chuán gěi wǒ",
        targetTranslation = "Tolong oper bolanya kepadaku.",
        sentenceWithBlank = "____ 球 传 给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请把:Qǐngbǎ", "我:wǒ", "球:qiú", "传:chuán"),
        correctAnswer = "请把,我",
        audioToSpeak = "请把球传给我。"
    ),
    Exercise(
        id = "u25_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我们去打羽毛球",
        targetPinyin = "Zhōumò wǒmen qù dǎ yǔmáoqiú",
        targetTranslation = "Akhir pekan kita pergi main bulu tangkis.",
        sentenceWithBlank = "____ 我们 去 打 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "羽毛球:yǔmáoqiú", "打:dǎ", "我们:wǒmen"),
        correctAnswer = "周末,羽毛球",
        audioToSpeak = "周末我们去打羽毛球。"
    ),
    Exercise(
        id = "u25_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球",
        targetPinyin = "qiú",
        targetTranslation = "bola",
        correctAnswer = "bola",
        audioToSpeak = "球",
        pictureOptions = listOf(
            PictureOption("u25_s4_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u25_s4_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u25_s4_p1_p1_1", "bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u25_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u25_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打",
        targetPinyin = "dǎ",
        targetTranslation = "bermain (olahraga tangan) / menelepon",
        correctAnswer = "bermain (olahraga tangan) / menelepon",
        audioToSpeak = "打",
        pictureOptions = listOf(
            PictureOption("u25_s4_p1_p2_1", "bermain (olahraga tangan) / menelepon", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s4_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u25_s4_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u25_s4_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u25_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s4_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u25_s4_p1_q3_pc1_opt4", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s4_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u25_s4_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u25_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s4_p1_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u25_s4_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u25_s4_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u25_s4_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u25_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s4_p1_q3_1", "球", "qiú", "bola"),
            MatchPairItem("u25_s4_p1_q3_2", "打", "dǎ", "bermain (olahraga tangan) / menelepon"),
            MatchPairItem("u25_s4_p1_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s4_p1_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bola",
        sentenceWithBlank = "球 (________)",
        targetHanzi = "球",
        targetPinyin = "qiú",
        correctAnswer = "qiu",
        keyboardKeys = listOf("q", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "球"
    ),
    Exercise(
        id = "u25_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain (olahraga tangan) / menelepon",
        sentenceWithBlank = "打 (________)",
        targetHanzi = "打",
        targetPinyin = "dǎ",
        correctAnswer = "da",
        keyboardKeys = listOf("d", "a", "e", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "打"
    ),
    Exercise(
        id = "u25_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 球 传 给 我",
        targetPinyin = "Qǐngbǎ qiú chuán gěi wǒ",
        targetTranslation = "Tolong oper bolanya kepadaku.",
        options = listOf(
            "Tolong oper bolanya kepadaku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong oper bolanya kepadaku.",
        audioToSpeak = "请把球传给我。"
    ),
    Exercise(
        id = "u25_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 去 打 羽毛球",
        targetPinyin = "Zhōumò wǒmen qù dǎ yǔmáoqiú",
        targetTranslation = "Akhir pekan kita pergi main bulu tangkis.",
        options = listOf(
            "Akhir pekan kita pergi main bulu tangkis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kita pergi main bulu tangkis.",
        audioToSpeak = "周末我们去打羽毛球。"
    ),
    Exercise(
        id = "u25_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请把 球 传 给 我",
        targetPinyin = "Qǐngbǎ qiú chuán gěi wǒ",
        targetTranslation = "Tolong oper bolanya kepadaku.",
        sentenceWithBlank = "Tolong oper ________nya kepadaku.",
        options = listOf("berlari", "bola", "lari pagi", "olahraga"),
        correctAnswer = "bola",
        audioToSpeak = "请把球传给我。"
    ),
    Exercise(
        id = "u25_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong oper bolanya kepadaku.",
        targetHanzi = "请把 球 传 给 我",
        targetPinyin = "Qǐngbǎ qiú chuán gěi wǒ",
        wordChips = listOf("球:qiú", "我:wǒ", "请把:Qǐngbǎ", "传:chuán", "给:gěi"),
        correctAnswer = "请把,球,传,给,我",
        illustrationRes = 0,
        audioToSpeak = "请把球传给我。"
    ),
    Exercise(
        id = "u25_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan kita pergi main bulu tangkis.",
        targetHanzi = "周末 我们 去 打 羽毛球",
        targetPinyin = "Zhōumò wǒmen qù dǎ yǔmáoqiú",
        wordChips = listOf("羽毛球:yǔmáoqiú", "打:dǎ", "我们:wǒmen", "去:qù", "周末:Zhōumò"),
        correctAnswer = "周末,我们,去,打,羽毛球",
        audioToSpeak = "周末我们去打羽毛球。"
    )
)

val bab25Stage4Part2Exercises = listOf(
    Exercise(
        id = "u25_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球",
        targetPinyin = "qiú",
        targetTranslation = "bola",
        correctAnswer = "bola",
        audioToSpeak = "球",
        pictureOptions = listOf(
            PictureOption("u25_s4_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u25_s4_p2_p1_1", "bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u25_s4_p2_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u25_s4_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u25_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打",
        targetPinyin = "dǎ",
        targetTranslation = "bermain (olahraga tangan) / menelepon",
        correctAnswer = "bermain (olahraga tangan) / menelepon",
        audioToSpeak = "打",
        pictureOptions = listOf(
            PictureOption("u25_s4_p2_p2_1", "bermain (olahraga tangan) / menelepon", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s4_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u25_s4_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u25_s4_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u25_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s4_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u25_s4_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u25_s4_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u25_s4_p2_q3_pc1_opt3", "olahraga", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u25_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s4_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s4_p2_q3_pc2_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u25_s4_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u25_s4_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u25_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s4_p2_q3_1", "球", "qiú", "bola"),
            MatchPairItem("u25_s4_p2_q3_2", "打", "dǎ", "bermain (olahraga tangan) / menelepon"),
            MatchPairItem("u25_s4_p2_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s4_p2_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bola",
        sentenceWithBlank = "球 (________)",
        targetHanzi = "球",
        targetPinyin = "qiú",
        correctAnswer = "qiu",
        keyboardKeys = listOf("q", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "球"
    ),
    Exercise(
        id = "u25_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain (olahraga tangan) / menelepon",
        sentenceWithBlank = "打 (________)",
        targetHanzi = "打",
        targetPinyin = "dǎ",
        correctAnswer = "da",
        keyboardKeys = listOf("d", "a", "e", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "打"
    ),
    Exercise(
        id = "u25_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 球踢 得太 漂亮了 全场 鼓掌",
        targetPinyin = "Zhègè qiútī detài piàoliangle quánchǎng gǔzhǎng",
        targetTranslation = "Tendangan bola ini indah sekali, seluruh penonton bertepuk tangan.",
        options = listOf(
            "Tendangan bola ini indah sekali, seluruh penonton bertepuk tangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tendangan bola ini indah sekali, seluruh penonton bertepuk tangan.",
        audioToSpeak = "这个球踢得太漂亮了全场鼓掌。"
    ),
    Exercise(
        id = "u25_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 每天 早上 都去 公园打 太极拳",
        targetPinyin = "Bàba měitiān zǎoshang dōuqù gōngyuándǎ tàijíquán",
        targetTranslation = "Ayah setiap pagi selalu ke taman berlatih taichi.",
        options = listOf(
            "Ayah setiap pagi selalu ke taman berlatih taichi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah setiap pagi selalu ke taman berlatih taichi.",
        audioToSpeak = "爸爸每天早上都去公园打太极拳。"
    ),
    Exercise(
        id = "u25_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 球踢 得太 漂亮了 全场 鼓掌",
        targetPinyin = "Zhègè qiútī detài piàoliangle quánchǎng gǔzhǎng",
        targetTranslation = "Tendangan bola ini indah sekali, seluruh penonton bertepuk tangan.",
        sentenceWithBlank = "Tendangan ________ ini indah sekali, seluruh penonton bertepuk tangan.",
        options = listOf("berlari", "bola", "lari pagi", "olahraga"),
        correctAnswer = "bola",
        audioToSpeak = "这个球踢得太漂亮了全场鼓掌。"
    ),
    Exercise(
        id = "u25_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tendangan bola ini indah sekali, seluruh penonton bertepuk tangan.",
        targetHanzi = "这个 球踢 得太 漂亮了 全场 鼓掌",
        targetPinyin = "Zhègè qiútī detài piàoliangle quánchǎng gǔzhǎng",
        wordChips = listOf("漂亮了:piàoliangle", "这个:Zhègè", "得太:detài", "球踢:qiútī", "鼓掌:gǔzhǎng", "全场:quánchǎng"),
        correctAnswer = "这个,球踢,得太,漂亮了,全场,鼓掌",
        illustrationRes = 0,
        audioToSpeak = "这个球踢得太漂亮了全场鼓掌。"
    ),
    Exercise(
        id = "u25_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayah setiap pagi selalu ke taman berlatih taichi.",
        targetHanzi = "爸爸 每天 早上 都去 公园打 太极拳",
        targetPinyin = "Bàba měitiān zǎoshang dōuqù gōngyuándǎ tàijíquán",
        wordChips = listOf("公园打:gōngyuándǎ", "早上:zǎoshang", "爸爸:Bàba", "太极拳:tàijíquán", "每天:měitiān", "都去:dōuqù"),
        correctAnswer = "爸爸,每天,早上,都去,公园打,太极拳",
        audioToSpeak = "爸爸每天早上都去公园打太极拳。"
    )
)
