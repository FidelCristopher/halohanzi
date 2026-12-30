package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 25 - Stage 6: Menari & Bangun / Mulai
 * Kosakata: 跳舞 (tiàowǔ), 起来 (qǐlái)
 */

val bab25Stage6Part1Exercises = listOf(
    Exercise(
        id = "u25_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐非常喜欢跳舞",
        targetPinyin = "Jiějie fēicháng xǐhuan tiàowǔ",
        targetTranslation = "Kakak perempuan sangat suka menari.",
        dialogueSpeakerText = "天亮了快起来吧",
        dialogueSpeakerPinyin = "Tiānliàng le kuài qǐlái ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "跳舞:tiàowǔ", "姐姐:Jiějie", "非常:fēicháng"),
        correctAnswer = "姐姐,非常,喜欢,跳舞",
        audioToSpeak = "姐姐非常喜欢跳舞。"
    ),
    Exercise(
        id = "u25_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天亮了快起来吧",
        targetPinyin = "Tiānliàng le kuài qǐlái ba",
        targetTranslation = "Hari sudah terang, cepat bangun ya.",
        dialogueSpeakerText = "姐姐非常喜欢跳舞",
        dialogueSpeakerPinyin = "Jiějie fēicháng xǐhuan tiàowǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吧:ba", "起来:qǐlái", "天亮:Tiānliàng", "了:le", "快:kuài"),
        correctAnswer = "天亮,了,快,起来,吧",
        audioToSpeak = "天亮了快起来吧。"
    ),
    Exercise(
        id = "u25_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐非常喜欢跳舞",
        targetPinyin = "Jiějie fēicháng xǐhuan tiàowǔ",
        targetTranslation = "Kakak perempuan sangat suka menari.",
        sentenceWithBlank = "____ 非常 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "跳舞:tiàowǔ", "喜欢:xǐhuan", "非常:fēicháng"),
        correctAnswer = "姐姐,跳舞",
        audioToSpeak = "姐姐非常喜欢跳舞。"
    ),
    Exercise(
        id = "u25_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天亮了快起来吧",
        targetPinyin = "Tiānliàng le kuài qǐlái ba",
        targetTranslation = "Hari sudah terang, cepat bangun ya.",
        sentenceWithBlank = "____ 了 快 起来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天亮:Tiānliàng", "吧:ba", "起来:qǐlái", "了:le"),
        correctAnswer = "天亮,吧",
        audioToSpeak = "天亮了快起来吧。"
    ),
    Exercise(
        id = "u25_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳舞",
        targetPinyin = "tiàowǔ",
        targetTranslation = "menari",
        correctAnswer = "menari",
        audioToSpeak = "跳舞",
        pictureOptions = listOf(
            PictureOption("u25_s6_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u25_s6_p1_p1_1", "menari", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u25_s6_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u25_s6_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u25_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起来",
        targetPinyin = "qǐlái",
        targetTranslation = "bangun / mulai (arah)",
        correctAnswer = "bangun / mulai (arah)",
        audioToSpeak = "起来",
        pictureOptions = listOf(
            PictureOption("u25_s6_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u25_s6_p1_p2_1", "bangun / mulai (arah)", "", R.drawable.art_gram_future, true),
            PictureOption("u25_s6_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u25_s6_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u25_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s6_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u25_s6_p1_q3_pc1_opt4", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s6_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u25_s6_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u25_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s6_p1_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u25_s6_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s6_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u25_s6_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u25_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s6_p1_q3_1", "跳舞", "tiàowǔ", "menari"),
            MatchPairItem("u25_s6_p1_q3_2", "起来", "qǐlái", "bangun / mulai (arah)"),
            MatchPairItem("u25_s6_p1_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s6_p1_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menari",
        sentenceWithBlank = "跳舞 (________)",
        targetHanzi = "跳舞",
        targetPinyin = "tiàowǔ",
        correctAnswer = "tiaowu",
        keyboardKeys = listOf("t", "i", "a", "o", "w", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "跳舞"
    ),
    Exercise(
        id = "u25_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangun / mulai (arah)",
        sentenceWithBlank = "起来 (________)",
        targetHanzi = "起来",
        targetPinyin = "qǐlái",
        correctAnswer = "qilai",
        keyboardKeys = listOf("q", "i", "l", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "起来"
    ),
    Exercise(
        id = "u25_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 非常 喜欢 跳舞",
        targetPinyin = "Jiějie fēicháng xǐhuan tiàowǔ",
        targetTranslation = "Kakak perempuan sangat suka menari.",
        options = listOf(
            "Kakak perempuan sangat suka menari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak perempuan sangat suka menari.",
        audioToSpeak = "姐姐非常喜欢跳舞。"
    ),
    Exercise(
        id = "u25_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天亮 了 快 起来 吧",
        targetPinyin = "Tiānliàng le kuài qǐlái ba",
        targetTranslation = "Hari sudah terang, cepat bangun ya.",
        options = listOf(
            "Hari sudah terang, cepat bangun ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari sudah terang, cepat bangun ya.",
        audioToSpeak = "天亮了快起来吧。"
    ),
    Exercise(
        id = "u25_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐 非常 喜欢 跳舞",
        targetPinyin = "Jiějie fēicháng xǐhuan tiàowǔ",
        targetTranslation = "Kakak perempuan sangat suka menari.",
        sentenceWithBlank = "Kakak perempuan sangat suka ________.",
        options = listOf("lari pagi", "olahraga", "menari", "berlari"),
        correctAnswer = "menari",
        audioToSpeak = "姐姐非常喜欢跳舞。"
    ),
    Exercise(
        id = "u25_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan sangat suka menari.",
        targetHanzi = "姐姐 非常 喜欢 跳舞",
        targetPinyin = "Jiějie fēicháng xǐhuan tiàowǔ",
        wordChips = listOf("喜欢:xǐhuan", "跳舞:tiàowǔ", "姐姐:Jiějie", "非常:fēicháng"),
        correctAnswer = "姐姐,非常,喜欢,跳舞",
        illustrationRes = 0,
        audioToSpeak = "姐姐非常喜欢跳舞。"
    ),
    Exercise(
        id = "u25_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari sudah terang, cepat bangun ya.",
        targetHanzi = "天亮 了 快 起来 吧",
        targetPinyin = "Tiānliàng le kuài qǐlái ba",
        wordChips = listOf("吧:ba", "起来:qǐlái", "天亮:Tiānliàng", "了:le", "快:kuài"),
        correctAnswer = "天亮,了,快,起来,吧",
        audioToSpeak = "天亮了快起来吧。"
    )
)

val bab25Stage6Part2Exercises = listOf(
    Exercise(
        id = "u25_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳舞",
        targetPinyin = "tiàowǔ",
        targetTranslation = "menari",
        correctAnswer = "menari",
        audioToSpeak = "跳舞",
        pictureOptions = listOf(
            PictureOption("u25_s6_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u25_s6_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u25_s6_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u25_s6_p2_p1_1", "menari", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u25_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起来",
        targetPinyin = "qǐlái",
        targetTranslation = "bangun / mulai (arah)",
        correctAnswer = "bangun / mulai (arah)",
        audioToSpeak = "起来",
        pictureOptions = listOf(
            PictureOption("u25_s6_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u25_s6_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u25_s6_p2_p2_1", "bangun / mulai (arah)", "", R.drawable.art_gram_future, true),
            PictureOption("u25_s6_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u25_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s6_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u25_s6_p2_q3_pc1_opt4", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s6_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u25_s6_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u25_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s6_p2_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u25_s6_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s6_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u25_s6_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u25_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s6_p2_q3_1", "跳舞", "tiàowǔ", "menari"),
            MatchPairItem("u25_s6_p2_q3_2", "起来", "qǐlái", "bangun / mulai (arah)"),
            MatchPairItem("u25_s6_p2_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s6_p2_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menari",
        sentenceWithBlank = "跳舞 (________)",
        targetHanzi = "跳舞",
        targetPinyin = "tiàowǔ",
        correctAnswer = "tiaowu",
        keyboardKeys = listOf("t", "i", "a", "o", "w", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "跳舞"
    ),
    Exercise(
        id = "u25_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangun / mulai (arah)",
        sentenceWithBlank = "起来 (________)",
        targetHanzi = "起来",
        targetPinyin = "qǐlái",
        correctAnswer = "qilai",
        keyboardKeys = listOf("q", "i", "l", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "起来"
    ),
    Exercise(
        id = "u25_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚广场 上有很多 市民 一起 跳舞 锻炼",
        targetPinyin = "Bàngwǎnguǎngchǎng shàngyǒuhěnduō shìmín yìqǐ tiàowǔ duànliàn",
        targetTranslation = "Sore hari di alun-alun banyak warga menari bersama berolahraga.",
        options = listOf(
            "Sore hari di alun-alun banyak warga menari bersama berolahraga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore hari di alun-alun banyak warga menari bersama berolahraga.",
        audioToSpeak = "傍晚广场上有很多市民一起跳舞锻炼。"
    ),
    Exercise(
        id = "u25_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听完这个 笑话 大家都 开心 地笑了 起来",
        targetPinyin = "Tīngwánzhège xiàohua dàjiādōu kāixīn dexiàole qǐlái",
        targetTranslation = "Usai mendengar lelucon itu semua langsung tertawa gembira.",
        options = listOf(
            "Usai mendengar lelucon itu semua langsung tertawa gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Usai mendengar lelucon itu semua langsung tertawa gembira.",
        audioToSpeak = "听完这个笑话大家都开心地笑了起来。"
    ),
    Exercise(
        id = "u25_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "傍晚广场 上有很多 市民 一起 跳舞 锻炼",
        targetPinyin = "Bàngwǎnguǎngchǎng shàngyǒuhěnduō shìmín yìqǐ tiàowǔ duànliàn",
        targetTranslation = "Sore hari di alun-alun banyak warga menari bersama berolahraga.",
        sentenceWithBlank = "Sore hari di alun-alun banyak warga ________ bersama berolahraga.",
        options = listOf("olahraga", "lari pagi", "menari", "berlari"),
        correctAnswer = "menari",
        audioToSpeak = "傍晚广场上有很多市民一起跳舞锻炼。"
    ),
    Exercise(
        id = "u25_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore hari di alun-alun banyak warga menari bersama berolahraga.",
        targetHanzi = "傍晚广场 上有很多 市民 一起 跳舞 锻炼",
        targetPinyin = "Bàngwǎnguǎngchǎng shàngyǒuhěnduō shìmín yìqǐ tiàowǔ duànliàn",
        wordChips = listOf("一起:yìqǐ", "跳舞:tiàowǔ", "傍晚广场:Bàngwǎnguǎngchǎng", "上有很多:shàngyǒuhěnduō", "锻炼:duànliàn", "市民:shìmín"),
        correctAnswer = "傍晚广场,上有很多,市民,一起,跳舞,锻炼",
        illustrationRes = 0,
        audioToSpeak = "傍晚广场上有很多市民一起跳舞锻炼。"
    ),
    Exercise(
        id = "u25_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Usai mendengar lelucon itu semua langsung tertawa gembira.",
        targetHanzi = "听完这个 笑话 大家都 开心 地笑了 起来",
        targetPinyin = "Tīngwánzhège xiàohua dàjiādōu kāixīn dexiàole qǐlái",
        wordChips = listOf("听完这个:Tīngwánzhège", "起来:qǐlái", "笑话:xiàohua", "开心:kāixīn", "大家都:dàjiādōu", "地笑了:dexiàole"),
        correctAnswer = "听完这个,笑话,大家都,开心,地笑了,起来",
        audioToSpeak = "听完这个笑话大家都开心地笑了起来。"
    )
)
