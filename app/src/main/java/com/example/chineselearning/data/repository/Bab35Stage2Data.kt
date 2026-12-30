package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 35 - Stage 2: Ruang, Sofa & Lampu
 * Kosakata: 室 (shì), 沙发 (shāfā), 灯 (dēng)
 */

val bab35Stage2Part1Exercises = listOf(
    Exercise(
        id = "u35_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这张沙发非常软",
        targetPinyin = "Zhè zhāng shāfā fēicháng ruǎn",
        targetTranslation = "Sofa ini sangat empuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "沙发:shāfā", "张:zhāng", "非常:fēicháng", "软:ruǎn"),
        correctAnswer = "这,张,沙发,非常,软",
        audioToSpeak = "这张沙发非常软。"
    ),
    Exercise(
        id = "u35_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "离开房间记得关灯",
        targetPinyin = "Líkāi fángjiān jìde guān dēng",
        targetTranslation = "Meninggalkan kamar ingat matikan lampu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("灯:dēng", "离开:Líkāi", "房间:fángjiān", "记得:jìde", "关:guān"),
        correctAnswer = "离开,房间,记得,关,灯",
        audioToSpeak = "离开房间记得关灯。"
    ),
    Exercise(
        id = "u35_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这张沙发非常软",
        targetPinyin = "Zhè zhāng shāfā fēicháng ruǎn",
        targetTranslation = "Sofa ini sangat empuk.",
        sentenceWithBlank = "____ 张 沙发 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "软:ruǎn", "沙发:shāfā", "张:zhāng"),
        correctAnswer = "这,软",
        audioToSpeak = "这张沙发非常软。"
    ),
    Exercise(
        id = "u35_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "离开房间记得关灯",
        targetPinyin = "Líkāi fángjiān jìde guān dēng",
        targetTranslation = "Meninggalkan kamar ingat matikan lampu.",
        sentenceWithBlank = "____ 房间 记得 关 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("离开:Líkāi", "灯:dēng", "房间:fángjiān", "记得:jìde"),
        correctAnswer = "离开,灯",
        audioToSpeak = "离开房间记得关灯。"
    ),
    Exercise(
        id = "u35_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "室",
        targetPinyin = "shì",
        targetTranslation = "ruang (kantor/kelas/tidur)",
        correctAnswer = "ruang (kantor/kelas/tidur)",
        audioToSpeak = "室",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u35_s2_p1_p1_1", "ruang (kantor/kelas/tidur)", "", R.drawable.art_action_sleep, true),
            PictureOption("u35_s2_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u35_s2_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u35_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        targetTranslation = "sofa",
        correctAnswer = "sofa",
        audioToSpeak = "沙发",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s2_p1_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u35_s2_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u35_s2_p1_p2_1", "sofa", "", R.drawable.art_fam_chair, true)
        )
    ),
    Exercise(
        id = "u35_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_q3_pc1_opt2", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p1_q3_pc1_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u35_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u35_s2_p1_q3_pc1_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u35_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u35_s2_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u35_s2_p1_q3_pc2_opt2", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s2_p1_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u35_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p1_q3_1", "室", "shì", "ruang (kantor/kelas/tidur)"),
            MatchPairItem("u35_s2_p1_q3_2", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s2_p1_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s2_p1_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang (kantor/kelas/tidur)",
        sentenceWithBlank = "室 (________)",
        targetHanzi = "室",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "室"
    ),
    Exercise(
        id = "u35_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sofa",
        sentenceWithBlank = "沙发 (________)",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        correctAnswer = "shafa",
        keyboardKeys = listOf("s", "h", "a", "f", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "沙发"
    ),
    Exercise(
        id = "u35_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 张 沙发 非常 软",
        targetPinyin = "Zhè zhāng shāfā fēicháng ruǎn",
        targetTranslation = "Sofa ini sangat empuk.",
        options = listOf(
            "Sofa ini sangat empuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sofa ini sangat empuk.",
        audioToSpeak = "这张沙发非常软。"
    ),
    Exercise(
        id = "u35_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开 房间 记得 关 灯",
        targetPinyin = "Líkāi fángjiān jìde guān dēng",
        targetTranslation = "Meninggalkan kamar ingat matikan lampu.",
        options = listOf(
            "Meninggalkan kamar ingat matikan lampu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meninggalkan kamar ingat matikan lampu.",
        audioToSpeak = "离开房间记得关灯。"
    ),
    Exercise(
        id = "u35_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 张 沙发 非常 软",
        targetPinyin = "Zhè zhāng shāfā fēicháng ruǎn",
        targetTranslation = "Sofa ini sangat empuk.",
        sentenceWithBlank = "Arti dari 「室」 adalah ________.",
        options = listOf("ruangan", "rumah", "ruang (kantor", "kamar mandi"),
        correctAnswer = "ruang (kantor",
        audioToSpeak = "这张沙发非常软。"
    ),
    Exercise(
        id = "u35_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sofa ini sangat empuk.",
        targetHanzi = "这 张 沙发 非常 软",
        targetPinyin = "Zhè zhāng shāfā fēicháng ruǎn",
        wordChips = listOf("这:Zhè", "沙发:shāfā", "张:zhāng", "非常:fēicháng", "软:ruǎn"),
        correctAnswer = "这,张,沙发,非常,软",
        illustrationRes = 0,
        audioToSpeak = "这张沙发非常软。"
    ),
    Exercise(
        id = "u35_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meninggalkan kamar ingat matikan lampu.",
        targetHanzi = "离开 房间 记得 关 灯",
        targetPinyin = "Líkāi fángjiān jìde guān dēng",
        wordChips = listOf("灯:dēng", "离开:Líkāi", "房间:fángjiān", "记得:jìde", "关:guān"),
        correctAnswer = "离开,房间,记得,关,灯",
        audioToSpeak = "离开房间记得关灯。"
    )
)

val bab35Stage2Part2Exercises = listOf(
    Exercise(
        id = "u35_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        targetTranslation = "sofa",
        correctAnswer = "sofa",
        audioToSpeak = "沙发",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_p1_1", "sofa", "", R.drawable.art_fam_chair, true),
            PictureOption("u35_s2_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s2_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u35_s2_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u35_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯",
        targetPinyin = "dēng",
        targetTranslation = "lampu",
        correctAnswer = "lampu",
        audioToSpeak = "灯",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_p2_1", "lampu", "", R.drawable.art_fam_table, true),
            PictureOption("u35_s2_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u35_s2_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u35_s2_p2_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u35_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah / bangunan",
        correctAnswer = "rumah / bangunan",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u35_s2_p2_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u35_s2_p2_q3_pc1_opt4", "rumah / bangunan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u35_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "ruangan / kamar",
        correctAnswer = "ruangan / kamar",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u35_s2_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u35_s2_p2_q3_pc2_opt4", "ruangan / kamar", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s2_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u35_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p2_q3_1", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s2_p2_q3_2", "灯", "dēng", "lampu"),
            MatchPairItem("u35_s2_p2_q3_3", "房子", "fángzi", "rumah / bangunan"),
            MatchPairItem("u35_s2_p2_q3_4", "屋子", "wūzi", "ruangan / kamar")
        )
    ),
    Exercise(
        id = "u35_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sofa",
        sentenceWithBlank = "沙发 (________)",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        correctAnswer = "shafa",
        keyboardKeys = listOf("s", "h", "a", "f", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "沙发"
    ),
    Exercise(
        id = "u35_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampu",
        sentenceWithBlank = "灯 (________)",
        targetHanzi = "灯",
        targetPinyin = "dēng",
        correctAnswer = "deng",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "灯"
    ),
    Exercise(
        id = "u35_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭后 全家 坐在 沙发上 一起看 电视",
        targetPinyin = "Wǎnfànhòu quánjiā zuòzài shāfāshàng yìqǐkàn diànshì",
        targetTranslation = "Setelah makan malam sekeluarga duduk di sofa menonton TV.",
        options = listOf(
            "Setelah makan malam sekeluarga duduk di sofa menonton TV.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan malam sekeluarga duduk di sofa menonton TV.",
        audioToSpeak = "晚饭后全家坐在沙发上一起看电视。"
    ),
    Exercise(
        id = "u35_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 办公室 窗外 就是 一片 绿树",
        targetPinyin = "Wǒmen bàngōngshì chuāngwài jiùshì yípiàn lǜshù",
        targetTranslation = "Di luar jendela ruang kantor kami langsung hamparan pepohonan hijau.",
        options = listOf(
            "Di luar jendela ruang kantor kami langsung hamparan pepohonan hijau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar jendela ruang kantor kami langsung hamparan pepohonan hijau.",
        audioToSpeak = "我们办公室窗外就是一片绿树。"
    ),
    Exercise(
        id = "u35_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚饭后 全家 坐在 沙发上 一起看 电视",
        targetPinyin = "Wǎnfànhòu quánjiā zuòzài shāfāshàng yìqǐkàn diànshì",
        targetTranslation = "Setelah makan malam sekeluarga duduk di sofa menonton TV.",
        sentenceWithBlank = "Setelah makan malam sekeluarga duduk di ________ menonton TV.",
        options = listOf("sofa", "ruangan", "kamar mandi", "rumah"),
        correctAnswer = "sofa",
        audioToSpeak = "晚饭后全家坐在沙发上一起看电视。"
    ),
    Exercise(
        id = "u35_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan malam sekeluarga duduk di sofa menonton TV.",
        targetHanzi = "晚饭后 全家 坐在 沙发上 一起看 电视",
        targetPinyin = "Wǎnfànhòu quánjiā zuòzài shāfāshàng yìqǐkàn diànshì",
        wordChips = listOf("坐在:zuòzài", "一起看:yìqǐkàn", "电视:diànshì", "全家:quánjiā", "晚饭后:Wǎnfànhòu", "沙发上:shāfāshàng"),
        correctAnswer = "晚饭后,全家,坐在,沙发上,一起看,电视",
        illustrationRes = 0,
        audioToSpeak = "晚饭后全家坐在沙发上一起看电视。"
    ),
    Exercise(
        id = "u35_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar jendela ruang kantor kami langsung hamparan pepohonan hijau.",
        targetHanzi = "我们 办公室 窗外 就是 一片 绿树",
        targetPinyin = "Wǒmen bàngōngshì chuāngwài jiùshì yípiàn lǜshù",
        wordChips = listOf("窗外:chuāngwài", "办公室:bàngōngshì", "就是:jiùshì", "一片:yípiàn", "我们:Wǒmen", "绿树:lǜshù"),
        correctAnswer = "我们,办公室,窗外,就是,一片,绿树",
        audioToSpeak = "我们办公室窗外就是一片绿树。"
    )
)
