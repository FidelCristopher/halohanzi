package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab215Stage2Part1Exercises = listOf(
    Exercise(
        id = "u215_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷奶奶一辈子都非常勤劳节俭",
        targetPinyin = "Yéye nǎinai yíbèizi dōu fēicháng qínláo jiéjiǎn",
        targetTranslation = "Kakek nenek seumur hidup sangat rajin dan hemat.",
        dialogueSpeakerText = "自动化设备解放了大量重复劳动力",
        dialogueSpeakerPinyin = "Zìdònghuà shèbèi jiěfàng le dàliàng chóngfù láodònglì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("勤劳:qínláo", "爷爷:Yéye", "非常:fēicháng", "都:dōu", "一辈子:yíbèizi", "节俭:jiéjiǎn", "奶奶:nǎinai"),
        correctAnswer = "爷爷,奶奶,一辈子,都,非常,勤劳,节俭",
        audioToSpeak = "爷爷奶奶一辈子都非常勤劳节俭"
    ),
    Exercise(
        id = "u215_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "自动化设备解放了大量重复劳动力",
        targetPinyin = "Zìdònghuà shèbèi jiěfàng le dàliàng chóngfù láodònglì",
        targetTranslation = "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
        dialogueSpeakerText = "爷爷奶奶一辈子都非常勤劳节俭",
        dialogueSpeakerPinyin = "Yéye nǎinai yíbèizi dōu fēicháng qínláo jiéjiǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大量:dàliàng", "了:le", "设备:shèbèi", "解放:jiěfàng", "自动化:Zìdònghuà", "劳动力:láodònglì", "重复:chóngfù"),
        correctAnswer = "自动化,设备,解放,了,大量,重复,劳动力",
        audioToSpeak = "自动化设备解放了大量重复劳动力"
    ),
    Exercise(
        id = "u215_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷奶奶一辈子都非常勤劳节俭",
        targetPinyin = "Yéye nǎinai yíbèizi dōu fēicháng qínláo jiéjiǎn",
        targetTranslation = "Kakek nenek seumur hidup sangat rajin dan hemat.",
        sentenceWithBlank = "____ 奶奶 一辈子 都 非常 勤劳 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "节俭:jiéjiǎn", "勤劳:qínláo", "非常:fēicháng"),
        correctAnswer = "爷爷,节俭",
        audioToSpeak = "爷爷奶奶一辈子都非常勤劳节俭"
    ),
    Exercise(
        id = "u215_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "自动化设备解放了大量重复劳动力",
        targetPinyin = "Zìdònghuà shèbèi jiěfàng le dàliàng chóngfù láodònglì",
        targetTranslation = "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
        sentenceWithBlank = "____ 设备 解放 了 大量 重复 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("自动化:Zìdònghuà", "劳动力:láodònglì", "大量:dàliàng", "了:le"),
        correctAnswer = "自动化,劳动力",
        audioToSpeak = "自动化设备解放了大量重复劳动力"
    ),
    Exercise(
        id = "u215_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勤劳",
        targetPinyin = "qínláo",
        targetTranslation = "rajin / pekerja keras",
        correctAnswer = "rajin / pekerja keras",
        audioToSpeak = "勤劳",
        pictureOptions = listOf(
            PictureOption("u215_s2_p1_opt1_1", "rajin / pekerja keras", "", R.drawable.art_work_office, true),
            PictureOption("u215_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u215_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u215_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u215_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劳动力",
        targetPinyin = "láodònglì",
        targetTranslation = "tenaga kerja",
        correctAnswer = "tenaga kerja",
        audioToSpeak = "劳动力",
        pictureOptions = listOf(
            PictureOption("u215_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u215_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u215_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u215_s2_p1_opt2_1", "tenaga kerja", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u215_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结实",
        targetPinyin = "jiēshi",
        targetTranslation = "kuat / kekar / kokoh",
        correctAnswer = "kuat / kekar / kokoh",
        audioToSpeak = "结实",
        pictureOptions = listOf(
            PictureOption("u215_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u215_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u215_s2_p1_q3_pc1_opt2", "kuat / kekar / kokoh", "", R.drawable.art_med_healthy, true),
            PictureOption("u215_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u215_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s2_p1_m3_1", "勤劳", "qínláo", "rajin / pekerja keras"),
            MatchPairItem("u215_s2_p1_m3_2", "劳动力", "láodònglì", "tenaga kerja"),
            MatchPairItem("u215_s2_p1_m3_3", "结实", "jiēshi", "kuat / kekar / kokoh")
        )
    ),

    Exercise(
        id = "u215_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rajin / pekerja keras",
        sentenceWithBlank = "勤劳 (________)",
        targetHanzi = "勤劳",
        targetPinyin = "qínláo",
        correctAnswer = "qinlao",
        keyboardKeys = listOf("q", "i", "n", "l", "a", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "勤劳"
    ),

    Exercise(
        id = "u215_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga kerja",
        sentenceWithBlank = "劳动力 (________)",
        targetHanzi = "劳动力",
        targetPinyin = "láodònglì",
        correctAnswer = "laodongli",
        keyboardKeys = listOf("l", "a", "o", "d", "n", "g", "i", "e", "u", "h", "s", "t"),
        audioToSpeak = "劳动力"
    ),

    Exercise(
        id = "u215_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 奶奶 一辈子 都 非常 勤劳 节俭",
        targetPinyin = "Yéye nǎinai yíbèizi dōu fēicháng qínláo jiéjiǎn",
        targetTranslation = "Kakek nenek seumur hidup sangat rajin dan hemat.",
        correctAnswer = "Kakek nenek seumur hidup sangat rajin dan hemat.",
        audioToSpeak = "爷爷奶奶一辈子都非常勤劳节俭",
        options = listOf(
            "Kakek nenek seumur hidup sangat rajin dan hemat.",
            "Kursi kayu solid ini buatannya sangat kokoh dan awet.",
            "Rutin berenang membuat tubuhnya semakin kuat.",
            "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni."
        )
    ),

    Exercise(
        id = "u215_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "自动化 设备 解放 了 大量 重复 劳动力",
        targetPinyin = "Zìdònghuà shèbèi jiěfàng le dàliàng chóngfù láodònglì",
        targetTranslation = "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
        correctAnswer = "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
        illustrationRes = 0,
        audioToSpeak = "自动化设备解放了大量重复劳动力",
        options = listOf(
            "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
            "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
            "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
            "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar."
        )
    ),

    Exercise(
        id = "u215_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek nenek seumur hidup sangat rajin dan hemat.",
        targetHanzi = "爷爷 奶奶 一辈子 都 非常 勤劳 节俭",
        targetPinyin = "Yéye nǎinai yíbèizi dōu fēicháng qínláo jiéjiǎn",
        wordChips = listOf("勤劳:qínláo", "爷爷:Yéye", "非常:fēicháng", "都:dōu", "一辈子:yíbèizi", "节俭:jiéjiǎn", "奶奶:nǎinai"),
        correctAnswer = "爷爷,奶奶,一辈子,都,非常,勤劳,节俭",
        illustrationRes = 0,
        audioToSpeak = "爷爷奶奶一辈子都非常勤劳节俭"
    ),

    Exercise(
        id = "u215_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Peralatan otomatis membebaskan banyak tenaga kerja berulang.",
        targetHanzi = "自动化 设备 解放 了 大量 重复 劳动力",
        targetPinyin = "Zìdònghuà shèbèi jiěfàng le dàliàng chóngfù láodònglì",
        wordChips = listOf("大量:dàliàng", "了:le", "设备:shèbèi", "解放:jiěfàng", "自动化:Zìdònghuà", "劳动力:láodònglì", "重复:chóngfù"),
        correctAnswer = "自动化,设备,解放,了,大量,重复,劳动力",
        audioToSpeak = "自动化设备解放了大量重复劳动力"
    )
)

val bab215Stage2Part2Exercises = listOf(
    Exercise(
        id = "u215_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劳动力",
        targetPinyin = "láodònglì",
        targetTranslation = "tenaga kerja",
        correctAnswer = "tenaga kerja",
        audioToSpeak = "劳动力",
        pictureOptions = listOf(
            PictureOption("u215_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u215_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u215_s2_p2_opt1_1", "tenaga kerja", "", R.drawable.art_nature_bird, true),
            PictureOption("u215_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u215_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结实",
        targetPinyin = "jiēshi",
        targetTranslation = "kuat / kekar / kokoh",
        correctAnswer = "kuat / kekar / kokoh",
        audioToSpeak = "结实",
        pictureOptions = listOf(
            PictureOption("u215_s2_p2_opt2_1", "kuat / kekar / kokoh", "", R.drawable.art_med_healthy, true),
            PictureOption("u215_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u215_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u215_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u215_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勤劳",
        targetPinyin = "qínláo",
        targetTranslation = "rajin / pekerja keras",
        correctAnswer = "rajin / pekerja keras",
        audioToSpeak = "勤劳",
        pictureOptions = listOf(
            PictureOption("u215_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u215_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u215_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u215_s2_p2_q3_pc1_opt4", "rajin / pekerja keras", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u215_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s2_p2_m3_1", "勤劳", "qínláo", "rajin / pekerja keras"),
            MatchPairItem("u215_s2_p2_m3_2", "劳动力", "láodònglì", "tenaga kerja"),
            MatchPairItem("u215_s2_p2_m3_3", "结实", "jiēshi", "kuat / kekar / kokoh")
        )
    ),

    Exercise(
        id = "u215_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga kerja",
        sentenceWithBlank = "劳动力 (________)",
        targetHanzi = "劳动力",
        targetPinyin = "láodònglì",
        correctAnswer = "laodongli",
        keyboardKeys = listOf("l", "a", "o", "d", "n", "g", "i", "e", "u", "h", "s", "t"),
        audioToSpeak = "劳动力"
    ),

    Exercise(
        id = "u215_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / kekar / kokoh",
        sentenceWithBlank = "结实 (________)",
        targetHanzi = "结实",
        targetPinyin = "jiēshi",
        correctAnswer = "jieshi",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "结实"
    ),

    Exercise(
        id = "u215_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 把 实木 椅子 做工 非常 结实 耐用",
        targetPinyin = "Zhè bǎ shímù yǐzi zuògōng fēicháng jiēshi nàiyòng",
        targetTranslation = "Kursi kayu solid ini buatannya sangat kokoh dan awet.",
        correctAnswer = "Kursi kayu solid ini buatannya sangat kokoh dan awet.",
        audioToSpeak = "这把实木椅子做工非常结实耐用",
        options = listOf(
            "Kursi kayu solid ini buatannya sangat kokoh dan awet.",
            "Rutin berenang membuat tubuhnya semakin kuat.",
            "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
            "Menghadapi masalah ini kami mengambil langkah yang sesuai."
        )
    ),

    Exercise(
        id = "u215_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坚持 游泳 让 他 的 身体 越来越 结实",
        targetPinyin = "Jiānchí yóuyǒng ràng tā de shēntǐ yuèláiyuè jiēshi",
        targetTranslation = "Rutin berenang membuat tubuhnya semakin kuat.",
        correctAnswer = "Rutin berenang membuat tubuhnya semakin kuat.",
        illustrationRes = 0,
        audioToSpeak = "坚持游泳让他的身体越来越结实",
        options = listOf(
            "Rutin berenang membuat tubuhnya semakin kuat.",
            "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
            "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar.",
            "Banyak penemuan hebat lahir dari kebutuhan sehari-hari."
        )
    ),

    Exercise(
        id = "u215_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kursi kayu solid ini buatannya sangat kokoh dan awet.",
        targetHanzi = "这 把 实木 椅子 做工 非常 结实 耐用",
        targetPinyin = "Zhè bǎ shímù yǐzi zuògōng fēicháng jiēshi nàiyòng",
        wordChips = listOf("椅子:yǐzi", "把:bǎ", "非常:fēicháng", "耐用:nàiyòng", "结实:jiēshi", "实木:shímù", "做工:zuògōng", "这:Zhè"),
        correctAnswer = "这,把,实木,椅子,做工,非常,结实,耐用",
        illustrationRes = 0,
        audioToSpeak = "这把实木椅子做工非常结实耐用"
    ),

    Exercise(
        id = "u215_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rutin berenang membuat tubuhnya semakin kuat.",
        targetHanzi = "坚持 游泳 让 他 的 身体 越来越 结实",
        targetPinyin = "Jiānchí yóuyǒng ràng tā de shēntǐ yuèláiyuè jiēshi",
        wordChips = listOf("越来越:yuèláiyuè", "游泳:yóuyǒng", "他:tā", "坚持:Jiānchí", "身体:shēntǐ", "让:ràng", "结实:jiēshi", "的:de"),
        correctAnswer = "坚持,游泳,让,他,的,身体,越来越,结实",
        audioToSpeak = "坚持游泳让他的身体越来越结实"
    )
)
