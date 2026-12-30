package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab189Stage3Part1Exercises = listOf(
    Exercise(
        id = "u189_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个人的审美标准都不一样",
        targetPinyin = "Měige rén de shěnměi biāozhǔn dōu bù yíyàng",
        targetTranslation = "Standar estetika setiap orang berbeda-beda.",
        dialogueSpeakerText = "他清楚地叙述了事情的经过",
        dialogueSpeakerPinyin = "Tā qīngchu de xùshù le shìqing de jīngguò",
        dialogueBlankIsFirst = true,
        wordChips = listOf("人:rén", "每个:Měige", "一样:yíyàng", "标准:biāozhǔn", "审美:shěnměi", "都:dōu", "的:de", "不:bù"),
        correctAnswer = "每个,人,的,审美,标准,都,不,一样",
        audioToSpeak = "每个人的审美标准都不一样"
    ),
    Exercise(
        id = "u189_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他清楚地叙述了事情的经过",
        targetPinyin = "Tā qīngchu de xùshù le shìqing de jīngguò",
        targetTranslation = "Dia memaparkan jalannya peristiwa dengan jelas.",
        dialogueSpeakerText = "每个人的审美标准都不一样",
        dialogueSpeakerPinyin = "Měige rén de shěnměi biāozhǔn dōu bù yíyàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("清楚:qīngchu", "他:Tā", "了:le", "经过:jīngguò", "地:de", "叙述:xùshù", "事情:shìqing", "的:de"),
        correctAnswer = "他,清楚,地,叙述,了,事情,的,经过",
        audioToSpeak = "他清楚地叙述了事情的经过"
    ),
    Exercise(
        id = "u189_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个人的审美标准都不一样",
        targetPinyin = "Měige rén de shěnměi biāozhǔn dōu bù yíyàng",
        targetTranslation = "Standar estetika setiap orang berbeda-beda.",
        sentenceWithBlank = "____ 人 的 审美 标准 都 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个:Měige", "一样:yíyàng", "人:rén", "标准:biāozhǔn"),
        correctAnswer = "每个,一样",
        audioToSpeak = "每个人的审美标准都不一样"
    ),
    Exercise(
        id = "u189_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他清楚地叙述了事情的经过",
        targetPinyin = "Tā qīngchu de xùshù le shìqing de jīngguò",
        targetTranslation = "Dia memaparkan jalannya peristiwa dengan jelas.",
        sentenceWithBlank = "____ 清楚 地 叙述 了 事情 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "经过:jīngguò", "清楚:qīngchu", "了:le"),
        correctAnswer = "他,经过",
        audioToSpeak = "他清楚地叙述了事情的经过"
    ),
    Exercise(
        id = "u189_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "审美",
        targetPinyin = "shěnměi",
        targetTranslation = "estetika / selera keindahan",
        correctAnswer = "estetika / selera keindahan",
        audioToSpeak = "审美",
        pictureOptions = listOf(
            PictureOption("u189_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u189_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u189_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u189_s3_p1_opt1_1", "estetika / selera keindahan", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u189_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叙述",
        targetPinyin = "xùshù",
        targetTranslation = "menceritakan / memaparkan",
        correctAnswer = "menceritakan / memaparkan",
        audioToSpeak = "叙述",
        pictureOptions = listOf(
            PictureOption("u189_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u189_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u189_s3_p1_opt2_1", "menceritakan / memaparkan", "", R.drawable.art_body_mouth, true),
            PictureOption("u189_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u189_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看似",
        targetPinyin = "kànsì",
        targetTranslation = "tampaknya / kelihatannya",
        correctAnswer = "tampaknya / kelihatannya",
        audioToSpeak = "看似",
        pictureOptions = listOf(
            PictureOption("u189_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u189_s3_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u189_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u189_s3_p1_q3_pc1_opt4", "tampaknya / kelihatannya", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u189_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s3_p1_m3_1", "审美", "shěnměi", "estetika / selera keindahan"),
            MatchPairItem("u189_s3_p1_m3_2", "叙述", "xùshù", "menceritakan / memaparkan"),
            MatchPairItem("u189_s3_p1_m3_3", "看似", "kànsì", "tampaknya / kelihatannya")
        )
    ),

    Exercise(
        id = "u189_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "estetika / selera keindahan",
        sentenceWithBlank = "审美 (________)",
        targetHanzi = "审美",
        targetPinyin = "shěnměi",
        correctAnswer = "shenmei",
        keyboardKeys = listOf("s", "h", "e", "n", "m", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "审美"
    ),

    Exercise(
        id = "u189_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menceritakan / memaparkan",
        sentenceWithBlank = "叙述 (________)",
        targetHanzi = "叙述",
        targetPinyin = "xùshù",
        correctAnswer = "xushu",
        keyboardKeys = listOf("x", "u", "s", "h", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "叙述"
    ),

    Exercise(
        id = "u189_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人 的 审美 标准 都 不 一样",
        targetPinyin = "Měige rén de shěnměi biāozhǔn dōu bù yíyàng",
        targetTranslation = "Standar estetika setiap orang berbeda-beda.",
        correctAnswer = "Standar estetika setiap orang berbeda-beda.",
        audioToSpeak = "每个人的审美标准都不一样",
        options = listOf(
            "Standar estetika setiap orang berbeda-beda.",
            "Saat berselancar di internet harus jaga privasi pribadi.",
            "Dia memaparkan jalannya peristiwa dengan jelas.",
            "Soal ini tampaknya mudah padahal sangat sulit."
        )
    ),

    Exercise(
        id = "u189_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 清楚 地 叙述 了 事情 的 经过",
        targetPinyin = "Tā qīngchu de xùshù le shìqing de jīngguò",
        targetTranslation = "Dia memaparkan jalannya peristiwa dengan jelas.",
        correctAnswer = "Dia memaparkan jalannya peristiwa dengan jelas.",
        illustrationRes = 0,
        audioToSpeak = "他清楚地叙述了事情的经过",
        options = listOf(
            "Dia memaparkan jalannya peristiwa dengan jelas.",
            "Salju lebat musim dingin tahun ini sangat langka.",
            "Kepala sekolah besok akan menemui tamu yang berkunjung.",
            "Perusahaan ini menguasai pangsa pasar yang sangat besar."
        )
    ),

    Exercise(
        id = "u189_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Standar estetika setiap orang berbeda-beda.",
        targetHanzi = "每个 人 的 审美 标准 都 不 一样",
        targetPinyin = "Měige rén de shěnměi biāozhǔn dōu bù yíyàng",
        wordChips = listOf("人:rén", "每个:Měige", "一样:yíyàng", "标准:biāozhǔn", "审美:shěnměi", "都:dōu", "的:de", "不:bù"),
        correctAnswer = "每个,人,的,审美,标准,都,不,一样",
        illustrationRes = 0,
        audioToSpeak = "每个人的审美标准都不一样"
    ),

    Exercise(
        id = "u189_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memaparkan jalannya peristiwa dengan jelas.",
        targetHanzi = "他 清楚 地 叙述 了 事情 的 经过",
        targetPinyin = "Tā qīngchu de xùshù le shìqing de jīngguò",
        wordChips = listOf("清楚:qīngchu", "他:Tā", "了:le", "经过:jīngguò", "地:de", "叙述:xùshù", "事情:shìqing", "的:de"),
        correctAnswer = "他,清楚,地,叙述,了,事情,的,经过",
        audioToSpeak = "他清楚地叙述了事情的经过"
    )
)

val bab189Stage3Part2Exercises = listOf(
    Exercise(
        id = "u189_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叙述",
        targetPinyin = "xùshù",
        targetTranslation = "menceritakan / memaparkan",
        correctAnswer = "menceritakan / memaparkan",
        audioToSpeak = "叙述",
        pictureOptions = listOf(
            PictureOption("u189_s3_p2_opt1_1", "menceritakan / memaparkan", "", R.drawable.art_body_mouth, true),
            PictureOption("u189_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u189_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u189_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u189_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看似",
        targetPinyin = "kànsì",
        targetTranslation = "tampaknya / kelihatannya",
        correctAnswer = "tampaknya / kelihatannya",
        audioToSpeak = "看似",
        pictureOptions = listOf(
            PictureOption("u189_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u189_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u189_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u189_s3_p2_opt2_1", "tampaknya / kelihatannya", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u189_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "审美",
        targetPinyin = "shěnměi",
        targetTranslation = "estetika / selera keindahan",
        correctAnswer = "estetika / selera keindahan",
        audioToSpeak = "审美",
        pictureOptions = listOf(
            PictureOption("u189_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u189_s3_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u189_s3_p2_q3_pc1_opt3", "estetika / selera keindahan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u189_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u189_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s3_p2_m3_1", "审美", "shěnměi", "estetika / selera keindahan"),
            MatchPairItem("u189_s3_p2_m3_2", "叙述", "xùshù", "menceritakan / memaparkan"),
            MatchPairItem("u189_s3_p2_m3_3", "看似", "kànsì", "tampaknya / kelihatannya")
        )
    ),

    Exercise(
        id = "u189_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menceritakan / memaparkan",
        sentenceWithBlank = "叙述 (________)",
        targetHanzi = "叙述",
        targetPinyin = "xùshù",
        correctAnswer = "xushu",
        keyboardKeys = listOf("x", "u", "s", "h", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "叙述"
    ),

    Exercise(
        id = "u189_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampaknya / kelihatannya",
        sentenceWithBlank = "看似 (________)",
        targetHanzi = "看似",
        targetPinyin = "kànsì",
        correctAnswer = "kansi",
        keyboardKeys = listOf("k", "a", "n", "s", "i", "e", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "看似"
    ),

    Exercise(
        id = "u189_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 道 题 看似 简单 其实 很 难",
        targetPinyin = "Zhè dào tí kànsì jiǎndān qíshí hěn nán",
        targetTranslation = "Soal ini tampaknya mudah padahal sangat sulit.",
        correctAnswer = "Soal ini tampaknya mudah padahal sangat sulit.",
        audioToSpeak = "这道题看似简单其实很难",
        options = listOf(
            "Soal ini tampaknya mudah padahal sangat sulit.",
            "Standar estetika setiap orang berbeda-beda.",
            "Dia memaparkan jalannya peristiwa dengan jelas.",
            "Selera estetika desainer ini sangat unik."
        )
    ),

    Exercise(
        id = "u189_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 位 设计师 的 审美 很 独特",
        targetPinyin = "Zhè wèi shèjìshī de shěnměi hěn dútè",
        targetTranslation = "Selera estetika desainer ini sangat unik.",
        correctAnswer = "Selera estetika desainer ini sangat unik.",
        illustrationRes = 0,
        audioToSpeak = "这位设计师的审美很独特",
        options = listOf(
            "Selera estetika desainer ini sangat unik.",
            "Kepala sekolah besok akan menemui tamu yang berkunjung.",
            "Perusahaan ini menguasai pangsa pasar yang sangat besar.",
            "Tumbuhan ini sangat langka di alam liar."
        )
    ),

    Exercise(
        id = "u189_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal ini tampaknya mudah padahal sangat sulit.",
        targetHanzi = "这 道 题 看似 简单 其实 很 难",
        targetPinyin = "Zhè dào tí kànsì jiǎndān qíshí hěn nán",
        wordChips = listOf("看似:kànsì", "简单:jiǎndān", "很:hěn", "道:dào", "难:nán", "题:tí", "这:Zhè", "其实:qíshí"),
        correctAnswer = "这,道,题,看似,简单,其实,很,难",
        illustrationRes = 0,
        audioToSpeak = "这道题看似简单其实很难"
    ),

    Exercise(
        id = "u189_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selera estetika desainer ini sangat unik.",
        targetHanzi = "这 位 设计师 的 审美 很 独特",
        targetPinyin = "Zhè wèi shèjìshī de shěnměi hěn dútè",
        wordChips = listOf("很:hěn", "的:de", "这:Zhè", "设计师:shèjìshī", "审美:shěnměi", "位:wèi", "独特:dútè"),
        correctAnswer = "这,位,设计师,的,审美,很,独特",
        audioToSpeak = "这位设计师的审美很独特"
    )
)
