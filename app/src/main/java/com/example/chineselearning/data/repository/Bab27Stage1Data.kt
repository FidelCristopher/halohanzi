package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 27 - Stage 1: Hobi & Melukis
 * Kosakata: 爱好 (àihào), 画 (huà)
 */

val bab27Stage1Part1Exercises = listOf(
    Exercise(
        id = "u27_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的业余爱好是什么",
        targetPinyin = "Nǐde yèyú àihào shì shénme",
        targetTranslation = "Apa hobimu di waktu luang?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("业余:yèyú", "爱好:àihào", "你的:Nǐde", "什么:shénme", "是:shì"),
        correctAnswer = "你的,业余,爱好,是,什么",
        audioToSpeak = "你的业余爱好是什么。"
    ),
    Exercise(
        id = "u27_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这幅画真好看",
        targetPinyin = "Zhè fú huà zhēn hǎokàn",
        targetTranslation = "Lukisan ini benar-benar bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好看:hǎokàn", "真:zhēn", "画:huà", "这:Zhè", "幅:fú"),
        correctAnswer = "这,幅,画,真,好看",
        audioToSpeak = "这幅画真好看。"
    ),
    Exercise(
        id = "u27_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的业余爱好是什么",
        targetPinyin = "Nǐde yèyú àihào shì shénme",
        targetTranslation = "Apa hobimu di waktu luang?",
        sentenceWithBlank = "____ 业余 爱好 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你的:Nǐde", "什么:shénme", "业余:yèyú", "爱好:àihào"),
        correctAnswer = "你的,什么",
        audioToSpeak = "你的业余爱好是什么。"
    ),
    Exercise(
        id = "u27_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这幅画真好看",
        targetPinyin = "Zhè fú huà zhēn hǎokàn",
        targetTranslation = "Lukisan ini benar-benar bagus.",
        sentenceWithBlank = "____ 幅 画 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好看:hǎokàn", "真:zhēn", "画:huà"),
        correctAnswer = "这,好看",
        audioToSpeak = "这幅画真好看。"
    ),
    Exercise(
        id = "u27_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s1_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u27_s1_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u27_s1_p1_p1_1", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s1_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u27_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s1_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u27_s1_p1_p2_1", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s1_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u27_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u27_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花",
        targetPinyin = "huā",
        targetTranslation = "bunga",
        correctAnswer = "bunga",
        audioToSpeak = "花",
        pictureOptions = listOf(
            PictureOption("u27_s1_p1_q3_pc1_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u27_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u27_s1_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, true),
            PictureOption("u27_s1_p1_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u27_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸟",
        targetPinyin = "niǎo",
        targetTranslation = "burung",
        correctAnswer = "burung",
        audioToSpeak = "鸟",
        pictureOptions = listOf(
            PictureOption("u27_s1_p1_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u27_s1_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, true),
            PictureOption("u27_s1_p1_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u27_s1_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u27_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s1_p1_q3_1", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s1_p1_q3_2", "画", "huà", "melukis / lukisan"),
            MatchPairItem("u27_s1_p1_q3_3", "花", "huā", "bunga"),
            MatchPairItem("u27_s1_p1_q3_4", "鸟", "niǎo", "burung")
        )
    ),
    Exercise(
        id = "u27_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hobi",
        sentenceWithBlank = "爱好 (________)",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        correctAnswer = "aihao",
        keyboardKeys = listOf("a", "i", "h", "o", "e", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "爱好"
    ),
    Exercise(
        id = "u27_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melukis / lukisan",
        sentenceWithBlank = "画 (________)",
        targetHanzi = "画",
        targetPinyin = "huà",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "画"
    ),
    Exercise(
        id = "u27_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 业余 爱好 是 什么",
        targetPinyin = "Nǐde yèyú àihào shì shénme",
        targetTranslation = "Apa hobimu di waktu luang?",
        options = listOf(
            "Apa hobimu di waktu luang?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apa hobimu di waktu luang?",
        audioToSpeak = "你的业余爱好是什么。"
    ),
    Exercise(
        id = "u27_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 幅 画 真 好看",
        targetPinyin = "Zhè fú huà zhēn hǎokàn",
        targetTranslation = "Lukisan ini benar-benar bagus.",
        options = listOf(
            "Lukisan ini benar-benar bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lukisan ini benar-benar bagus.",
        audioToSpeak = "这幅画真好看。"
    ),
    Exercise(
        id = "u27_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你的 业余 爱好 是 什么",
        targetPinyin = "Nǐde yèyú àihào shì shénme",
        targetTranslation = "Apa hobimu di waktu luang?",
        sentenceWithBlank = "Apa ________mu di waktu luang?",
        options = listOf("melukis", "hobi", "burung", "bunga"),
        correctAnswer = "hobi",
        audioToSpeak = "你的业余爱好是什么。"
    ),
    Exercise(
        id = "u27_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apa hobimu di waktu luang?",
        targetHanzi = "你的 业余 爱好 是 什么",
        targetPinyin = "Nǐde yèyú àihào shì shénme",
        wordChips = listOf("业余:yèyú", "爱好:àihào", "你的:Nǐde", "什么:shénme", "是:shì"),
        correctAnswer = "你的,业余,爱好,是,什么",
        illustrationRes = 0,
        audioToSpeak = "你的业余爱好是什么。"
    ),
    Exercise(
        id = "u27_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lukisan ini benar-benar bagus.",
        targetHanzi = "这 幅 画 真 好看",
        targetPinyin = "Zhè fú huà zhēn hǎokàn",
        wordChips = listOf("好看:hǎokàn", "真:zhēn", "画:huà", "这:Zhè", "幅:fú"),
        correctAnswer = "这,幅,画,真,好看",
        audioToSpeak = "这幅画真好看。"
    )
)

val bab27Stage1Part2Exercises = listOf(
    Exercise(
        id = "u27_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s1_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u27_s1_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u27_s1_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u27_s1_p2_p1_1", "hobi", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u27_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s1_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u27_s1_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u27_s1_p2_p2_1", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s1_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u27_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花",
        targetPinyin = "huā",
        targetTranslation = "bunga",
        correctAnswer = "bunga",
        audioToSpeak = "花",
        pictureOptions = listOf(
            PictureOption("u27_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u27_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, true),
            PictureOption("u27_s1_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u27_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u27_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸟",
        targetPinyin = "niǎo",
        targetTranslation = "burung",
        correctAnswer = "burung",
        audioToSpeak = "鸟",
        pictureOptions = listOf(
            PictureOption("u27_s1_p2_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u27_s1_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u27_s1_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, true),
            PictureOption("u27_s1_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u27_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s1_p2_q3_1", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s1_p2_q3_2", "画", "huà", "melukis / lukisan"),
            MatchPairItem("u27_s1_p2_q3_3", "花", "huā", "bunga"),
            MatchPairItem("u27_s1_p2_q3_4", "鸟", "niǎo", "burung")
        )
    ),
    Exercise(
        id = "u27_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hobi",
        sentenceWithBlank = "爱好 (________)",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        correctAnswer = "aihao",
        keyboardKeys = listOf("a", "i", "h", "o", "e", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "爱好"
    ),
    Exercise(
        id = "u27_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melukis / lukisan",
        sentenceWithBlank = "画 (________)",
        targetHanzi = "画",
        targetPinyin = "huà",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "画"
    ),
    Exercise(
        id = "u27_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 爱好 是听 音乐和 户外 摄影",
        targetPinyin = "Wǒde àihào shìtīng yīnyuèhé hùwài shèyǐng",
        targetTranslation = "Hobi saya adalah mendengarkan musik dan fotografi alam.",
        options = listOf(
            "Hobi saya adalah mendengarkan musik dan fotografi alam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hobi saya adalah mendengarkan musik dan fotografi alam.",
        audioToSpeak = "我的爱好是听音乐和户外摄影。"
    ),
    Exercise(
        id = "u27_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹用 彩色 铅笔 画了 一座小 房子",
        targetPinyin = "Mèimeiyòng cǎisè qiānbǐ huàle yízuòxiǎo fángzi",
        targetTranslation = "Adik menggambar sebuah rumah kecil dengan pensil warna.",
        options = listOf(
            "Adik menggambar sebuah rumah kecil dengan pensil warna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik menggambar sebuah rumah kecil dengan pensil warna.",
        audioToSpeak = "妹妹用彩色铅笔画了一座小房子。"
    ),
    Exercise(
        id = "u27_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我的 爱好 是听 音乐和 户外 摄影",
        targetPinyin = "Wǒde àihào shìtīng yīnyuèhé hùwài shèyǐng",
        targetTranslation = "Hobi saya adalah mendengarkan musik dan fotografi alam.",
        sentenceWithBlank = "________ saya adalah mendengarkan musik dan fotografi alam.",
        options = listOf("melukis", "hobi", "bunga", "burung"),
        correctAnswer = "hobi",
        audioToSpeak = "我的爱好是听音乐和户外摄影。"
    ),
    Exercise(
        id = "u27_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hobi saya adalah mendengarkan musik dan fotografi alam.",
        targetHanzi = "我的 爱好 是听 音乐和 户外 摄影",
        targetPinyin = "Wǒde àihào shìtīng yīnyuèhé hùwài shèyǐng",
        wordChips = listOf("摄影:shèyǐng", "户外:hùwài", "音乐和:yīnyuèhé", "我的:Wǒde", "爱好:àihào", "是听:shìtīng"),
        correctAnswer = "我的,爱好,是听,音乐和,户外,摄影",
        illustrationRes = 0,
        audioToSpeak = "我的爱好是听音乐和户外摄影。"
    ),
    Exercise(
        id = "u27_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik menggambar sebuah rumah kecil dengan pensil warna.",
        targetHanzi = "妹妹用 彩色 铅笔 画了 一座小 房子",
        targetPinyin = "Mèimeiyòng cǎisè qiānbǐ huàle yízuòxiǎo fángzi",
        wordChips = listOf("彩色:cǎisè", "一座小:yízuòxiǎo", "妹妹用:Mèimeiyòng", "画了:huàle", "房子:fángzi", "铅笔:qiānbǐ"),
        correctAnswer = "妹妹用,彩色,铅笔,画了,一座小,房子",
        audioToSpeak = "妹妹用彩色铅笔画了一座小房子。"
    )
)
