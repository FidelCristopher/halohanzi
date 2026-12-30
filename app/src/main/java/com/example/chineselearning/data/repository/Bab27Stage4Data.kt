package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 27 - Stage 4: Membuka & Tersenyum
 * Kosakata: 打开 (dǎkāi), 笑 (xiào)
 */

val bab27Stage4Part1Exercises = listOf(
    Exercise(
        id = "u27_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请打开窗户透透气",
        targetPinyin = "Qǐng dǎkāi chuānghu tòutòuqì",
        targetTranslation = "Tolong buka jendela agar udara segar masuk.",
        dialogueSpeakerText = "她笑起来很甜",
        dialogueSpeakerPinyin = "Tā xiào qǐlái hěn tián",
        dialogueBlankIsFirst = true,
        wordChips = listOf("透透气:tòutòuqì", "打开:dǎkāi", "窗户:chuānghu", "请:Qǐng"),
        correctAnswer = "请,打开,窗户,透透气",
        audioToSpeak = "请打开窗户透透气。"
    ),
    Exercise(
        id = "u27_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她笑起来很甜",
        targetPinyin = "Tā xiào qǐlái hěn tián",
        targetTranslation = "Senyumnya sangat manis.",
        dialogueSpeakerText = "请打开窗户透透气",
        dialogueSpeakerPinyin = "Qǐng dǎkāi chuānghu tòutòuqì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("起来:qǐlái", "甜:tián", "她:Tā", "笑:xiào", "很:hěn"),
        correctAnswer = "她,笑,起来,很,甜",
        audioToSpeak = "她笑起来很甜。"
    ),
    Exercise(
        id = "u27_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请打开窗户透透气",
        targetPinyin = "Qǐng dǎkāi chuānghu tòutòuqì",
        targetTranslation = "Tolong buka jendela agar udara segar masuk.",
        sentenceWithBlank = "____ 打开 窗户 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "透透气:tòutòuqì", "打开:dǎkāi", "窗户:chuānghu"),
        correctAnswer = "请,透透气",
        audioToSpeak = "请打开窗户透透气。"
    ),
    Exercise(
        id = "u27_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她笑起来很甜",
        targetPinyin = "Tā xiào qǐlái hěn tián",
        targetTranslation = "Senyumnya sangat manis.",
        sentenceWithBlank = "____ 笑 起来 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "甜:tián", "起来:qǐlái", "笑:xiào"),
        correctAnswer = "她,甜",
        audioToSpeak = "她笑起来很甜。"
    ),
    Exercise(
        id = "u27_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打开",
        targetPinyin = "dǎkāi",
        targetTranslation = "membuka / menyalakan",
        correctAnswer = "membuka / menyalakan",
        audioToSpeak = "打开",
        pictureOptions = listOf(
            PictureOption("u27_s4_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u27_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u27_s4_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u27_s4_p1_p1_1", "membuka / menyalakan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u27_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笑",
        targetPinyin = "xiào",
        targetTranslation = "tersenyum / tertawa",
        correctAnswer = "tersenyum / tertawa",
        audioToSpeak = "笑",
        pictureOptions = listOf(
            PictureOption("u27_s4_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u27_s4_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u27_s4_p1_p2_1", "tersenyum / tertawa", "", R.drawable.art_body_mouth, true),
            PictureOption("u27_s4_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u27_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s4_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u27_s4_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u27_s4_p1_q3_pc1_opt1", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s4_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u27_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s4_p1_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u27_s4_p1_q3_pc2_opt3", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s4_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u27_s4_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u27_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s4_p1_q3_1", "打开", "dǎkāi", "membuka / menyalakan"),
            MatchPairItem("u27_s4_p1_q3_2", "笑", "xiào", "tersenyum / tertawa"),
            MatchPairItem("u27_s4_p1_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s4_p1_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka / menyalakan",
        sentenceWithBlank = "打开 (________)",
        targetHanzi = "打开",
        targetPinyin = "dǎkāi",
        correctAnswer = "dakai",
        keyboardKeys = listOf("d", "a", "k", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打开"
    ),
    Exercise(
        id = "u27_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersenyum / tertawa",
        sentenceWithBlank = "笑 (________)",
        targetHanzi = "笑",
        targetPinyin = "xiào",
        correctAnswer = "xiao",
        keyboardKeys = listOf("x", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "笑"
    ),
    Exercise(
        id = "u27_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 打开 窗户 透透气",
        targetPinyin = "Qǐng dǎkāi chuānghu tòutòuqì",
        targetTranslation = "Tolong buka jendela agar udara segar masuk.",
        options = listOf(
            "Tolong buka jendela agar udara segar masuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong buka jendela agar udara segar masuk.",
        audioToSpeak = "请打开窗户透透气。"
    ),
    Exercise(
        id = "u27_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 笑 起来 很 甜",
        targetPinyin = "Tā xiào qǐlái hěn tián",
        targetTranslation = "Senyumnya sangat manis.",
        options = listOf(
            "Senyumnya sangat manis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Senyumnya sangat manis.",
        audioToSpeak = "她笑起来很甜。"
    ),
    Exercise(
        id = "u27_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 打开 窗户 透透气",
        targetPinyin = "Qǐng dǎkāi chuānghu tòutòuqì",
        targetTranslation = "Tolong buka jendela agar udara segar masuk.",
        sentenceWithBlank = "Arti dari 「打开」 adalah ________.",
        options = listOf("bunga", "melukis", "membuka", "hobi"),
        correctAnswer = "membuka",
        audioToSpeak = "请打开窗户透透气。"
    ),
    Exercise(
        id = "u27_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong buka jendela agar udara segar masuk.",
        targetHanzi = "请 打开 窗户 透透气",
        targetPinyin = "Qǐng dǎkāi chuānghu tòutòuqì",
        wordChips = listOf("透透气:tòutòuqì", "打开:dǎkāi", "窗户:chuānghu", "请:Qǐng"),
        correctAnswer = "请,打开,窗户,透透气",
        illustrationRes = 0,
        audioToSpeak = "请打开窗户透透气。"
    ),
    Exercise(
        id = "u27_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Senyumnya sangat manis.",
        targetHanzi = "她 笑 起来 很 甜",
        targetPinyin = "Tā xiào qǐlái hěn tián",
        wordChips = listOf("起来:qǐlái", "甜:tián", "她:Tā", "笑:xiào", "很:hěn"),
        correctAnswer = "她,笑,起来,很,甜",
        audioToSpeak = "她笑起来很甜。"
    )
)

val bab27Stage4Part2Exercises = listOf(
    Exercise(
        id = "u27_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打开",
        targetPinyin = "dǎkāi",
        targetTranslation = "membuka / menyalakan",
        correctAnswer = "membuka / menyalakan",
        audioToSpeak = "打开",
        pictureOptions = listOf(
            PictureOption("u27_s4_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u27_s4_p2_p1_1", "membuka / menyalakan", "", R.drawable.art_gram_future, true),
            PictureOption("u27_s4_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u27_s4_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u27_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笑",
        targetPinyin = "xiào",
        targetTranslation = "tersenyum / tertawa",
        correctAnswer = "tersenyum / tertawa",
        audioToSpeak = "笑",
        pictureOptions = listOf(
            PictureOption("u27_s4_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u27_s4_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u27_s4_p2_p2_1", "tersenyum / tertawa", "", R.drawable.art_body_mouth, true),
            PictureOption("u27_s4_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u27_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s4_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u27_s4_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u27_s4_p2_q3_pc1_opt3", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s4_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u27_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s4_p2_q3_pc2_opt1", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s4_p2_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u27_s4_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u27_s4_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u27_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s4_p2_q3_1", "打开", "dǎkāi", "membuka / menyalakan"),
            MatchPairItem("u27_s4_p2_q3_2", "笑", "xiào", "tersenyum / tertawa"),
            MatchPairItem("u27_s4_p2_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s4_p2_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka / menyalakan",
        sentenceWithBlank = "打开 (________)",
        targetHanzi = "打开",
        targetPinyin = "dǎkāi",
        correctAnswer = "dakai",
        keyboardKeys = listOf("d", "a", "k", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打开"
    ),
    Exercise(
        id = "u27_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersenyum / tertawa",
        sentenceWithBlank = "笑 (________)",
        targetHanzi = "笑",
        targetPinyin = "xiào",
        correctAnswer = "xiao",
        keyboardKeys = listOf("x", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "笑"
    ),
    Exercise(
        id = "u27_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早起第一 件事 就是 打开 窗帘晒 太阳",
        targetPinyin = "Zǎoqǐdìyī jiànshì jiùshì dǎkāi chuāngliánshài tàiyáng",
        targetTranslation = "Hal pertama saat bangun pagi adalah membuka tirai menyambut matahari.",
        options = listOf(
            "Hal pertama saat bangun pagi adalah membuka tirai menyambut matahari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hal pertama saat bangun pagi adalah membuka tirai menyambut matahari.",
        audioToSpeak = "早起第一件事就是打开窗帘晒太阳。"
    ),
    Exercise(
        id = "u27_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到开心 的事 大家 一起 笑得真 灿烂",
        targetPinyin = "Yùdàokāixīn deshì dàjiā yìqǐ xiàodezhēn cànlàn",
        targetTranslation = "Saat ada kabar gembira semua tertawa bersama dengan ceria.",
        options = listOf(
            "Saat ada kabar gembira semua tertawa bersama dengan ceria.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat ada kabar gembira semua tertawa bersama dengan ceria.",
        audioToSpeak = "遇到开心的事大家一起笑得真灿烂。"
    ),
    Exercise(
        id = "u27_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早起第一 件事 就是 打开 窗帘晒 太阳",
        targetPinyin = "Zǎoqǐdìyī jiànshì jiùshì dǎkāi chuāngliánshài tàiyáng",
        targetTranslation = "Hal pertama saat bangun pagi adalah membuka tirai menyambut matahari.",
        sentenceWithBlank = "Hal pertama saat bangun pagi adalah ________ tirai menyambut matahari.",
        options = listOf("membuka", "hobi", "bunga", "melukis"),
        correctAnswer = "membuka",
        audioToSpeak = "早起第一件事就是打开窗帘晒太阳。"
    ),
    Exercise(
        id = "u27_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hal pertama saat bangun pagi adalah membuka tirai menyambut matahari.",
        targetHanzi = "早起第一 件事 就是 打开 窗帘晒 太阳",
        targetPinyin = "Zǎoqǐdìyī jiànshì jiùshì dǎkāi chuāngliánshài tàiyáng",
        wordChips = listOf("太阳:tàiyáng", "打开:dǎkāi", "就是:jiùshì", "件事:jiànshì", "窗帘晒:chuāngliánshài", "早起第一:Zǎoqǐdìyī"),
        correctAnswer = "早起第一,件事,就是,打开,窗帘晒,太阳",
        illustrationRes = 0,
        audioToSpeak = "早起第一件事就是打开窗帘晒太阳。"
    ),
    Exercise(
        id = "u27_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat ada kabar gembira semua tertawa bersama dengan ceria.",
        targetHanzi = "遇到开心 的事 大家 一起 笑得真 灿烂",
        targetPinyin = "Yùdàokāixīn deshì dàjiā yìqǐ xiàodezhēn cànlàn",
        wordChips = listOf("笑得真:xiàodezhēn", "的事:deshì", "遇到开心:Yùdàokāixīn", "灿烂:cànlàn", "一起:yìqǐ", "大家:dàjiā"),
        correctAnswer = "遇到开心,的事,大家,一起,笑得真,灿烂",
        audioToSpeak = "遇到开心的事大家一起笑得真灿烂。"
    )
)
