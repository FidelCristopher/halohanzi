package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 3: Mendesak, Menangis & Puas Hati
 * Kosakata: 急 (jí), 哭 (kū), 满意 (mǎnyì)
 */

val bab51Stage3Part1Exercises = listOf(
    Exercise(
        id = "u51_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "客户对方案非常满意",
        targetPinyin = "Kèhù duì fāngàn fēicháng mǎnyì",
        targetTranslation = "Klien sangat puas dengan rencana tersebut.",
        dialogueSpeakerText = "感人的电影看得她哭了",
        dialogueSpeakerPinyin = "Gǎnrénde diànyǐng kànde tākū le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对:duì", "方案:fāngàn", "客户:Kèhù", "满意:mǎnyì", "非常:fēicháng"),
        correctAnswer = "客户,对,方案,非常,满意",
        audioToSpeak = "客户对方案非常满意。"
    ),
    Exercise(
        id = "u51_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "感人的电影看得她哭了",
        targetPinyin = "Gǎnrénde diànyǐng kànde tākū le",
        targetTranslation = "Film yang mengharukan membuatnya menangis.",
        dialogueSpeakerText = "客户对方案非常满意",
        dialogueSpeakerPinyin = "Kèhù duì fāngàn fēicháng mǎnyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看得:kànde", "电影:diànyǐng", "感人的:Gǎnrénde", "她哭:tākū", "了:le"),
        correctAnswer = "感人的,电影,看得,她哭,了",
        audioToSpeak = "感人的电影看得她哭了。"
    ),
    Exercise(
        id = "u51_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "客户对方案非常满意",
        targetPinyin = "Kèhù duì fāngàn fēicháng mǎnyì",
        targetTranslation = "Klien sangat puas dengan rencana tersebut.",
        sentenceWithBlank = "____ 对 方案 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("客户:Kèhù", "满意:mǎnyì", "对:duì", "方案:fāngàn"),
        correctAnswer = "客户,满意",
        audioToSpeak = "客户对方案非常满意。"
    ),
    Exercise(
        id = "u51_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "感人的电影看得她哭了",
        targetPinyin = "Gǎnrénde diànyǐng kànde tākū le",
        targetTranslation = "Film yang mengharukan membuatnya menangis.",
        sentenceWithBlank = "____ 电影 看得 她哭 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("感人的:Gǎnrénde", "了:le", "看得:kànde", "电影:diànyǐng"),
        correctAnswer = "感人的,了",
        audioToSpeak = "感人的电影看得她哭了。"
    ),
    Exercise(
        id = "u51_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急",
        targetPinyin = "jí",
        targetTranslation = "mendesak / buru-buru",
        correctAnswer = "mendesak / buru-buru",
        audioToSpeak = "急",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u51_s3_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u51_s3_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u51_s3_p1_p1_1", "mendesak / buru-buru", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u51_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哭",
        targetPinyin = "kū",
        targetTranslation = "menangis",
        correctAnswer = "menangis",
        audioToSpeak = "哭",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u51_s3_p1_p2_1", "menangis", "", R.drawable.art_body_mouth, true),
            PictureOption("u51_s3_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u51_s3_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u51_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u51_s3_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u51_s3_p1_q3_pc1_opt4", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s3_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u51_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s3_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u51_s3_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s3_p1_q3_pc2_opt3", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s3_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u51_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p1_q3_1", "急", "jí", "mendesak / buru-buru"),
            MatchPairItem("u51_s3_p1_q3_2", "哭", "kū", "menangis"),
            MatchPairItem("u51_s3_p1_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s3_p1_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / buru-buru",
        sentenceWithBlank = "急 (________)",
        targetHanzi = "急",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "急"
    ),
    Exercise(
        id = "u51_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangis",
        sentenceWithBlank = "哭 (________)",
        targetHanzi = "哭",
        targetPinyin = "kū",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "哭"
    ),
    Exercise(
        id = "u51_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客户 对 方案 非常 满意",
        targetPinyin = "Kèhù duì fāngàn fēicháng mǎnyì",
        targetTranslation = "Klien sangat puas dengan rencana tersebut.",
        options = listOf(
            "Klien sangat puas dengan rencana tersebut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Klien sangat puas dengan rencana tersebut.",
        audioToSpeak = "客户对方案非常满意。"
    ),
    Exercise(
        id = "u51_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感人的 电影 看得 她哭 了",
        targetPinyin = "Gǎnrénde diànyǐng kànde tākū le",
        targetTranslation = "Film yang mengharukan membuatnya menangis.",
        options = listOf(
            "Film yang mengharukan membuatnya menangis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film yang mengharukan membuatnya menangis.",
        audioToSpeak = "感人的电影看得她哭了。"
    ),
    Exercise(
        id = "u51_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "客户 对 方案 非常 满意",
        targetPinyin = "Kèhù duì fāngàn fēicháng mǎnyì",
        targetTranslation = "Klien sangat puas dengan rencana tersebut.",
        sentenceWithBlank = "Arti dari 「急」 adalah ________.",
        options = listOf("gembira", "mendesak", "marah", "sedih"),
        correctAnswer = "mendesak",
        audioToSpeak = "客户对方案非常满意。"
    ),
    Exercise(
        id = "u51_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Klien sangat puas dengan rencana tersebut.",
        targetHanzi = "客户 对 方案 非常 满意",
        targetPinyin = "Kèhù duì fāngàn fēicháng mǎnyì",
        wordChips = listOf("对:duì", "方案:fāngàn", "客户:Kèhù", "满意:mǎnyì", "非常:fēicháng"),
        correctAnswer = "客户,对,方案,非常,满意",
        illustrationRes = 0,
        audioToSpeak = "客户对方案非常满意。"
    ),
    Exercise(
        id = "u51_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film yang mengharukan membuatnya menangis.",
        targetHanzi = "感人的 电影 看得 她哭 了",
        targetPinyin = "Gǎnrénde diànyǐng kànde tākū le",
        wordChips = listOf("看得:kànde", "电影:diànyǐng", "感人的:Gǎnrénde", "她哭:tākū", "了:le"),
        correctAnswer = "感人的,电影,看得,她哭,了",
        audioToSpeak = "感人的电影看得她哭了。"
    )
)

val bab51Stage3Part2Exercises = listOf(
    Exercise(
        id = "u51_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哭",
        targetPinyin = "kū",
        targetTranslation = "menangis",
        correctAnswer = "menangis",
        audioToSpeak = "哭",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u51_s3_p2_p1_1", "menangis", "", R.drawable.art_body_mouth, true),
            PictureOption("u51_s3_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u51_s3_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u51_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满意",
        targetPinyin = "mǎnyì",
        targetTranslation = "puas hati",
        correctAnswer = "puas hati",
        audioToSpeak = "满意",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_p2_1", "puas hati", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u51_s3_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u51_s3_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u51_s3_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u51_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u51_s3_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s3_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u51_s3_p2_q3_pc1_opt4", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true)
        )
    ),
    Exercise(
        id = "u51_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s3_p2_q3_pc2_opt2", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s3_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u51_s3_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s3_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u51_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s3_p2_q3_1", "哭", "kū", "menangis"),
            MatchPairItem("u51_s3_p2_q3_2", "满意", "mǎnyì", "puas hati"),
            MatchPairItem("u51_s3_p2_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s3_p2_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangis",
        sentenceWithBlank = "哭 (________)",
        targetHanzi = "哭",
        targetPinyin = "kū",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "哭"
    ),
    Exercise(
        id = "u51_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puas hati",
        sentenceWithBlank = "满意 (________)",
        targetHanzi = "满意",
        targetPinyin = "mǎnyì",
        correctAnswer = "manyi",
        keyboardKeys = listOf("m", "a", "n", "y", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "满意"
    ),
    Exercise(
        id = "u51_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件事不 急你 可以先 休息一下 明天再 慢慢处理",
        targetPinyin = "Zhèjiànshìbù jínǐ kěyǐxiān xiūxiyíxià míngtiānzài mànmànchǔlǐ",
        targetTranslation = "Urusan ini tidak mendesak, kamu bisa istirahat dulu dan kerjakan santai besok.",
        options = listOf(
            "Urusan ini tidak mendesak, kamu bisa istirahat dulu dan kerjakan santai besok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Urusan ini tidak mendesak, kamu bisa istirahat dulu dan kerjakan santai besok.",
        audioToSpeak = "这件事不急你可以先休息一下明天再慢慢处理。"
    ),
    Exercise(
        id = "u51_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "装修完的 新家宽敞 明亮全家 人都感到 非常 满意",
        targetPinyin = "Zhuāngxiūwánde xīnjiākuānchang míngliàngquánjiā réndōugǎndào fēicháng mǎnyì",
        targetTranslation = "Rumah baru yang selesai direnovasi luas dan terang, seluruh keluarga sangat puas.",
        options = listOf(
            "Rumah baru yang selesai direnovasi luas dan terang, seluruh keluarga sangat puas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah baru yang selesai direnovasi luas dan terang, seluruh keluarga sangat puas.",
        audioToSpeak = "装修完的新家宽敞明亮全家人都感到非常满意。"
    ),
    Exercise(
        id = "u51_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件事不 急你 可以先 休息一下 明天再 慢慢处理",
        targetPinyin = "Zhèjiànshìbù jínǐ kěyǐxiān xiūxiyíxià míngtiānzài mànmànchǔlǐ",
        targetTranslation = "Urusan ini tidak mendesak, kamu bisa istirahat dulu dan kerjakan santai besok.",
        sentenceWithBlank = "Arti dari 「哭」 adalah ________.",
        options = listOf("marah", "sedih", "menangis", "gembira"),
        correctAnswer = "menangis",
        audioToSpeak = "这件事不急你可以先休息一下明天再慢慢处理。"
    ),
    Exercise(
        id = "u51_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Urusan ini tidak mendesak, kamu bisa istirahat dulu dan kerjakan santai besok.",
        targetHanzi = "这件事不 急你 可以先 休息一下 明天再 慢慢处理",
        targetPinyin = "Zhèjiànshìbù jínǐ kěyǐxiān xiūxiyíxià míngtiānzài mànmànchǔlǐ",
        wordChips = listOf("急你:jínǐ", "这件事不:Zhèjiànshìbù", "明天再:míngtiānzài", "可以先:kěyǐxiān", "休息一下:xiūxiyíxià", "慢慢处理:mànmànchǔlǐ"),
        correctAnswer = "这件事不,急你,可以先,休息一下,明天再,慢慢处理",
        illustrationRes = 0,
        audioToSpeak = "这件事不急你可以先休息一下明天再慢慢处理。"
    ),
    Exercise(
        id = "u51_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rumah baru yang selesai direnovasi luas dan terang, seluruh keluarga sangat puas.",
        targetHanzi = "装修完的 新家宽敞 明亮全家 人都感到 非常 满意",
        targetPinyin = "Zhuāngxiūwánde xīnjiākuānchang míngliàngquánjiā réndōugǎndào fēicháng mǎnyì",
        wordChips = listOf("满意:mǎnyì", "装修完的:Zhuāngxiūwánde", "人都感到:réndōugǎndào", "非常:fēicháng", "新家宽敞:xīnjiākuānchang", "明亮全家:míngliàngquánjiā"),
        correctAnswer = "装修完的,新家宽敞,明亮全家,人都感到,非常,满意",
        audioToSpeak = "装修完的新家宽敞明亮全家人都感到非常满意。"
    )
)
