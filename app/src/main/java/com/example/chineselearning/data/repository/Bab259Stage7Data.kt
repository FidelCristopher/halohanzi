package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 259 - Stage 7: Debu & Bayangan
 * Kosakata: 灰尘 (huīchén), 影子 (yǐngzi)
 */

val bab259Stage7Part1Exercises = listOf(
    Exercise(
        id = "u259_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "书架很久没擦上面落了一层灰尘",
        targetPinyin = "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén",
        targetTranslation = "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.",
        dialogueSpeakerText = "傍晚夕阳把我们的影子拉得很长",
        dialogueSpeakerPinyin = "Bàngwǎn xīyáng bǎ wǒmende yǐngzi lāde hěn cháng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("书架:Shūjià", "很久:hěnjiǔ", "没:méi", "上面:shàngmiàn", "擦:cā", "落了:luòle", "灰尘:huīchén", "一层:yìcéng"),
        correctAnswer = "书架,很久,没,擦,上面,落了,一层,灰尘",
        audioToSpeak = "书架很久没擦上面落了一层灰尘。"
    ),
    Exercise(
        id = "u259_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "傍晚夕阳把我们的影子拉得很长",
        targetPinyin = "Bàngwǎn xīyáng bǎ wǒmende yǐngzi lāde hěn cháng",
        targetTranslation = "Matahari senja membuat bayangan kami memanjang jauh.",
        dialogueSpeakerText = "书架很久没擦上面落了一层灰尘",
        dialogueSpeakerPinyin = "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("影子:yǐngzi", "长:cháng", "我们的:wǒmende", "拉得:lāde", "把:bǎ", "很:hěn", "傍晚:Bàngwǎn", "夕阳:xīyáng"),
        correctAnswer = "傍晚,夕阳,把,我们的,影子,拉得,很,长",
        audioToSpeak = "傍晚夕阳把我们的影子拉得很长。"
    ),
    Exercise(
        id = "u259_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "书架很久没擦上面落了一层灰尘",
        targetPinyin = "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén",
        targetTranslation = "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.",
        sentenceWithBlank = "____ 很久 没 擦 上面 落了 一层 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("书架:Shūjià", "灰尘:huīchén", "很久:hěnjiǔ", "没:méi"),
        correctAnswer = "书架,灰尘",
        audioToSpeak = "书架很久没擦上面落了一层灰尘。"
    ),
    Exercise(
        id = "u259_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "傍晚夕阳把我们的影子拉得很长",
        targetPinyin = "Bàngwǎn xīyáng bǎ wǒmende yǐngzi lāde hěn cháng",
        targetTranslation = "Matahari senja membuat bayangan kami memanjang jauh.",
        sentenceWithBlank = "____ 夕阳 把 我们的 影子 拉得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("傍晚:Bàngwǎn", "长:cháng", "影子:yǐngzi", "我们的:wǒmende"),
        correctAnswer = "傍晚,长",
        audioToSpeak = "傍晚夕阳把我们的影子拉得很长。"
    ),
    Exercise(
        id = "u259_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰尘",
        targetPinyin = "huīchén",
        targetTranslation = "debu",
        correctAnswer = "debu",
        audioToSpeak = "灰尘",
        pictureOptions = listOf(
            PictureOption("u259_s7_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u259_s7_p1_p1_1", "debu", "", R.drawable.art_work_clipboard, true),
            PictureOption("u259_s7_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u259_s7_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u259_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影子",
        targetPinyin = "yǐngzi",
        targetTranslation = "bayangan",
        correctAnswer = "bayangan",
        audioToSpeak = "影子",
        pictureOptions = listOf(
            PictureOption("u259_s7_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u259_s7_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u259_s7_p1_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u259_s7_p1_p2_1", "bayangan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u259_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s7_p1_q3_pc1_opt1", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s7_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u259_s7_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u259_s7_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u259_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s7_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u259_s7_p1_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u259_s7_p1_q3_pc2_opt3", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s7_p1_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u259_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s7_p1_q3_1", "灰尘", "huīchén", "debu"),
            MatchPairItem("u259_s7_p1_q3_2", "影子", "yǐngzi", "bayangan"),
            MatchPairItem("u259_s7_p1_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s7_p1_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "debu",
        sentenceWithBlank = "灰尘 (________)",
        targetHanzi = "灰尘",
        targetPinyin = "huīchén",
        correctAnswer = "huichen",
        keyboardKeys = listOf("h", "u", "i", "c", "e", "n", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "灰尘"
    ),
    Exercise(
        id = "u259_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bayangan",
        sentenceWithBlank = "影子 (________)",
        targetHanzi = "影子",
        targetPinyin = "yǐngzi",
        correctAnswer = "yingzi",
        keyboardKeys = listOf("y", "i", "n", "g", "z", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "影子"
    ),
    Exercise(
        id = "u259_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书架 很久 没 擦 上面 落了 一层 灰尘",
        targetPinyin = "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén",
        targetTranslation = "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.",
        options = listOf(
            "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.",
        audioToSpeak = "书架很久没擦上面落了一层灰尘。"
    ),
    Exercise(
        id = "u259_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 夕阳 把 我们的 影子 拉得 很 长",
        targetPinyin = "Bàngwǎn xīyáng bǎ wǒmende yǐngzi lāde hěn cháng",
        targetTranslation = "Matahari senja membuat bayangan kami memanjang jauh.",
        options = listOf(
            "Matahari senja membuat bayangan kami memanjang jauh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Matahari senja membuat bayangan kami memanjang jauh.",
        audioToSpeak = "傍晚夕阳把我们的影子拉得很长。"
    ),
    Exercise(
        id = "u259_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "书架 很久 没 擦 上面 落了 一层 灰尘",
        targetPinyin = "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén",
        targetTranslation = "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.",
        sentenceWithBlank = "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis ________.",
        options = listOf("naik ke atas panggung", "pemeran utama", "debu", "memerankan tokoh"),
        correctAnswer = "debu",
        audioToSpeak = "书架很久没擦上面落了一层灰尘。"
    ),
    Exercise(
        id = "u259_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.",
        targetHanzi = "书架 很久 没 擦 上面 落了 一层 灰尘",
        targetPinyin = "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén",
        wordChips = listOf("书架:Shūjià", "很久:hěnjiǔ", "没:méi", "上面:shàngmiàn", "擦:cā", "落了:luòle", "灰尘:huīchén", "一层:yìcéng"),
        correctAnswer = "书架,很久,没,擦,上面,落了,一层,灰尘",
        illustrationRes = 0,
        audioToSpeak = "书架很久没擦上面落了一层灰尘。"
    ),
    Exercise(
        id = "u259_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Matahari senja membuat bayangan kami memanjang jauh.",
        targetHanzi = "傍晚 夕阳 把 我们的 影子 拉得 很 长",
        targetPinyin = "Bàngwǎn xīyáng bǎ wǒmende yǐngzi lāde hěn cháng",
        wordChips = listOf("影子:yǐngzi", "长:cháng", "我们的:wǒmende", "拉得:lāde", "把:bǎ", "很:hěn", "傍晚:Bàngwǎn", "夕阳:xīyáng"),
        correctAnswer = "傍晚,夕阳,把,我们的,影子,拉得,很,长",
        audioToSpeak = "傍晚夕阳把我们的影子拉得很长。"
    )
)

val bab259Stage7Part2Exercises = listOf(
    Exercise(
        id = "u259_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰尘",
        targetPinyin = "huīchén",
        targetTranslation = "debu",
        correctAnswer = "debu",
        audioToSpeak = "灰尘",
        pictureOptions = listOf(
            PictureOption("u259_s7_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u259_s7_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u259_s7_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u259_s7_p2_p1_1", "debu", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u259_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影子",
        targetPinyin = "yǐngzi",
        targetTranslation = "bayangan",
        correctAnswer = "bayangan",
        audioToSpeak = "影子",
        pictureOptions = listOf(
            PictureOption("u259_s7_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u259_s7_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u259_s7_p2_p2_1", "bayangan", "", R.drawable.art_two_friends, true),
            PictureOption("u259_s7_p2_p2_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u259_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s7_p2_q3_pc1_opt1", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s7_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u259_s7_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u259_s7_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u259_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s7_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u259_s7_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u259_s7_p2_q3_pc2_opt3", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s7_p2_q3_pc2_opt1", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u259_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s7_p2_q3_1", "灰尘", "huīchén", "debu"),
            MatchPairItem("u259_s7_p2_q3_2", "影子", "yǐngzi", "bayangan"),
            MatchPairItem("u259_s7_p2_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s7_p2_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "debu",
        sentenceWithBlank = "灰尘 (________)",
        targetHanzi = "灰尘",
        targetPinyin = "huīchén",
        correctAnswer = "huichen",
        keyboardKeys = listOf("h", "u", "i", "c", "e", "n", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "灰尘"
    ),
    Exercise(
        id = "u259_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bayangan",
        sentenceWithBlank = "影子 (________)",
        targetHanzi = "影子",
        targetPinyin = "yǐngzi",
        correctAnswer = "yingzi",
        keyboardKeys = listOf("y", "i", "n", "g", "z", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "影子"
    ),
    Exercise(
        id = "u259_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大扫除 时 记得 把 窗台 上的 灰尘 擦干净",
        targetPinyin = "Dàsǎochú shí jìde bǎ chuāngtái shàngde huīchén cāgānjìng",
        targetTranslation = "Saat bersih-bersih besar, ingat lap bersih debu di ambang jendela.",
        options = listOf(
            "Saat bersih-bersih besar, ingat lap bersih debu di ambang jendela.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat bersih-bersih besar, ingat lap bersih debu di ambang jendela.",
        audioToSpeak = "大扫除时记得把窗台上的灰尘擦干净。"
    ),
    Exercise(
        id = "u259_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路灯 下 地上 映出 大树 摇晃 的 影子",
        targetPinyin = "Lùdēng xià dìshàng yìngchū dàshù yáohuàng de yǐngzi",
        targetTranslation = "Di bawah lampu jalan, bayangan pohon besar yang bergoyang tampak di tanah.",
        options = listOf(
            "Di bawah lampu jalan, bayangan pohon besar yang bergoyang tampak di tanah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di bawah lampu jalan, bayangan pohon besar yang bergoyang tampak di tanah.",
        audioToSpeak = "路灯下地上映出大树摇晃的影子。"
    ),
    Exercise(
        id = "u259_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大扫除 时 记得 把 窗台 上的 灰尘 擦干净",
        targetPinyin = "Dàsǎochú shí jìde bǎ chuāngtái shàngde huīchén cāgānjìng",
        targetTranslation = "Saat bersih-bersih besar, ingat lap bersih debu di ambang jendela.",
        sentenceWithBlank = "Saat bersih-bersih besar, ingat lap bersih ________ di ambang jendela.",
        options = listOf("naik ke atas panggung", "memerankan tokoh", "debu", "pemeran utama"),
        correctAnswer = "debu",
        audioToSpeak = "大扫除时记得把窗台上的灰尘擦干净。"
    ),
    Exercise(
        id = "u259_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat bersih-bersih besar, ingat lap bersih debu di ambang jendela.",
        targetHanzi = "大扫除 时 记得 把 窗台 上的 灰尘 擦干净",
        targetPinyin = "Dàsǎochú shí jìde bǎ chuāngtái shàngde huīchén cāgānjìng",
        wordChips = listOf("大扫除:Dàsǎochú", "把:bǎ", "擦干净:cāgānjìng", "时:shí", "记得:jìde", "窗台:chuāngtái", "上的:shàngde", "灰尘:huīchén"),
        correctAnswer = "大扫除,时,记得,把,窗台,上的,灰尘,擦干净",
        illustrationRes = 0,
        audioToSpeak = "大扫除时记得把窗台上的灰尘擦干净。"
    ),
    Exercise(
        id = "u259_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di bawah lampu jalan, bayangan pohon besar yang bergoyang tampak di tanah.",
        targetHanzi = "路灯 下 地上 映出 大树 摇晃 的 影子",
        targetPinyin = "Lùdēng xià dìshàng yìngchū dàshù yáohuàng de yǐngzi",
        wordChips = listOf("映出:yìngchū", "路灯:Lùdēng", "的:de", "下:xià", "地上:dìshàng", "影子:yǐngzi", "大树:dàshù", "摇晃:yáohuàng"),
        correctAnswer = "路灯,下,地上,映出,大树,摇晃,的,影子",
        audioToSpeak = "路灯下地上映出大树摇晃的影子。"
    )
)
