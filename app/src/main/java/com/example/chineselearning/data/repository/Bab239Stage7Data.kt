package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 239 - Stage 7: Raja & Bulan
 * Kosakata: 国王 (guówáng), 月球 (yuèqiú)
 */

val bab239Stage7Part1Exercises = listOf(
    Exercise(
        id = "u239_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国王",
        targetPinyin = "guówáng",
        targetTranslation = "raja",
        correctAnswer = "raja",
        audioToSpeak = "国王",
        pictureOptions = listOf(
            PictureOption("u239_s7_p1_p1_1", "raja", "", R.drawable.art_work_clipboard, true),
            PictureOption("u239_s7_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u239_s7_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u239_s7_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u239_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月球",
        targetPinyin = "yuèqiú",
        targetTranslation = "bulan (satelit bumi)",
        correctAnswer = "bulan (satelit bumi)",
        audioToSpeak = "月球",
        pictureOptions = listOf(
            PictureOption("u239_s7_p1_p2_1", "bulan (satelit bumi)", "", R.drawable.art_city_village, true),
            PictureOption("u239_s7_p1_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u239_s7_p1_p2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u239_s7_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u239_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s7_p1_q3_1", "国王", "guówáng", "raja"),
            MatchPairItem("u239_s7_p1_q3_2", "月球", "yuèqiú", "bulan (satelit bumi)"),
            MatchPairItem("u239_s7_p1_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s7_p1_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "raja",
        sentenceWithBlank = "国王 (________)",
        targetHanzi = "国王",
        targetPinyin = "guówáng",
        correctAnswer = "guowang",
        keyboardKeys = listOf("g", "u", "o", "w", "a", "n", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "国王"
    ),
    Exercise(
        id = "u239_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan (satelit bumi)",
        sentenceWithBlank = "月球 (________)",
        targetHanzi = "月球",
        targetPinyin = "yuèqiú",
        correctAnswer = "yueqiu",
        keyboardKeys = listOf("y", "u", "e", "q", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "月球"
    ),
    Exercise(
        id = "u239_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "童话 故事 里 有一位 善良的 国王",
        targetPinyin = "Tónghuà gùshi lǐ yǒuyíwèi shànliángde guówáng",
        targetTranslation = "Di dalam cerita dongeng ada seorang raja yang baik hati.",
        options = listOf(
            "Di dalam cerita dongeng ada seorang raja yang baik hati.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam cerita dongeng ada seorang raja yang baik hati.",
        audioToSpeak = "童话故事里有一位善良的国王。"
    ),
    Exercise(
        id = "u239_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人类 早就 实现了 登上 月球 的 梦想",
        targetPinyin = "Rénlèi zǎojiù shíxiànle dēngshàng yuèqiú de mèngxiǎng",
        targetTranslation = "Manusia sejak lama telah mewujudkan impian mendarat di bulan.",
        options = listOf(
            "Manusia sejak lama telah mewujudkan impian mendarat di bulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Manusia sejak lama telah mewujudkan impian mendarat di bulan.",
        audioToSpeak = "人类早就实现了登上月球的梦想。"
    ),
    Exercise(
        id = "u239_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "童话 故事 里 有一位 善良的 国王",
        targetPinyin = "Tónghuà gùshi lǐ yǒuyíwèi shànliángde guówáng",
        targetTranslation = "Di dalam cerita dongeng ada seorang raja yang baik hati.",
        sentenceWithBlank = "Di dalam cerita dongeng ada seorang raja yang baik hati. (arti 国王 = ________)",
        options = listOf("raja", "perdagangan", "merek dagang", "pengeluaran"),
        correctAnswer = "raja",
        audioToSpeak = "童话故事里有一位善良的国王。"
    ),
    Exercise(
        id = "u239_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam cerita dongeng ada seorang raja yang baik hati.",
        targetHanzi = "童话 故事 里 有一位 善良的 国王",
        targetPinyin = "Tónghuà gùshi lǐ yǒuyíwèi shànliángde guówáng",
        wordChips = listOf("童话:Tónghuà", "故事:gùshi", "里:lǐ", "有一位:yǒuyíwèi", "善良的:shànliángde", "国王:guówáng"),
        correctAnswer = "童话,故事,里,有一位,善良的,国王",
        illustrationRes = 0,
        audioToSpeak = "童话故事里有一位善良的国王。"
    ),
    Exercise(
        id = "u239_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Manusia sejak lama telah mewujudkan impian mendarat di bulan.",
        targetHanzi = "人类 早就 实现了 登上 月球 的 梦想",
        targetPinyin = "Rénlèi zǎojiù shíxiànle dēngshàng yuèqiú de mèngxiǎng",
        wordChips = listOf("人类:Rénlèi", "早就:zǎojiù", "实现了:shíxiànle", "登上:dēngshàng", "月球:yuèqiú", "的:de", "梦想:mèngxiǎng"),
        correctAnswer = "人类,早就,实现了,登上,月球,的,梦想",
        audioToSpeak = "人类早就实现了登上月球的梦想。"
    )
)

val bab239Stage7Part2Exercises = listOf(
    Exercise(
        id = "u239_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国王",
        targetPinyin = "guówáng",
        targetTranslation = "raja",
        correctAnswer = "raja",
        audioToSpeak = "国王",
        pictureOptions = listOf(
            PictureOption("u239_s7_p2_p1_1", "raja", "", R.drawable.art_tour_travel, true),
            PictureOption("u239_s7_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u239_s7_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u239_s7_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u239_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月球",
        targetPinyin = "yuèqiú",
        targetTranslation = "bulan (satelit bumi)",
        correctAnswer = "bulan (satelit bumi)",
        audioToSpeak = "月球",
        pictureOptions = listOf(
            PictureOption("u239_s7_p2_p2_1", "bulan (satelit bumi)", "", R.drawable.art_city_village, true),
            PictureOption("u239_s7_p2_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u239_s7_p2_p2_3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u239_s7_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u239_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s7_p2_q3_1", "国王", "guówáng", "raja"),
            MatchPairItem("u239_s7_p2_q3_2", "月球", "yuèqiú", "bulan (satelit bumi)"),
            MatchPairItem("u239_s7_p2_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s7_p2_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "raja",
        sentenceWithBlank = "国王 (________)",
        targetHanzi = "国王",
        targetPinyin = "guówáng",
        correctAnswer = "guowang",
        keyboardKeys = listOf("g", "u", "o", "w", "a", "n", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "国王"
    ),
    Exercise(
        id = "u239_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan (satelit bumi)",
        sentenceWithBlank = "月球 (________)",
        targetHanzi = "月球",
        targetPinyin = "yuèqiú",
        correctAnswer = "yueqiu",
        keyboardKeys = listOf("y", "u", "e", "q", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "月球"
    ),
    Exercise(
        id = "u239_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 望远镜 可以 清楚 看到 月球 表面",
        targetPinyin = "Yòng wàngyuǎnjìng kěyǐ qīngchu kàndào yuèqiú biǎomiàn",
        targetTranslation = "Dengan teleskop kita bisa melihat permukaan bulan dengan jelas.",
        options = listOf(
            "Dengan teleskop kita bisa melihat permukaan bulan dengan jelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dengan teleskop kita bisa melihat permukaan bulan dengan jelas.",
        audioToSpeak = "用望远镜可以清楚看到月球表面。"
    ),
    Exercise(
        id = "u239_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "狮子 常常 被 人们 称为 森林 国王",
        targetPinyin = "Shīzi chángcháng bèi rénmen chēngwéi sēnlín guówáng",
        targetTranslation = "Singa sering dijuluki oleh orang-orang sebagai raja hutan.",
        options = listOf(
            "Singa sering dijuluki oleh orang-orang sebagai raja hutan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Singa sering dijuluki oleh orang-orang sebagai raja hutan.",
        audioToSpeak = "狮子常常被人们称为森林国王。"
    ),
    Exercise(
        id = "u239_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "用 望远镜 可以 清楚 看到 月球 表面",
        targetPinyin = "Yòng wàngyuǎnjìng kěyǐ qīngchu kàndào yuèqiú biǎomiàn",
        targetTranslation = "Dengan teleskop kita bisa melihat permukaan bulan dengan jelas.",
        sentenceWithBlank = "Dengan teleskop kita bisa melihat permukaan bulan dengan jelas. (arti 国王 = ________)",
        options = listOf("raja", "perdagangan", "merek dagang", "pengeluaran"),
        correctAnswer = "raja",
        audioToSpeak = "用望远镜可以清楚看到月球表面。"
    ),
    Exercise(
        id = "u239_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dengan teleskop kita bisa melihat permukaan bulan dengan jelas.",
        targetHanzi = "用 望远镜 可以 清楚 看到 月球 表面",
        targetPinyin = "Yòng wàngyuǎnjìng kěyǐ qīngchu kàndào yuèqiú biǎomiàn",
        wordChips = listOf("用:Yòng", "望远镜:wàngyuǎnjìng", "可以:kěyǐ", "清楚:qīngchu", "看到:kàndào", "月球:yuèqiú", "表面:biǎomiàn"),
        correctAnswer = "用,望远镜,可以,清楚,看到,月球,表面",
        illustrationRes = 0,
        audioToSpeak = "用望远镜可以清楚看到月球表面。"
    ),
    Exercise(
        id = "u239_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Singa sering dijuluki oleh orang-orang sebagai raja hutan.",
        targetHanzi = "狮子 常常 被 人们 称为 森林 国王",
        targetPinyin = "Shīzi chángcháng bèi rénmen chēngwéi sēnlín guówáng",
        wordChips = listOf("狮子:Shīzi", "常常:chángcháng", "被:bèi", "人们:rénmen", "称为:chēngwéi", "森林:sēnlín", "国王:guówáng"),
        correctAnswer = "狮子,常常,被,人们,称为,森林,国王",
        audioToSpeak = "狮子常常被人们称为森林国王。"
    )
)
