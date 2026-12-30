package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab225Stage4Part1Exercises = listOf(
    Exercise(
        id = "u225_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "柔和的月光洒在安静的湖面上",
        targetPinyin = "Róuhé de yuèguāng sǎ zài ānjìng de húmiàn shàng",
        targetTranslation = "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
        dialogueSpeakerText = "夏夜草丛里的萤火虫一闪一闪地发光",
        dialogueSpeakerPinyin = "Xiàyè cǎocóng lǐ de yínghuǒchóng yìshǎnyìshǎn de fāguāng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上:shàng", "在:zài", "的:de", "的:de", "柔和:Róuhé", "湖面:húmiàn", "洒:sǎ", "安静:ānjìng", "月光:yuèguāng"),
        correctAnswer = "柔和,的,月光,洒,在,安静,的,湖面,上",
        audioToSpeak = "柔和的月光洒在安静的湖面上"
    ),
    Exercise(
        id = "u225_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏夜草丛里的萤火虫一闪一闪地发光",
        targetPinyin = "Xiàyè cǎocóng lǐ de yínghuǒchóng yìshǎnyìshǎn de fāguāng",
        targetTranslation = "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
        dialogueSpeakerText = "柔和的月光洒在安静的湖面上",
        dialogueSpeakerPinyin = "Róuhé de yuèguāng sǎ zài ānjìng de húmiàn shàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "里:lǐ", "一闪一闪:yìshǎnyìshǎn", "地:de", "发光:fāguāng", "夏夜:Xiàyè", "萤火虫:yínghuǒchóng", "草丛:cǎocóng"),
        correctAnswer = "夏夜,草丛,里,的,萤火虫,一闪一闪,地,发光",
        audioToSpeak = "夏夜草丛里的萤火虫一闪一闪地发光"
    ),
    Exercise(
        id = "u225_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "柔和的月光洒在安静的湖面上",
        targetPinyin = "Róuhé de yuèguāng sǎ zài ānjìng de húmiàn shàng",
        targetTranslation = "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
        sentenceWithBlank = "____ 的 月光 洒 在 安静 的 湖面 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("柔和:Róuhé", "上:shàng", "在:zài", "的:de"),
        correctAnswer = "柔和,上",
        audioToSpeak = "柔和的月光洒在安静的湖面上"
    ),
    Exercise(
        id = "u225_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏夜草丛里的萤火虫一闪一闪地发光",
        targetPinyin = "Xiàyè cǎocóng lǐ de yínghuǒchóng yìshǎnyìshǎn de fāguāng",
        targetTranslation = "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
        sentenceWithBlank = "____ 草丛 里 的 萤火虫 一闪一闪 地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏夜:Xiàyè", "发光:fāguāng", "的:de", "里:lǐ"),
        correctAnswer = "夏夜,发光",
        audioToSpeak = "夏夜草丛里的萤火虫一闪一闪地发光"
    ),
    Exercise(
        id = "u225_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月光",
        targetPinyin = "yuèguāng",
        targetTranslation = "cahaya bulan",
        correctAnswer = "cahaya bulan",
        audioToSpeak = "月光",
        pictureOptions = listOf(
            PictureOption("u225_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u225_s4_p1_opt1_1", "cahaya bulan", "", R.drawable.art_sun_morning, true),
            PictureOption("u225_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u225_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u225_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发光",
        targetPinyin = "fāguāng",
        targetTranslation = "bersinar / bercahaya",
        correctAnswer = "bersinar / bercahaya",
        audioToSpeak = "发光",
        pictureOptions = listOf(
            PictureOption("u225_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u225_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u225_s4_p1_opt2_1", "bersinar / bercahaya", "", R.drawable.art_sun_morning, true),
            PictureOption("u225_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u225_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时光",
        targetPinyin = "shíguāng",
        targetTranslation = "waktu / masa",
        correctAnswer = "waktu / masa",
        audioToSpeak = "时光",
        pictureOptions = listOf(
            PictureOption("u225_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u225_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u225_s4_p1_q3_pc1_opt2", "waktu / masa", "", R.drawable.art_time_clock, true),
            PictureOption("u225_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u225_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s4_p1_m3_1", "月光", "yuèguāng", "cahaya bulan"),
            MatchPairItem("u225_s4_p1_m3_2", "发光", "fāguāng", "bersinar / bercahaya"),
            MatchPairItem("u225_s4_p1_m3_3", "时光", "shíguāng", "waktu / masa")
        )
    ),

    Exercise(
        id = "u225_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cahaya bulan",
        sentenceWithBlank = "月光 (________)",
        targetHanzi = "月光",
        targetPinyin = "yuèguāng",
        correctAnswer = "yueguang",
        keyboardKeys = listOf("y", "u", "e", "g", "a", "n", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "月光"
    ),

    Exercise(
        id = "u225_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersinar / bercahaya",
        sentenceWithBlank = "发光 (________)",
        targetHanzi = "发光",
        targetPinyin = "fāguāng",
        correctAnswer = "faguang",
        keyboardKeys = listOf("f", "a", "g", "u", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "发光"
    ),

    Exercise(
        id = "u225_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "柔和 的 月光 洒 在 安静 的 湖面 上",
        targetPinyin = "Róuhé de yuèguāng sǎ zài ānjìng de húmiàn shàng",
        targetTranslation = "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
        correctAnswer = "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
        audioToSpeak = "柔和的月光洒在安静的湖面上",
        options = listOf(
            "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
            "Desa kecil di kaki gunung tepi air ini sangat tenang.",
            "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
            "Akhir pekan saya suka pulang ke desa menghirup udara segar."
        )
    ),

    Exercise(
        id = "u225_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏夜 草丛 里 的 萤火虫 一闪一闪 地 发光",
        targetPinyin = "Xiàyè cǎocóng lǐ de yínghuǒchóng yìshǎnyìshǎn de fāguāng",
        targetTranslation = "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
        correctAnswer = "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
        illustrationRes = 0,
        audioToSpeak = "夏夜草丛里的萤火虫一闪一闪地发光",
        options = listOf(
            "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
            "Hargailah setiap masa indah berkumpul bersama keluarga.",
            "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
            "Adegan visual film animasi ini dibuat sangat indah."
        )
    ),

    Exercise(
        id = "u225_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
        targetHanzi = "柔和 的 月光 洒 在 安静 的 湖面 上",
        targetPinyin = "Róuhé de yuèguāng sǎ zài ānjìng de húmiàn shàng",
        wordChips = listOf("上:shàng", "在:zài", "的:de", "的:de", "柔和:Róuhé", "湖面:húmiàn", "洒:sǎ", "安静:ānjìng", "月光:yuèguāng"),
        correctAnswer = "柔和,的,月光,洒,在,安静,的,湖面,上",
        illustrationRes = 0,
        audioToSpeak = "柔和的月光洒在安静的湖面上"
    ),

    Exercise(
        id = "u225_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
        targetHanzi = "夏夜 草丛 里 的 萤火虫 一闪一闪 地 发光",
        targetPinyin = "Xiàyè cǎocóng lǐ de yínghuǒchóng yìshǎnyìshǎn de fāguāng",
        wordChips = listOf("的:de", "里:lǐ", "一闪一闪:yìshǎnyìshǎn", "地:de", "发光:fāguāng", "夏夜:Xiàyè", "萤火虫:yínghuǒchóng", "草丛:cǎocóng"),
        correctAnswer = "夏夜,草丛,里,的,萤火虫,一闪一闪,地,发光",
        audioToSpeak = "夏夜草丛里的萤火虫一闪一闪地发光"
    )
)

val bab225Stage4Part2Exercises = listOf(
    Exercise(
        id = "u225_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发光",
        targetPinyin = "fāguāng",
        targetTranslation = "bersinar / bercahaya",
        correctAnswer = "bersinar / bercahaya",
        audioToSpeak = "发光",
        pictureOptions = listOf(
            PictureOption("u225_s4_p2_opt1_1", "bersinar / bercahaya", "", R.drawable.art_sun_morning, true),
            PictureOption("u225_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u225_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u225_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u225_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时光",
        targetPinyin = "shíguāng",
        targetTranslation = "waktu / masa",
        correctAnswer = "waktu / masa",
        audioToSpeak = "时光",
        pictureOptions = listOf(
            PictureOption("u225_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u225_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u225_s4_p2_opt2_1", "waktu / masa", "", R.drawable.art_time_clock, true),
            PictureOption("u225_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u225_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月光",
        targetPinyin = "yuèguāng",
        targetTranslation = "cahaya bulan",
        correctAnswer = "cahaya bulan",
        audioToSpeak = "月光",
        pictureOptions = listOf(
            PictureOption("u225_s4_p2_q3_pc1_opt3", "cahaya bulan", "", R.drawable.art_sun_morning, true),
            PictureOption("u225_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u225_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u225_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u225_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s4_p2_m3_1", "月光", "yuèguāng", "cahaya bulan"),
            MatchPairItem("u225_s4_p2_m3_2", "发光", "fāguāng", "bersinar / bercahaya"),
            MatchPairItem("u225_s4_p2_m3_3", "时光", "shíguāng", "waktu / masa")
        )
    ),

    Exercise(
        id = "u225_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersinar / bercahaya",
        sentenceWithBlank = "发光 (________)",
        targetHanzi = "发光",
        targetPinyin = "fāguāng",
        correctAnswer = "faguang",
        keyboardKeys = listOf("f", "a", "g", "u", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "发光"
    ),

    Exercise(
        id = "u225_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu / masa",
        sentenceWithBlank = "时光 (________)",
        targetHanzi = "时光",
        targetPinyin = "shíguāng",
        correctAnswer = "shiguang",
        keyboardKeys = listOf("s", "h", "i", "g", "u", "a", "n", "e", "o", "t", "l", "m"),
        audioToSpeak = "时光"
    ),

    Exercise(
        id = "u225_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "和 老朋友 喝茶 聊天 的 时光 总是 过 得 很 快",
        targetPinyin = "Hé lǎopéngyou hēchá liáotiān de shíguāng zǒngshì guò de hěn kuài",
        targetTranslation = "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.",
        correctAnswer = "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.",
        audioToSpeak = "和老朋友喝茶聊天的时光总是过得很快",
        options = listOf(
            "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.",
            "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.",
            "Akhir pekan saya suka pulang ke desa menghirup udara segar.",
            "Cahaya bulan yang lembut menyinari permukaan danau yang tenang."
        )
    ),

    Exercise(
        id = "u225_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "珍惜 与 家人 相聚 的 每 一 段 美好 时光",
        targetPinyin = "Zhēnxī yǔ jiārén xiāngjù de měi yí duàn měihǎo shíguāng",
        targetTranslation = "Hargailah setiap masa indah berkumpul bersama keluarga.",
        correctAnswer = "Hargailah setiap masa indah berkumpul bersama keluarga.",
        illustrationRes = 0,
        audioToSpeak = "珍惜与家人相聚的每一段美好时光",
        options = listOf(
            "Hargailah setiap masa indah berkumpul bersama keluarga.",
            "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
            "Adegan visual film animasi ini dibuat sangat indah.",
            "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan."
        )
    ),

    Exercise(
        id = "u225_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.",
        targetHanzi = "和 老朋友 喝茶 聊天 的 时光 总是 过 得 很 快",
        targetPinyin = "Hé lǎopéngyou hēchá liáotiān de shíguāng zǒngshì guò de hěn kuài",
        wordChips = listOf("聊天:liáotiān", "得:de", "很:hěn", "喝茶:hēchá", "时光:shíguāng", "总是:zǒngshì", "和:Hé", "的:de", "快:kuài", "老朋友:lǎopéngyou", "过:guò"),
        correctAnswer = "和,老朋友,喝茶,聊天,的,时光,总是,过,得,很,快",
        illustrationRes = 0,
        audioToSpeak = "和老朋友喝茶聊天的时光总是过得很快"
    ),

    Exercise(
        id = "u225_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hargailah setiap masa indah berkumpul bersama keluarga.",
        targetHanzi = "珍惜 与 家人 相聚 的 每 一 段 美好 时光",
        targetPinyin = "Zhēnxī yǔ jiārén xiāngjù de měi yí duàn měihǎo shíguāng",
        wordChips = listOf("美好:měihǎo", "一:yí", "家人:jiārén", "时光:shíguāng", "与:yǔ", "珍惜:Zhēnxī", "段:duàn", "每:měi", "相聚:xiāngjù", "的:de"),
        correctAnswer = "珍惜,与,家人,相聚,的,每,一,段,美好,时光",
        audioToSpeak = "珍惜与家人相聚的每一段美好时光"
    )
)
