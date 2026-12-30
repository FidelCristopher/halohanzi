package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage1Part1Exercises = listOf(
    Exercise(
        id = "u93_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你生日快乐！",
        targetPinyin = "Zhù nǐ shēngrì kuàilè!",
        targetTranslation = "Selamat ulang tahun untukmu!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("生日:shēngrì", "祝:Zhù", "你:nǐ", "快乐！:kuàilè!"),
        correctAnswer = "祝,你,生日,快乐！",
        audioToSpeak = "祝你生日快乐！"
    ),
    Exercise(
        id = "u93_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一起庆祝新年。",
        targetPinyin = "Dàjiā yìqǐ qìngzhù xīnnián.",
        targetTranslation = "Semua orang bersama-sama merayakan tahun baru.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新年。:xīnnián.", "大家:Dàjiā", "一起:yìqǐ", "庆祝:qìngzhù"),
        correctAnswer = "大家,一起,庆祝,新年。",
        audioToSpeak = "大家一起庆祝新年。"
    ),
    Exercise(
        id = "u93_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你生日快乐！",
        targetPinyin = "Zhù nǐ shēngrì kuàilè!",
        targetTranslation = "Selamat ulang tahun untukmu!",
        sentenceWithBlank = "____ 你 生日 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "快乐！:kuàilè!", "生日:shēngrì", "你:nǐ"),
        correctAnswer = "祝,快乐！",
        audioToSpeak = "祝你生日快乐！"
    ),
    Exercise(
        id = "u93_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一起庆祝新年。",
        targetPinyin = "Dàjiā yìqǐ qìngzhù xīnnián.",
        targetTranslation = "Semua orang bersama-sama merayakan tahun baru.",
        sentenceWithBlank = "____ 一起 庆祝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "新年。:xīnnián.", "一起:yìqǐ", "庆祝:qìngzhù"),
        correctAnswer = "大家,新年。",
        audioToSpeak = "大家一起庆祝新年。"
    ),
    Exercise(
        id = "u93_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节假日",
        targetPinyin = "jiéjiàrì",
        targetTranslation = "Hari libur & perayaan",
        correctAnswer = "Hari libur & perayaan",
        audioToSpeak = "节假日",
        pictureOptions = listOf(
            PictureOption("u93_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u93_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u93_s1_p1_opt1_1", "Hari libur & perayaan", "", R.drawable.art_cal_today, true),
            PictureOption("u93_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u93_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "庆祝",
        targetPinyin = "qìngzhù",
        targetTranslation = "Merayakan",
        correctAnswer = "Merayakan",
        audioToSpeak = "庆祝",
        pictureOptions = listOf(
            PictureOption("u93_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u93_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u93_s1_p1_opt2_1", "Merayakan", "", R.drawable.art_social_party, true),
            PictureOption("u93_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u93_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝",
        targetPinyin = "zhù",
        targetTranslation = "Mendoakan",
        correctAnswer = "Mendoakan",
        audioToSpeak = "祝",
        pictureOptions = listOf(
            PictureOption("u93_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u93_s1_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u93_s1_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u93_s1_p1_q3_pc1_opt3", "Mendoakan", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u93_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s1_p1_m3_1", "节假日", "jiéjiàrì", "Hari libur & perayaan"),
            MatchPairItem("u93_s1_p1_m3_2", "庆祝", "qìngzhù", "Merayakan"),
            MatchPairItem("u93_s1_p1_m3_3", "祝", "zhù", "Mendoakan")
        )
    ),

    Exercise(
        id = "u93_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari libur & perayaan",
        sentenceWithBlank = "节假日 (________)",
        targetHanzi = "节假日",
        targetPinyin = "jiéjiàrì",
        correctAnswer = "jiejiari",
        keyboardKeys = listOf("j", "i", "e", "a", "r", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "节假日"
    ),

    Exercise(
        id = "u93_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merayakan",
        sentenceWithBlank = "庆祝 (________)",
        targetHanzi = "庆祝",
        targetPinyin = "qìngzhù",
        correctAnswer = "qingzhu",
        keyboardKeys = listOf("q", "i", "n", "g", "z", "h", "u", "a", "e", "o", "s", "t"),
        audioToSpeak = "庆祝"
    ),

    Exercise(
        id = "u93_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 生日 快乐！",
        targetPinyin = "Zhù nǐ shēngrì kuàilè!",
        targetTranslation = "Selamat ulang tahun untukmu!",
        correctAnswer = "Selamat ulang tahun untukmu!",
        audioToSpeak = "祝你生日快乐！",
        options = listOf(
            "Selamat ulang tahun untukmu!",
            "Ibu suka jalan-jalan di toko.",
            "Sekolah besok menyelenggarakan lomba.",
            "Akhir bulan ini kami libur."
        )
    ),

    Exercise(
        id = "u93_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 一起 庆祝 新年。",
        targetPinyin = "Dàjiā yìqǐ qìngzhù xīnnián.",
        targetTranslation = "Semua orang bersama-sama merayakan tahun baru.",
        correctAnswer = "Semua orang bersama-sama merayakan tahun baru.",
        illustrationRes = 0,
        audioToSpeak = "大家一起庆祝新年。",
        options = listOf(
            "Semua orang bersama-sama merayakan tahun baru.",
            "Akhir bulan ini kami libur.",
            "Saya dan teman pergi jalan-jalan ke taman.",
            "Kami sering berkomunikasi bersama."
        )
    ),

    Exercise(
        id = "u93_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat ulang tahun untukmu!",
        targetHanzi = "祝 你 生日 快乐！",
        targetPinyin = "Zhù nǐ shēngrì kuàilè!",
        wordChips = listOf("生日:shēngrì", "祝:Zhù", "你:nǐ", "快乐！:kuàilè!"),
        correctAnswer = "祝,你,生日,快乐！",
        illustrationRes = 0,
        audioToSpeak = "祝你生日快乐！"
    ),

    Exercise(
        id = "u93_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang bersama-sama merayakan tahun baru.",
        targetHanzi = "大家 一起 庆祝 新年。",
        targetPinyin = "Dàjiā yìqǐ qìngzhù xīnnián.",
        wordChips = listOf("新年。:xīnnián.", "大家:Dàjiā", "一起:yìqǐ", "庆祝:qìngzhù"),
        correctAnswer = "大家,一起,庆祝,新年。",
        audioToSpeak = "大家一起庆祝新年。"
    )
)

val bab93Stage1Part2Exercises = listOf(
    Exercise(
        id = "u93_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "庆祝",
        targetPinyin = "qìngzhù",
        targetTranslation = "Merayakan",
        correctAnswer = "Merayakan",
        audioToSpeak = "庆祝",
        pictureOptions = listOf(
            PictureOption("u93_s1_p2_opt1_1", "Merayakan", "", R.drawable.art_social_party, true),
            PictureOption("u93_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u93_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u93_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u93_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝",
        targetPinyin = "zhù",
        targetTranslation = "Mendoakan",
        correctAnswer = "Mendoakan",
        audioToSpeak = "祝",
        pictureOptions = listOf(
            PictureOption("u93_s1_p2_opt2_1", "Mendoakan", "", R.drawable.art_rel_care, true),
            PictureOption("u93_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u93_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u93_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u93_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节假日",
        targetPinyin = "jiéjiàrì",
        targetTranslation = "Hari libur & perayaan",
        correctAnswer = "Hari libur & perayaan",
        audioToSpeak = "节假日",
        pictureOptions = listOf(
            PictureOption("u93_s1_p2_q3_pc1_opt1", "Hari libur & perayaan", "", R.drawable.art_cal_today, true),
            PictureOption("u93_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u93_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u93_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u93_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s1_p2_m3_1", "节假日", "jiéjiàrì", "Hari libur & perayaan"),
            MatchPairItem("u93_s1_p2_m3_2", "庆祝", "qìngzhù", "Merayakan"),
            MatchPairItem("u93_s1_p2_m3_3", "祝", "zhù", "Mendoakan")
        )
    ),

    Exercise(
        id = "u93_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merayakan",
        sentenceWithBlank = "庆祝 (________)",
        targetHanzi = "庆祝",
        targetPinyin = "qìngzhù",
        correctAnswer = "qingzhu",
        keyboardKeys = listOf("q", "i", "n", "g", "z", "h", "u", "a", "e", "o", "s", "t"),
        audioToSpeak = "庆祝"
    ),

    Exercise(
        id = "u93_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendoakan",
        sentenceWithBlank = "祝 (________)",
        targetHanzi = "祝",
        targetPinyin = "zhù",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "祝"
    ),

    Exercise(
        id = "u93_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节假日 街上 的 人 很 多。",
        targetPinyin = "Jiéjiàrì jiēshang de rén hěn duō.",
        targetTranslation = "Pada hari libur orang di jalanan sangat banyak.",
        correctAnswer = "Pada hari libur orang di jalanan sangat banyak.",
        audioToSpeak = "节假日街上的人很多。",
        options = listOf(
            "Pada hari libur orang di jalanan sangat banyak.",
            "Sekolah besok menyelenggarakan lomba.",
            "Akhir bulan ini kami libur.",
            "Saya dan teman pergi jalan-jalan ke taman."
        )
    ),

    Exercise(
        id = "u93_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "祝 爷爷 奶奶 身体 健康！",
        targetPinyin = "Zhù yéye nǎinai shēntǐ jiànkāng!",
        targetTranslation = "Semoga kakek dan nenek selalu sehat!",
        correctAnswer = "Semoga kakek dan nenek selalu sehat!",
        illustrationRes = 0,
        audioToSpeak = "祝爷爷奶奶身体健康！",
        options = listOf(
            "Semoga kakek dan nenek selalu sehat!",
            "Saya dan teman pergi jalan-jalan ke taman.",
            "Kami sering berkomunikasi bersama.",
            "Tiongkok memiliki banyak suku bangsa."
        )
    ),

    Exercise(
        id = "u93_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada hari libur orang di jalanan sangat banyak.",
        targetHanzi = "节假日 街上 的 人 很 多。",
        targetPinyin = "Jiéjiàrì jiēshang de rén hěn duō.",
        wordChips = listOf("人:rén", "的:de", "多。:duō.", "街上:jiēshang", "节假日:Jiéjiàrì", "很:hěn"),
        correctAnswer = "节假日,街上,的,人,很,多。",
        illustrationRes = 0,
        audioToSpeak = "节假日街上的人很多。"
    ),

    Exercise(
        id = "u93_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga kakek dan nenek selalu sehat!",
        targetHanzi = "祝 爷爷 奶奶 身体 健康！",
        targetPinyin = "Zhù yéye nǎinai shēntǐ jiànkāng!",
        wordChips = listOf("奶奶:nǎinai", "身体:shēntǐ", "健康！:jiànkāng!", "祝:Zhù", "爷爷:yéye"),
        correctAnswer = "祝,爷爷,奶奶,身体,健康！",
        audioToSpeak = "祝爷爷奶奶身体健康！"
    )
)
