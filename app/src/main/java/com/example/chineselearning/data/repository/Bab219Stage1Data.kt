package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage1Part1Exercises = listOf(
    Exercise(
        id = "u219_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天是许多鸟类筑巢繁殖的季节",
        targetPinyin = "Chūntiān shì xǔduō niǎolèi zhùcháo fánzhí de jìjié",
        targetTranslation = "Musim semi adalah musim banyak burung bersarang dan berkembang biak.",
        dialogueSpeakerText = "海洋馆里巨大的鲨鱼吸引了很多小朋友",
        dialogueSpeakerPinyin = "Hǎiyángguǎn lǐ jùdà de shāyú xīyǐn le hěnduō xiǎopéngyou",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "春天:Chūntiān", "是:shì", "繁殖:fánzhí", "许多:xǔduō", "季节:jìjié", "筑巢:zhùcháo", "鸟类:niǎolèi"),
        correctAnswer = "春天,是,许多,鸟类,筑巢,繁殖,的,季节",
        audioToSpeak = "春天是许多鸟类筑巢繁殖的季节"
    ),
    Exercise(
        id = "u219_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "海洋馆里巨大的鲨鱼吸引了很多小朋友",
        targetPinyin = "Hǎiyángguǎn lǐ jùdà de shāyú xīyǐn le hěnduō xiǎopéngyou",
        targetTranslation = "Hiu besar di akuarium menarik perhatian banyak anak-anak.",
        dialogueSpeakerText = "春天是许多鸟类筑巢繁殖的季节",
        dialogueSpeakerPinyin = "Chūntiān shì xǔduō niǎolèi zhùcháo fánzhí de jìjié",
        dialogueBlankIsFirst = false,
        wordChips = listOf("海洋馆:Hǎiyángguǎn", "小朋友:xiǎopéngyou", "的:de", "巨大:jùdà", "很多:hěnduō", "了:le", "里:lǐ", "鲨鱼:shāyú", "吸引:xīyǐn"),
        correctAnswer = "海洋馆,里,巨大,的,鲨鱼,吸引,了,很多,小朋友",
        audioToSpeak = "海洋馆里巨大的鲨鱼吸引了很多小朋友"
    ),
    Exercise(
        id = "u219_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天是许多鸟类筑巢繁殖的季节",
        targetPinyin = "Chūntiān shì xǔduō niǎolèi zhùcháo fánzhí de jìjié",
        targetTranslation = "Musim semi adalah musim banyak burung bersarang dan berkembang biak.",
        sentenceWithBlank = "____ 是 许多 鸟类 筑巢 繁殖 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "季节:jìjié", "的:de", "是:shì"),
        correctAnswer = "春天,季节",
        audioToSpeak = "春天是许多鸟类筑巢繁殖的季节"
    ),
    Exercise(
        id = "u219_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "海洋馆里巨大的鲨鱼吸引了很多小朋友",
        targetPinyin = "Hǎiyángguǎn lǐ jùdà de shāyú xīyǐn le hěnduō xiǎopéngyou",
        targetTranslation = "Hiu besar di akuarium menarik perhatian banyak anak-anak.",
        sentenceWithBlank = "____ 里 巨大 的 鲨鱼 吸引 了 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("海洋馆:Hǎiyángguǎn", "小朋友:xiǎopéngyou", "的:de", "巨大:jùdà"),
        correctAnswer = "海洋馆,小朋友",
        audioToSpeak = "海洋馆里巨大的鲨鱼吸引了很多小朋友"
    ),
    Exercise(
        id = "u219_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "繁殖",
        targetPinyin = "fánzhí",
        targetTranslation = "berkembang biak",
        correctAnswer = "berkembang biak",
        audioToSpeak = "繁殖",
        pictureOptions = listOf(
            PictureOption("u219_s1_p1_opt1_1", "berkembang biak", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u219_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u219_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u219_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲨鱼",
        targetPinyin = "shāyú",
        targetTranslation = "ikan hiu",
        correctAnswer = "ikan hiu",
        audioToSpeak = "鲨鱼",
        pictureOptions = listOf(
            PictureOption("u219_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u219_s1_p1_opt2_1", "ikan hiu", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u219_s1_p1_opt2_4", "burung", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u219_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特性",
        targetPinyin = "tèxìng",
        targetTranslation = "karakteristik / sifat khas",
        correctAnswer = "karakteristik / sifat khas",
        audioToSpeak = "特性",
        pictureOptions = listOf(
            PictureOption("u219_s1_p1_q3_pc1_opt3", "karakteristik / sifat khas", "", R.drawable.art_log_question, true),
            PictureOption("u219_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u219_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u219_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u219_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s1_p1_m3_1", "繁殖", "fánzhí", "berkembang biak"),
            MatchPairItem("u219_s1_p1_m3_2", "鲨鱼", "shāyú", "ikan hiu"),
            MatchPairItem("u219_s1_p1_m3_3", "特性", "tèxìng", "karakteristik / sifat khas")
        )
    ),

    Exercise(
        id = "u219_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkembang biak",
        sentenceWithBlank = "繁殖 (________)",
        targetHanzi = "繁殖",
        targetPinyin = "fánzhí",
        correctAnswer = "fanzhi",
        keyboardKeys = listOf("f", "a", "n", "z", "h", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "繁殖"
    ),

    Exercise(
        id = "u219_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ikan hiu",
        sentenceWithBlank = "鲨鱼 (________)",
        targetHanzi = "鲨鱼",
        targetPinyin = "shāyú",
        correctAnswer = "shayu",
        keyboardKeys = listOf("s", "h", "a", "y", "u", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "鲨鱼"
    ),

    Exercise(
        id = "u219_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 是 许多 鸟类 筑巢 繁殖 的 季节",
        targetPinyin = "Chūntiān shì xǔduō niǎolèi zhùcháo fánzhí de jìjié",
        targetTranslation = "Musim semi adalah musim banyak burung bersarang dan berkembang biak.",
        correctAnswer = "Musim semi adalah musim banyak burung bersarang dan berkembang biak.",
        audioToSpeak = "春天是许多鸟类筑巢繁殖的季节",
        options = listOf(
            "Musim semi adalah musim banyak burung bersarang dan berkembang biak.",
            "Peralatan usang bertahap tersingkir oleh teknologi baru.",
            "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
            "Saya sering melihat kabar terbaru teman di media sosial."
        )
    ),

    Exercise(
        id = "u219_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "海洋馆 里 巨大 的 鲨鱼 吸引 了 很多 小朋友",
        targetPinyin = "Hǎiyángguǎn lǐ jùdà de shāyú xīyǐn le hěnduō xiǎopéngyou",
        targetTranslation = "Hiu besar di akuarium menarik perhatian banyak anak-anak.",
        correctAnswer = "Hiu besar di akuarium menarik perhatian banyak anak-anak.",
        illustrationRes = 0,
        audioToSpeak = "海洋馆里巨大的鲨鱼吸引了很多小朋友",
        options = listOf(
            "Hiu besar di akuarium menarik perhatian banyak anak-anak.",
            "Saya sering melihat kabar terbaru teman di media sosial.",
            "Sol sepatu lari ini sangat elastis.",
            "Rajin menabur benih di musim semi agar memanen di musim gugur."
        )
    ),

    Exercise(
        id = "u219_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi adalah musim banyak burung bersarang dan berkembang biak.",
        targetHanzi = "春天 是 许多 鸟类 筑巢 繁殖 的 季节",
        targetPinyin = "Chūntiān shì xǔduō niǎolèi zhùcháo fánzhí de jìjié",
        wordChips = listOf("的:de", "春天:Chūntiān", "是:shì", "繁殖:fánzhí", "许多:xǔduō", "季节:jìjié", "筑巢:zhùcháo", "鸟类:niǎolèi"),
        correctAnswer = "春天,是,许多,鸟类,筑巢,繁殖,的,季节",
        illustrationRes = 0,
        audioToSpeak = "春天是许多鸟类筑巢繁殖的季节"
    ),

    Exercise(
        id = "u219_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hiu besar di akuarium menarik perhatian banyak anak-anak.",
        targetHanzi = "海洋馆 里 巨大 的 鲨鱼 吸引 了 很多 小朋友",
        targetPinyin = "Hǎiyángguǎn lǐ jùdà de shāyú xīyǐn le hěnduō xiǎopéngyou",
        wordChips = listOf("海洋馆:Hǎiyángguǎn", "小朋友:xiǎopéngyou", "的:de", "巨大:jùdà", "很多:hěnduō", "了:le", "里:lǐ", "鲨鱼:shāyú", "吸引:xīyǐn"),
        correctAnswer = "海洋馆,里,巨大,的,鲨鱼,吸引,了,很多,小朋友",
        audioToSpeak = "海洋馆里巨大的鲨鱼吸引了很多小朋友"
    )
)

val bab219Stage1Part2Exercises = listOf(
    Exercise(
        id = "u219_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲨鱼",
        targetPinyin = "shāyú",
        targetTranslation = "ikan hiu",
        correctAnswer = "ikan hiu",
        audioToSpeak = "鲨鱼",
        pictureOptions = listOf(
            PictureOption("u219_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u219_s1_p2_opt1_1", "ikan hiu", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u219_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u219_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特性",
        targetPinyin = "tèxìng",
        targetTranslation = "karakteristik / sifat khas",
        correctAnswer = "karakteristik / sifat khas",
        audioToSpeak = "特性",
        pictureOptions = listOf(
            PictureOption("u219_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u219_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u219_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u219_s1_p2_opt2_1", "karakteristik / sifat khas", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u219_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "繁殖",
        targetPinyin = "fánzhí",
        targetTranslation = "berkembang biak",
        correctAnswer = "berkembang biak",
        audioToSpeak = "繁殖",
        pictureOptions = listOf(
            PictureOption("u219_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u219_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u219_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u219_s1_p2_q3_pc1_opt4", "berkembang biak", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u219_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s1_p2_m3_1", "繁殖", "fánzhí", "berkembang biak"),
            MatchPairItem("u219_s1_p2_m3_2", "鲨鱼", "shāyú", "ikan hiu"),
            MatchPairItem("u219_s1_p2_m3_3", "特性", "tèxìng", "karakteristik / sifat khas")
        )
    ),

    Exercise(
        id = "u219_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ikan hiu",
        sentenceWithBlank = "鲨鱼 (________)",
        targetHanzi = "鲨鱼",
        targetPinyin = "shāyú",
        correctAnswer = "shayu",
        keyboardKeys = listOf("s", "h", "a", "y", "u", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "鲨鱼"
    ),

    Exercise(
        id = "u219_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karakteristik / sifat khas",
        sentenceWithBlank = "特性 (________)",
        targetHanzi = "特性",
        targetPinyin = "tèxìng",
        correctAnswer = "texing",
        keyboardKeys = listOf("t", "e", "x", "i", "n", "g", "a", "o", "u", "h", "s", "l"),
        audioToSpeak = "特性"
    ),

    Exercise(
        id = "u219_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 新 材料 具有 轻便 耐高温 的 特性",
        targetPinyin = "Zhèzhǒng xīn cáiliào jùyǒu qīngbiàn nàigāowēn de tèxìng",
        targetTranslation = "Bahan baru ini memiliki sifat ringan dan tahan suhu tinggi.",
        correctAnswer = "Bahan baru ini memiliki sifat ringan dan tahan suhu tinggi.",
        audioToSpeak = "这种新材料具有轻便耐高温的特性",
        options = listOf(
            "Bahan baru ini memiliki sifat ringan dan tahan suhu tinggi.",
            "Perusahaan kami menerapkan sistem jam kerja fleksibel.",
            "Saya sering melihat kabar terbaru teman di media sosial.",
            "Sol sepatu lari ini sangat elastis."
        )
    ),

    Exercise(
        id = "u219_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "保护 海洋 生态 对 鲨鱼 生存 很 重要",
        targetPinyin = "Bǎohù hǎiyáng shēngtài duì shāyú shēngcún hěn zhòngyào",
        targetTranslation = "Melindungi ekosistem laut sangat penting bagi kelangsungan hidup hiu.",
        correctAnswer = "Melindungi ekosistem laut sangat penting bagi kelangsungan hidup hiu.",
        illustrationRes = 0,
        audioToSpeak = "保护海洋生态对鲨鱼生存很重要",
        options = listOf(
            "Melindungi ekosistem laut sangat penting bagi kelangsungan hidup hiu.",
            "Sol sepatu lari ini sangat elastis.",
            "Rajin menabur benih di musim semi agar memanen di musim gugur.",
            "Sekarang banyak desa sudah memakai mesin membantu bertani."
        )
    ),

    Exercise(
        id = "u219_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahan baru ini memiliki sifat ringan dan tahan suhu tinggi.",
        targetHanzi = "这种 新 材料 具有 轻便 耐高温 的 特性",
        targetPinyin = "Zhèzhǒng xīn cáiliào jùyǒu qīngbiàn nàigāowēn de tèxìng",
        wordChips = listOf("这种:Zhèzhǒng", "耐高温:nàigāowēn", "特性:tèxìng", "材料:cáiliào", "的:de", "具有:jùyǒu", "轻便:qīngbiàn", "新:xīn"),
        correctAnswer = "这种,新,材料,具有,轻便,耐高温,的,特性",
        illustrationRes = 0,
        audioToSpeak = "这种新材料具有轻便耐高温的特性"
    ),

    Exercise(
        id = "u219_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi ekosistem laut sangat penting bagi kelangsungan hidup hiu.",
        targetHanzi = "保护 海洋 生态 对 鲨鱼 生存 很 重要",
        targetPinyin = "Bǎohù hǎiyáng shēngtài duì shāyú shēngcún hěn zhòngyào",
        wordChips = listOf("保护:Bǎohù", "海洋:hǎiyáng", "鲨鱼:shāyú", "对:duì", "很:hěn", "生态:shēngtài", "重要:zhòngyào", "生存:shēngcún"),
        correctAnswer = "保护,海洋,生态,对,鲨鱼,生存,很,重要",
        audioToSpeak = "保护海洋生态对鲨鱼生存很重要"
    )
)
