package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab189Stage2Part1Exercises = listOf(
    Exercise(
        id = "u189_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们应该尊重别人的隐私",
        targetPinyin = "Wǒmen yīnggāi zūnzhòng biérén de yǐnsī",
        targetTranslation = "Kita harus menghormati privasi orang lain.",
        dialogueSpeakerText = "大家都是自愿报名当志愿者的",
        dialogueSpeakerPinyin = "Dàjiā dōu shì zìyuàn bàomíng dāng zhìyuànzhě de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("隐私:yǐnsī", "尊重:zūnzhòng", "应该:yīnggāi", "的:de", "我们:Wǒmen", "别人:biérén"),
        correctAnswer = "我们,应该,尊重,别人,的,隐私",
        audioToSpeak = "我们应该尊重别人的隐私"
    ),
    Exercise(
        id = "u189_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都是自愿报名当志愿者的",
        targetPinyin = "Dàjiā dōu shì zìyuàn bàomíng dāng zhìyuànzhě de",
        targetTranslation = "Semua orang mendaftar menjadi relawan secara sukarela.",
        dialogueSpeakerText = "我们应该尊重别人的隐私",
        dialogueSpeakerPinyin = "Wǒmen yīnggāi zūnzhòng biérén de yǐnsī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都:dōu", "自愿:zìyuàn", "的:de", "当:dāng", "是:shì", "志愿者:zhìyuànzhě", "报名:bàomíng", "大家:Dàjiā"),
        correctAnswer = "大家,都,是,自愿,报名,当,志愿者,的",
        audioToSpeak = "大家都是自愿报名当志愿者的"
    ),
    Exercise(
        id = "u189_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们应该尊重别人的隐私",
        targetPinyin = "Wǒmen yīnggāi zūnzhòng biérén de yǐnsī",
        targetTranslation = "Kita harus menghormati privasi orang lain.",
        sentenceWithBlank = "____ 应该 尊重 别人 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "隐私:yǐnsī", "尊重:zūnzhòng", "应该:yīnggāi"),
        correctAnswer = "我们,隐私",
        audioToSpeak = "我们应该尊重别人的隐私"
    ),
    Exercise(
        id = "u189_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都是自愿报名当志愿者的",
        targetPinyin = "Dàjiā dōu shì zìyuàn bàomíng dāng zhìyuànzhě de",
        targetTranslation = "Semua orang mendaftar menjadi relawan secara sukarela.",
        sentenceWithBlank = "____ 都 是 自愿 报名 当 志愿者 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "的:de", "都:dōu", "自愿:zìyuàn"),
        correctAnswer = "大家,的",
        audioToSpeak = "大家都是自愿报名当志愿者的"
    ),
    Exercise(
        id = "u189_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隐私",
        targetPinyin = "yǐnsī",
        targetTranslation = "privasi",
        correctAnswer = "privasi",
        audioToSpeak = "隐私",
        pictureOptions = listOf(
            PictureOption("u189_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u189_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u189_s2_p1_opt1_1", "privasi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u189_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u189_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自愿",
        targetPinyin = "zìyuàn",
        targetTranslation = "sukarela",
        correctAnswer = "sukarela",
        audioToSpeak = "自愿",
        pictureOptions = listOf(
            PictureOption("u189_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u189_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u189_s2_p1_opt2_1", "sukarela", "", R.drawable.art_person_single, true),
            PictureOption("u189_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u189_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只顾",
        targetPinyin = "zhǐgù",
        targetTranslation = "hanya memedulikan",
        correctAnswer = "hanya memedulikan",
        audioToSpeak = "只顾",
        pictureOptions = listOf(
            PictureOption("u189_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u189_s2_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u189_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u189_s2_p1_q3_pc1_opt2", "hanya memedulikan", "", R.drawable.art_person_guru, true)
        )
    ),
    Exercise(
        id = "u189_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s2_p1_m3_1", "隐私", "yǐnsī", "privasi"),
            MatchPairItem("u189_s2_p1_m3_2", "自愿", "zìyuàn", "sukarela"),
            MatchPairItem("u189_s2_p1_m3_3", "只顾", "zhǐgù", "hanya memedulikan")
        )
    ),

    Exercise(
        id = "u189_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "privasi",
        sentenceWithBlank = "隐私 (________)",
        targetHanzi = "隐私",
        targetPinyin = "yǐnsī",
        correctAnswer = "yinsi",
        keyboardKeys = listOf("y", "i", "n", "s", "a", "e", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "隐私"
    ),

    Exercise(
        id = "u189_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sukarela",
        sentenceWithBlank = "自愿 (________)",
        targetHanzi = "自愿",
        targetPinyin = "zìyuàn",
        correctAnswer = "ziyuan",
        keyboardKeys = listOf("z", "i", "y", "u", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "自愿"
    ),

    Exercise(
        id = "u189_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 尊重 别人 的 隐私",
        targetPinyin = "Wǒmen yīnggāi zūnzhòng biérén de yǐnsī",
        targetTranslation = "Kita harus menghormati privasi orang lain.",
        correctAnswer = "Kita harus menghormati privasi orang lain.",
        audioToSpeak = "我们应该尊重别人的隐私",
        options = listOf(
            "Kita harus menghormati privasi orang lain.",
            "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.",
            "Saat berselancar di internet harus jaga privasi pribadi.",
            "Standar estetika setiap orang berbeda-beda."
        )
    ),

    Exercise(
        id = "u189_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 是 自愿 报名 当 志愿者 的",
        targetPinyin = "Dàjiā dōu shì zìyuàn bàomíng dāng zhìyuànzhě de",
        targetTranslation = "Semua orang mendaftar menjadi relawan secara sukarela.",
        correctAnswer = "Semua orang mendaftar menjadi relawan secara sukarela.",
        illustrationRes = 0,
        audioToSpeak = "大家都是自愿报名当志愿者的",
        options = listOf(
            "Semua orang mendaftar menjadi relawan secara sukarela.",
            "Dia memaparkan jalannya peristiwa dengan jelas.",
            "Soal ini tampaknya mudah padahal sangat sulit.",
            "Selera estetika desainer ini sangat unik."
        )
    ),

    Exercise(
        id = "u189_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghormati privasi orang lain.",
        targetHanzi = "我们 应该 尊重 别人 的 隐私",
        targetPinyin = "Wǒmen yīnggāi zūnzhòng biérén de yǐnsī",
        wordChips = listOf("隐私:yǐnsī", "尊重:zūnzhòng", "应该:yīnggāi", "的:de", "我们:Wǒmen", "别人:biérén"),
        correctAnswer = "我们,应该,尊重,别人,的,隐私",
        illustrationRes = 0,
        audioToSpeak = "我们应该尊重别人的隐私"
    ),

    Exercise(
        id = "u189_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang mendaftar menjadi relawan secara sukarela.",
        targetHanzi = "大家 都 是 自愿 报名 当 志愿者 的",
        targetPinyin = "Dàjiā dōu shì zìyuàn bàomíng dāng zhìyuànzhě de",
        wordChips = listOf("都:dōu", "自愿:zìyuàn", "的:de", "当:dāng", "是:shì", "志愿者:zhìyuànzhě", "报名:bàomíng", "大家:Dàjiā"),
        correctAnswer = "大家,都,是,自愿,报名,当,志愿者,的",
        audioToSpeak = "大家都是自愿报名当志愿者的"
    )
)

val bab189Stage2Part2Exercises = listOf(
    Exercise(
        id = "u189_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自愿",
        targetPinyin = "zìyuàn",
        targetTranslation = "sukarela",
        correctAnswer = "sukarela",
        audioToSpeak = "自愿",
        pictureOptions = listOf(
            PictureOption("u189_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u189_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u189_s2_p2_opt1_1", "sukarela", "", R.drawable.art_person_single, true),
            PictureOption("u189_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u189_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只顾",
        targetPinyin = "zhǐgù",
        targetTranslation = "hanya memedulikan",
        correctAnswer = "hanya memedulikan",
        audioToSpeak = "只顾",
        pictureOptions = listOf(
            PictureOption("u189_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u189_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u189_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u189_s2_p2_opt2_1", "hanya memedulikan", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u189_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隐私",
        targetPinyin = "yǐnsī",
        targetTranslation = "privasi",
        correctAnswer = "privasi",
        audioToSpeak = "隐私",
        pictureOptions = listOf(
            PictureOption("u189_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u189_s2_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u189_s2_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u189_s2_p2_q3_pc1_opt3", "privasi", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u189_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s2_p2_m3_1", "隐私", "yǐnsī", "privasi"),
            MatchPairItem("u189_s2_p2_m3_2", "自愿", "zìyuàn", "sukarela"),
            MatchPairItem("u189_s2_p2_m3_3", "只顾", "zhǐgù", "hanya memedulikan")
        )
    ),

    Exercise(
        id = "u189_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sukarela",
        sentenceWithBlank = "自愿 (________)",
        targetHanzi = "自愿",
        targetPinyin = "zìyuàn",
        correctAnswer = "ziyuan",
        keyboardKeys = listOf("z", "i", "y", "u", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "自愿"
    ),

    Exercise(
        id = "u189_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya memedulikan",
        sentenceWithBlank = "只顾 (________)",
        targetHanzi = "只顾",
        targetPinyin = "zhǐgù",
        correctAnswer = "zhigu",
        keyboardKeys = listOf("z", "h", "i", "g", "u", "a", "e", "o", "n", "s", "t", "l"),
        audioToSpeak = "只顾"
    ),

    Exercise(
        id = "u189_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不能 只顾 自己 不 顾 别人",
        targetPinyin = "Bùnéng zhǐgù zìjǐ bú gù biérén",
        targetTranslation = "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.",
        correctAnswer = "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.",
        audioToSpeak = "不能只顾自己不顾别人",
        options = listOf(
            "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.",
            "Saat berselancar di internet harus jaga privasi pribadi.",
            "Standar estetika setiap orang berbeda-beda.",
            "Dia memaparkan jalannya peristiwa dengan jelas."
        )
    ),

    Exercise(
        id = "u189_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "上网 时 要 注意 保护 个人 隐私",
        targetPinyin = "Shàngwǎng shí yào zhùyì bǎohù gèrén yǐnsī",
        targetTranslation = "Saat berselancar di internet harus jaga privasi pribadi.",
        correctAnswer = "Saat berselancar di internet harus jaga privasi pribadi.",
        illustrationRes = 0,
        audioToSpeak = "上网时要注意保护个人隐私",
        options = listOf(
            "Saat berselancar di internet harus jaga privasi pribadi.",
            "Soal ini tampaknya mudah padahal sangat sulit.",
            "Selera estetika desainer ini sangat unik.",
            "Salju lebat musim dingin tahun ini sangat langka."
        )
    ),

    Exercise(
        id = "u189_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.",
        targetHanzi = "不能 只顾 自己 不 顾 别人",
        targetPinyin = "Bùnéng zhǐgù zìjǐ bú gù biérén",
        wordChips = listOf("不能:Bùnéng", "只顾:zhǐgù", "不:bú", "自己:zìjǐ", "顾:gù", "别人:biérén"),
        correctAnswer = "不能,只顾,自己,不,顾,别人",
        illustrationRes = 0,
        audioToSpeak = "不能只顾自己不顾别人"
    ),

    Exercise(
        id = "u189_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berselancar di internet harus jaga privasi pribadi.",
        targetHanzi = "上网 时 要 注意 保护 个人 隐私",
        targetPinyin = "Shàngwǎng shí yào zhùyì bǎohù gèrén yǐnsī",
        wordChips = listOf("要:yào", "上网:Shàngwǎng", "时:shí", "注意:zhùyì", "保护:bǎohù", "隐私:yǐnsī", "个人:gèrén"),
        correctAnswer = "上网,时,要,注意,保护,个人,隐私",
        audioToSpeak = "上网时要注意保护个人隐私"
    )
)
