package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab215Stage6Part1Exercises = listOf(
    Exercise(
        id = "u215_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "院子里那棵苹果树今年结了很多果子",
        targetPinyin = "Yuànzi lǐ nà kē píngguǒshù jīnnián jiē le hěnduō guǒzi",
        targetTranslation = "Pohon apel di halaman tahun ini berbuah sangat banyak.",
        dialogueSpeakerText = "任何物体在地球上都会受到重力作用",
        dialogueSpeakerPinyin = "Rènhé wùtǐ zài dìqiú shàng dōu huì shòudào zhònglì zuòyòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很多:hěnduō", "里:lǐ", "院子:Yuànzi", "棵:kē", "结:jiē", "果子:guǒzi", "那:nà", "苹果树:píngguǒshù", "今年:jīnnián", "了:le"),
        correctAnswer = "院子,里,那,棵,苹果树,今年,结,了,很多,果子",
        audioToSpeak = "院子里那棵苹果树今年结了很多果子"
    ),
    Exercise(
        id = "u215_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "任何物体在地球上都会受到重力作用",
        targetPinyin = "Rènhé wùtǐ zài dìqiú shàng dōu huì shòudào zhònglì zuòyòng",
        targetTranslation = "Benda apa pun di bumi akan mengalami gaya gravitasi.",
        dialogueSpeakerText = "院子里那棵苹果树今年结了很多果子",
        dialogueSpeakerPinyin = "Yuànzi lǐ nà kē píngguǒshù jīnnián jiē le hěnduō guǒzi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("地球:dìqiú", "重力:zhònglì", "作用:zuòyòng", "任何:Rènhé", "会:huì", "都:dōu", "上:shàng", "物体:wùtǐ", "受到:shòudào", "在:zài"),
        correctAnswer = "任何,物体,在,地球,上,都,会,受到,重力,作用",
        audioToSpeak = "任何物体在地球上都会受到重力作用"
    ),
    Exercise(
        id = "u215_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "院子里那棵苹果树今年结了很多果子",
        targetPinyin = "Yuànzi lǐ nà kē píngguǒshù jīnnián jiē le hěnduō guǒzi",
        targetTranslation = "Pohon apel di halaman tahun ini berbuah sangat banyak.",
        sentenceWithBlank = "____ 里 那 棵 苹果树 今年 结 了 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("院子:Yuànzi", "果子:guǒzi", "很多:hěnduō", "里:lǐ"),
        correctAnswer = "院子,果子",
        audioToSpeak = "院子里那棵苹果树今年结了很多果子"
    ),
    Exercise(
        id = "u215_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "任何物体在地球上都会受到重力作用",
        targetPinyin = "Rènhé wùtǐ zài dìqiú shàng dōu huì shòudào zhònglì zuòyòng",
        targetTranslation = "Benda apa pun di bumi akan mengalami gaya gravitasi.",
        sentenceWithBlank = "____ 物体 在 地球 上 都 会 受到 重力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("任何:Rènhé", "作用:zuòyòng", "地球:dìqiú", "重力:zhònglì"),
        correctAnswer = "任何,作用",
        audioToSpeak = "任何物体在地球上都会受到重力作用"
    ),
    Exercise(
        id = "u215_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结",
        targetPinyin = "jiē",
        targetTranslation = "berbuah / menghasilkan",
        correctAnswer = "berbuah / menghasilkan",
        audioToSpeak = "结",
        pictureOptions = listOf(
            PictureOption("u215_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u215_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u215_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u215_s6_p1_opt1_1", "berbuah / menghasilkan", "", R.drawable.art_target_goal, true)
        )
    ),

    Exercise(
        id = "u215_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物体",
        targetPinyin = "wùtǐ",
        targetTranslation = "benda / objek fisik",
        correctAnswer = "benda / objek fisik",
        audioToSpeak = "物体",
        pictureOptions = listOf(
            PictureOption("u215_s6_p1_opt2_1", "benda / objek fisik", "", R.drawable.art_med_healthy, true),
            PictureOption("u215_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u215_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u215_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肠",
        targetPinyin = "cháng",
        targetTranslation = "usus / sosis",
        correctAnswer = "usus / sosis",
        audioToSpeak = "肠",
        pictureOptions = listOf(
            PictureOption("u215_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u215_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u215_s6_p1_q3_pc1_opt1", "usus / sosis", "", R.drawable.art_med_healthy, true),
            PictureOption("u215_s6_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u215_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s6_p1_m3_1", "结", "jiē", "berbuah / menghasilkan"),
            MatchPairItem("u215_s6_p1_m3_2", "物体", "wùtǐ", "benda / objek fisik"),
            MatchPairItem("u215_s6_p1_m3_3", "肠", "cháng", "usus / sosis")
        )
    ),

    Exercise(
        id = "u215_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbuah / menghasilkan",
        sentenceWithBlank = "结 (________)",
        targetHanzi = "结",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "结"
    ),

    Exercise(
        id = "u215_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda / objek fisik",
        sentenceWithBlank = "物体 (________)",
        targetHanzi = "物体",
        targetPinyin = "wùtǐ",
        correctAnswer = "wuti",
        keyboardKeys = listOf("w", "u", "t", "i", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "物体"
    ),

    Exercise(
        id = "u215_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "院子 里 那 棵 苹果树 今年 结 了 很多 果子",
        targetPinyin = "Yuànzi lǐ nà kē píngguǒshù jīnnián jiē le hěnduō guǒzi",
        targetTranslation = "Pohon apel di halaman tahun ini berbuah sangat banyak.",
        correctAnswer = "Pohon apel di halaman tahun ini berbuah sangat banyak.",
        audioToSpeak = "院子里那棵苹果树今年结了很多果子",
        options = listOf(
            "Pohon apel di halaman tahun ini berbuah sangat banyak.",
            "Film populer ini diadaptasi dari novel berjudul sama.",
            "Penutup artikel ini ditulis sangat kuat.",
            "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga."
        )
    ),

    Exercise(
        id = "u215_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "任何 物体 在 地球 上 都 会 受到 重力 作用",
        targetPinyin = "Rènhé wùtǐ zài dìqiú shàng dōu huì shòudào zhònglì zuòyòng",
        targetTranslation = "Benda apa pun di bumi akan mengalami gaya gravitasi.",
        correctAnswer = "Benda apa pun di bumi akan mengalami gaya gravitasi.",
        illustrationRes = 0,
        audioToSpeak = "任何物体在地球上都会受到重力作用",
        options = listOf(
            "Benda apa pun di bumi akan mengalami gaya gravitasi.",
            "Pohon apel di halaman tahun ini berbuah sangat banyak.",
            "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung.",
            "Sarapan saya makan sebatang sosis panggang dan sebutir telur."
        )
    ),

    Exercise(
        id = "u215_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pohon apel di halaman tahun ini berbuah sangat banyak.",
        targetHanzi = "院子 里 那 棵 苹果树 今年 结 了 很多 果子",
        targetPinyin = "Yuànzi lǐ nà kē píngguǒshù jīnnián jiē le hěnduō guǒzi",
        wordChips = listOf("很多:hěnduō", "里:lǐ", "院子:Yuànzi", "棵:kē", "结:jiē", "果子:guǒzi", "那:nà", "苹果树:píngguǒshù", "今年:jīnnián", "了:le"),
        correctAnswer = "院子,里,那,棵,苹果树,今年,结,了,很多,果子",
        illustrationRes = 0,
        audioToSpeak = "院子里那棵苹果树今年结了很多果子"
    ),

    Exercise(
        id = "u215_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Benda apa pun di bumi akan mengalami gaya gravitasi.",
        targetHanzi = "任何 物体 在 地球 上 都 会 受到 重力 作用",
        targetPinyin = "Rènhé wùtǐ zài dìqiú shàng dōu huì shòudào zhònglì zuòyòng",
        wordChips = listOf("地球:dìqiú", "重力:zhònglì", "作用:zuòyòng", "任何:Rènhé", "会:huì", "都:dōu", "上:shàng", "物体:wùtǐ", "受到:shòudào", "在:zài"),
        correctAnswer = "任何,物体,在,地球,上,都,会,受到,重力,作用",
        audioToSpeak = "任何物体在地球上都会受到重力作用"
    )
)

val bab215Stage6Part2Exercises = listOf(
    Exercise(
        id = "u215_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物体",
        targetPinyin = "wùtǐ",
        targetTranslation = "benda / objek fisik",
        correctAnswer = "benda / objek fisik",
        audioToSpeak = "物体",
        pictureOptions = listOf(
            PictureOption("u215_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u215_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u215_s6_p2_opt1_1", "benda / objek fisik", "", R.drawable.art_med_healthy, true),
            PictureOption("u215_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u215_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肠",
        targetPinyin = "cháng",
        targetTranslation = "usus / sosis",
        correctAnswer = "usus / sosis",
        audioToSpeak = "肠",
        pictureOptions = listOf(
            PictureOption("u215_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u215_s6_p2_opt2_1", "usus / sosis", "", R.drawable.art_med_healthy, true),
            PictureOption("u215_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u215_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u215_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结",
        targetPinyin = "jiē",
        targetTranslation = "berbuah / menghasilkan",
        correctAnswer = "berbuah / menghasilkan",
        audioToSpeak = "结",
        pictureOptions = listOf(
            PictureOption("u215_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u215_s6_p2_q3_pc1_opt3", "berbuah / menghasilkan", "", R.drawable.art_target_goal, true),
            PictureOption("u215_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u215_s6_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u215_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s6_p2_m3_1", "结", "jiē", "berbuah / menghasilkan"),
            MatchPairItem("u215_s6_p2_m3_2", "物体", "wùtǐ", "benda / objek fisik"),
            MatchPairItem("u215_s6_p2_m3_3", "肠", "cháng", "usus / sosis")
        )
    ),

    Exercise(
        id = "u215_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda / objek fisik",
        sentenceWithBlank = "物体 (________)",
        targetHanzi = "物体",
        targetPinyin = "wùtǐ",
        correctAnswer = "wuti",
        keyboardKeys = listOf("w", "u", "t", "i", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "物体"
    ),

    Exercise(
        id = "u215_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usus / sosis",
        sentenceWithBlank = "肠 (________)",
        targetHanzi = "肠",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "肠"
    ),

    Exercise(
        id = "u215_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 吃 膳食 纤维 对 保护 肠 胃 很 有 好处",
        targetPinyin = "Duō chī shànshí xiānwéi duì bǎohù cháng wèi hěn yǒu hǎochù",
        targetTranslation = "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung.",
        correctAnswer = "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung.",
        audioToSpeak = "多吃膳食纤维对保护肠胃很有好处",
        options = listOf(
            "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung.",
            "Penutup artikel ini ditulis sangat kuat.",
            "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga.",
            "Mengantre setengah jam beberapa orang mulai tidak sabar."
        )
    ),

    Exercise(
        id = "u215_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早饭 我 吃 了 一 根 烤 肠 和 一 个 鸡蛋",
        targetPinyin = "Zǎofàn wǒ chī le yì gēn kǎo cháng hé yí gè jīdàn",
        targetTranslation = "Sarapan saya makan sebatang sosis panggang dan sebutir telur.",
        correctAnswer = "Sarapan saya makan sebatang sosis panggang dan sebutir telur.",
        illustrationRes = 0,
        audioToSpeak = "早饭我吃了一根烤肠和一个鸡蛋",
        options = listOf(
            "Sarapan saya makan sebatang sosis panggang dan sebutir telur.",
            "Benda apa pun di bumi akan mengalami gaya gravitasi.",
            "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung.",
            "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya."
        )
    ),

    Exercise(
        id = "u215_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung.",
        targetHanzi = "多 吃 膳食 纤维 对 保护 肠 胃 很 有 好处",
        targetPinyin = "Duō chī shànshí xiānwéi duì bǎohù cháng wèi hěn yǒu hǎochù",
        wordChips = listOf("胃:wèi", "很:hěn", "纤维:xiānwéi", "多:Duō", "保护:bǎohù", "肠:cháng", "膳食:shànshí", "对:duì", "好处:hǎochù", "吃:chī", "有:yǒu"),
        correctAnswer = "多,吃,膳食,纤维,对,保护,肠,胃,很,有,好处",
        illustrationRes = 0,
        audioToSpeak = "多吃膳食纤维对保护肠胃很有好处"
    ),

    Exercise(
        id = "u215_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sarapan saya makan sebatang sosis panggang dan sebutir telur.",
        targetHanzi = "早饭 我 吃 了 一 根 烤 肠 和 一 个 鸡蛋",
        targetPinyin = "Zǎofàn wǒ chī le yì gēn kǎo cháng hé yí gè jīdàn",
        wordChips = listOf("和:hé", "一:yì", "一:yí", "个:gè", "吃:chī", "烤:kǎo", "了:le", "肠:cháng", "根:gēn", "鸡蛋:jīdàn", "我:wǒ", "早饭:Zǎofàn"),
        correctAnswer = "早饭,我,吃,了,一,根,烤,肠,和,一,个,鸡蛋",
        audioToSpeak = "早饭我吃了一根烤肠和一个鸡蛋"
    )
)
