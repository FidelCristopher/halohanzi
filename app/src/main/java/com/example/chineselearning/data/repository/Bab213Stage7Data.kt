package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage7Part1Exercises = listOf(
    Exercise(
        id = "u213_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大雨过后天边出现了一道美丽的彩虹",
        targetPinyin = "Dàyǔ guòhòu tiānbiān chūxiàn le yí dào měilì de cǎihóng",
        targetTranslation = "Setelah hujan deras muncul pelangi indah di cakrawala.",
        dialogueSpeakerText = "骑车上这个陡坡真费力",
        dialogueSpeakerPinyin = "Qíchē shàng zhè gè dǒu pō zhēn fèilì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "过后:guòhòu", "大雨:Dàyǔ", "的:de", "一:yí", "彩虹:cǎihóng", "道:dào", "天边:tiānbiān", "美丽:měilì", "出现:chūxiàn"),
        correctAnswer = "大雨,过后,天边,出现,了,一,道,美丽,的,彩虹",
        audioToSpeak = "大雨过后天边出现了一道美丽的彩虹"
    ),
    Exercise(
        id = "u213_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "骑车上这个陡坡真费力",
        targetPinyin = "Qíchē shàng zhè gè dǒu pō zhēn fèilì",
        targetTranslation = "Bersepeda menaiki tanjakan curam ini sungguh melelahkan.",
        dialogueSpeakerText = "大雨过后天边出现了一道美丽的彩虹",
        dialogueSpeakerPinyin = "Dàyǔ guòhòu tiānbiān chūxiàn le yí dào měilì de cǎihóng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坡:pō", "骑车:Qíchē", "个:gè", "上:shàng", "真:zhēn", "这:zhè", "费力:fèilì", "陡:dǒu"),
        correctAnswer = "骑车,上,这,个,陡,坡,真,费力",
        audioToSpeak = "骑车上这个陡坡真费力"
    ),
    Exercise(
        id = "u213_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大雨过后天边出现了一道美丽的彩虹",
        targetPinyin = "Dàyǔ guòhòu tiānbiān chūxiàn le yí dào měilì de cǎihóng",
        targetTranslation = "Setelah hujan deras muncul pelangi indah di cakrawala.",
        sentenceWithBlank = "____ 过后 天边 出现 了 一 道 美丽 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大雨:Dàyǔ", "彩虹:cǎihóng", "了:le", "过后:guòhòu"),
        correctAnswer = "大雨,彩虹",
        audioToSpeak = "大雨过后天边出现了一道美丽的彩虹"
    ),
    Exercise(
        id = "u213_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "骑车上这个陡坡真费力",
        targetPinyin = "Qíchē shàng zhè gè dǒu pō zhēn fèilì",
        targetTranslation = "Bersepeda menaiki tanjakan curam ini sungguh melelahkan.",
        sentenceWithBlank = "____ 上 这 个 陡 坡 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("骑车:Qíchē", "费力:fèilì", "坡:pō", "个:gè"),
        correctAnswer = "骑车,费力",
        audioToSpeak = "骑车上这个陡坡真费力"
    ),
    Exercise(
        id = "u213_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彩虹",
        targetPinyin = "cǎihóng",
        targetTranslation = "pelangi",
        correctAnswer = "pelangi",
        audioToSpeak = "彩虹",
        pictureOptions = listOf(
            PictureOption("u213_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u213_s7_p1_opt1_1", "pelangi", "", R.drawable.art_weather_sunny, true),
            PictureOption("u213_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u213_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u213_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坡",
        targetPinyin = "pō",
        targetTranslation = "lereng / tanjakan",
        correctAnswer = "lereng / tanjakan",
        audioToSpeak = "坡",
        pictureOptions = listOf(
            PictureOption("u213_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u213_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u213_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s7_p1_opt2_1", "lereng / tanjakan", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u213_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s7_p1_m3_1", "彩虹", "cǎihóng", "pelangi"),
            MatchPairItem("u213_s7_p1_m3_2", "坡", "pō", "lereng / tanjakan")
        )
    ),

    Exercise(
        id = "u213_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelangi",
        sentenceWithBlank = "彩虹 (________)",
        targetHanzi = "彩虹",
        targetPinyin = "cǎihóng",
        correctAnswer = "caihong",
        keyboardKeys = listOf("c", "a", "i", "h", "o", "n", "g", "e", "u", "s", "t", "l"),
        audioToSpeak = "彩虹"
    ),

    Exercise(
        id = "u213_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lereng / tanjakan",
        sentenceWithBlank = "坡 (________)",
        targetHanzi = "坡",
        targetPinyin = "pō",
        correctAnswer = "po",
        keyboardKeys = listOf("p", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "坡"
    ),

    Exercise(
        id = "u213_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大雨 过后 天边 出现 了 一 道 美丽 的 彩虹",
        targetPinyin = "Dàyǔ guòhòu tiānbiān chūxiàn le yí dào měilì de cǎihóng",
        targetTranslation = "Setelah hujan deras muncul pelangi indah di cakrawala.",
        correctAnswer = "Setelah hujan deras muncul pelangi indah di cakrawala.",
        audioToSpeak = "大雨过后天边出现了一道美丽的彩虹",
        options = listOf(
            "Setelah hujan deras muncul pelangi indah di cakrawala.",
            "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda.",
            "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
            "Sungguh beruntung hari ini saya ikut undian ternyata menang."
        )
    ),

    Exercise(
        id = "u213_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "骑车 上 这 个 陡 坡 真 费力",
        targetPinyin = "Qíchē shàng zhè gè dǒu pō zhēn fèilì",
        targetTranslation = "Bersepeda menaiki tanjakan curam ini sungguh melelahkan.",
        correctAnswer = "Bersepeda menaiki tanjakan curam ini sungguh melelahkan.",
        illustrationRes = 0,
        audioToSpeak = "骑车上这个陡坡真费力",
        options = listOf(
            "Bersepeda menaiki tanjakan curam ini sungguh melelahkan.",
            "Dia khusus merekam video tutorial untuk dibagikan ke semua orang.",
            "Setelah hujan deras muncul pelangi indah di cakrawala.",
            "Tanpa melewati hujan badai bagaimana bisa melihat pelangi."
        )
    ),

    Exercise(
        id = "u213_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan deras muncul pelangi indah di cakrawala.",
        targetHanzi = "大雨 过后 天边 出现 了 一 道 美丽 的 彩虹",
        targetPinyin = "Dàyǔ guòhòu tiānbiān chūxiàn le yí dào měilì de cǎihóng",
        wordChips = listOf("了:le", "过后:guòhòu", "大雨:Dàyǔ", "的:de", "一:yí", "彩虹:cǎihóng", "道:dào", "天边:tiānbiān", "美丽:měilì", "出现:chūxiàn"),
        correctAnswer = "大雨,过后,天边,出现,了,一,道,美丽,的,彩虹",
        illustrationRes = 0,
        audioToSpeak = "大雨过后天边出现了一道美丽的彩虹"
    ),

    Exercise(
        id = "u213_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bersepeda menaiki tanjakan curam ini sungguh melelahkan.",
        targetHanzi = "骑车 上 这 个 陡 坡 真 费力",
        targetPinyin = "Qíchē shàng zhè gè dǒu pō zhēn fèilì",
        wordChips = listOf("坡:pō", "骑车:Qíchē", "个:gè", "上:shàng", "真:zhēn", "这:zhè", "费力:fèilì", "陡:dǒu"),
        correctAnswer = "骑车,上,这,个,陡,坡,真,费力",
        audioToSpeak = "骑车上这个陡坡真费力"
    )
)

val bab213Stage7Part2Exercises = listOf(
    Exercise(
        id = "u213_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坡",
        targetPinyin = "pō",
        targetTranslation = "lereng / tanjakan",
        correctAnswer = "lereng / tanjakan",
        audioToSpeak = "坡",
        pictureOptions = listOf(
            PictureOption("u213_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s7_p2_opt1_1", "lereng / tanjakan", "", R.drawable.art_nature_flower, true),
            PictureOption("u213_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u213_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u213_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彩虹",
        targetPinyin = "cǎihóng",
        targetTranslation = "pelangi",
        correctAnswer = "pelangi",
        audioToSpeak = "彩虹",
        pictureOptions = listOf(
            PictureOption("u213_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u213_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u213_s7_p2_q2_pc1_opt3", "pelangi", "", R.drawable.art_weather_sunny, true),
            PictureOption("u213_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u213_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s7_p2_m2_1", "彩虹", "cǎihóng", "pelangi"),
            MatchPairItem("u213_s7_p2_m2_2", "坡", "pō", "lereng / tanjakan")
        )
    ),

    Exercise(
        id = "u213_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lereng / tanjakan",
        sentenceWithBlank = "坡 (________)",
        targetHanzi = "坡",
        targetPinyin = "pō",
        correctAnswer = "po",
        keyboardKeys = listOf("p", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "坡"
    ),

    Exercise(
        id = "u213_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不 经历 风雨 怎么 见 彩虹",
        targetPinyin = "Bù jīnglì fēngyǔ zěnme jiàn cǎihóng",
        targetTranslation = "Tanpa melewati hujan badai bagaimana bisa melihat pelangi.",
        correctAnswer = "Tanpa melewati hujan badai bagaimana bisa melihat pelangi.",
        audioToSpeak = "不经历风雨怎么见彩虹",
        options = listOf(
            "Tanpa melewati hujan badai bagaimana bisa melihat pelangi.",
            "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
            "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
            "Mendapat pujian guru Xiao Ming tersenyum gembira."
        )
    ),

    Exercise(
        id = "u213_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 到了 山 坡 上 开 满 了 野花",
        targetPinyin = "Chūntiān dàole shān pō shàng kāi mǎn le yěhuā",
        targetTranslation = "Musim semi tiba, lereng bukit dipenuhi bunga liar.",
        correctAnswer = "Musim semi tiba, lereng bukit dipenuhi bunga liar.",
        illustrationRes = 0,
        audioToSpeak = "春天到了山坡上开满了野花",
        options = listOf(
            "Musim semi tiba, lereng bukit dipenuhi bunga liar.",
            "Setelah hujan deras muncul pelangi indah di cakrawala.",
            "Bersepeda menaiki tanjakan curam ini sungguh melelahkan.",
            "Tanpa melewati hujan badai bagaimana bisa melihat pelangi."
        )
    ),

    Exercise(
        id = "u213_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tanpa melewati hujan badai bagaimana bisa melihat pelangi.",
        targetHanzi = "不 经历 风雨 怎么 见 彩虹",
        targetPinyin = "Bù jīnglì fēngyǔ zěnme jiàn cǎihóng",
        wordChips = listOf("怎么:zěnme", "风雨:fēngyǔ", "见:jiàn", "彩虹:cǎihóng", "经历:jīnglì", "不:Bù"),
        correctAnswer = "不,经历,风雨,怎么,见,彩虹",
        illustrationRes = 0,
        audioToSpeak = "不经历风雨怎么见彩虹"
    ),

    Exercise(
        id = "u213_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi tiba, lereng bukit dipenuhi bunga liar.",
        targetHanzi = "春天 到了 山 坡 上 开 满 了 野花",
        targetPinyin = "Chūntiān dàole shān pō shàng kāi mǎn le yěhuā",
        wordChips = listOf("山:shān", "到了:dàole", "满:mǎn", "开:kāi", "野花:yěhuā", "了:le", "坡:pō", "上:shàng", "春天:Chūntiān"),
        correctAnswer = "春天,到了,山,坡,上,开,满,了,野花",
        audioToSpeak = "春天到了山坡上开满了野花"
    )
)
