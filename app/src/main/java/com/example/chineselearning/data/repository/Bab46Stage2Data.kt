package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 46 - Stage 2: Lapangan Bola, Tenis & Bulu Tangkis
 * Kosakata: 球场 (qiúchǎng), 网球 (wǎngqiú), 羽毛球 (yǔmáoqiú)
 */

val bab46Stage2Part1Exercises = listOf(
    Exercise(
        id = "u46_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末一起去打羽毛球吧",
        targetPinyin = "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba",
        targetTranslation = "Akhir pekan yuk main bulu tangkis bareng.",
        dialogueSpeakerText = "傍晚球场上满是锻炼的人",
        dialogueSpeakerPinyin = "Bàngwǎn qiúchǎng shàngmǎnshì duànliàn derén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("羽毛球:yǔmáoqiú", "去打:qùdǎ", "一起:yìqǐ", "吧:ba", "周末:Zhōumò"),
        correctAnswer = "周末,一起,去打,羽毛球,吧",
        audioToSpeak = "周末一起去打羽毛球吧。"
    ),
    Exercise(
        id = "u46_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "傍晚球场上满是锻炼的人",
        targetPinyin = "Bàngwǎn qiúchǎng shàngmǎnshì duànliàn derén",
        targetTranslation = "Sore hari lapangan bola penuh orang berolahraga.",
        dialogueSpeakerText = "周末一起去打羽毛球吧",
        dialogueSpeakerPinyin = "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("傍晚:Bàngwǎn", "锻炼:duànliàn", "球场:qiúchǎng", "上满是:shàngmǎnshì", "的人:derén"),
        correctAnswer = "傍晚,球场,上满是,锻炼,的人",
        audioToSpeak = "傍晚球场上满是锻炼的人。"
    ),
    Exercise(
        id = "u46_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末一起去打羽毛球吧",
        targetPinyin = "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba",
        targetTranslation = "Akhir pekan yuk main bulu tangkis bareng.",
        sentenceWithBlank = "____ 一起 去打 羽毛球 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "吧:ba", "羽毛球:yǔmáoqiú", "去打:qùdǎ"),
        correctAnswer = "周末,吧",
        audioToSpeak = "周末一起去打羽毛球吧。"
    ),
    Exercise(
        id = "u46_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "傍晚球场上满是锻炼的人",
        targetPinyin = "Bàngwǎn qiúchǎng shàngmǎnshì duànliàn derén",
        targetTranslation = "Sore hari lapangan bola penuh orang berolahraga.",
        sentenceWithBlank = "____ 球场 上满是 锻炼 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("傍晚:Bàngwǎn", "的人:derén", "锻炼:duànliàn", "球场:qiúchǎng"),
        correctAnswer = "傍晚,的人",
        audioToSpeak = "傍晚球场上满是锻炼的人。"
    ),
    Exercise(
        id = "u46_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        targetTranslation = "lapangan bola",
        correctAnswer = "lapangan bola",
        audioToSpeak = "球场",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s2_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u46_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u46_s2_p1_p1_1", "lapangan bola", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u46_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        targetTranslation = "tenis lapangan",
        correctAnswer = "tenis lapangan",
        audioToSpeak = "网球",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u46_s2_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u46_s2_p1_p2_1", "tenis lapangan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u46_s2_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u46_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_q3_pc1_opt2", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u46_s2_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u46_s2_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u46_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s2_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u46_s2_p1_q3_pc2_opt1", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s2_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u46_s2_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u46_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p1_q3_1", "球场", "qiúchǎng", "lapangan bola"),
            MatchPairItem("u46_s2_p1_q3_2", "网球", "wǎngqiú", "tenis lapangan"),
            MatchPairItem("u46_s2_p1_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s2_p1_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lapangan bola",
        sentenceWithBlank = "球场 (________)",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        correctAnswer = "qiuchang",
        keyboardKeys = listOf("q", "i", "u", "c", "h", "a", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "球场"
    ),
    Exercise(
        id = "u46_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenis lapangan",
        sentenceWithBlank = "网球 (________)",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        correctAnswer = "wangqiu",
        keyboardKeys = listOf("w", "a", "n", "g", "q", "i", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "网球"
    ),
    Exercise(
        id = "u46_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 一起 去打 羽毛球 吧",
        targetPinyin = "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba",
        targetTranslation = "Akhir pekan yuk main bulu tangkis bareng.",
        options = listOf(
            "Akhir pekan yuk main bulu tangkis bareng.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan yuk main bulu tangkis bareng.",
        audioToSpeak = "周末一起去打羽毛球吧。"
    ),
    Exercise(
        id = "u46_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 球场 上满是 锻炼 的人",
        targetPinyin = "Bàngwǎn qiúchǎng shàngmǎnshì duànliàn derén",
        targetTranslation = "Sore hari lapangan bola penuh orang berolahraga.",
        options = listOf(
            "Sore hari lapangan bola penuh orang berolahraga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore hari lapangan bola penuh orang berolahraga.",
        audioToSpeak = "傍晚球场上满是锻炼的人。"
    ),
    Exercise(
        id = "u46_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 一起 去打 羽毛球 吧",
        targetPinyin = "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba",
        targetTranslation = "Akhir pekan yuk main bulu tangkis bareng.",
        sentenceWithBlank = "Arti dari 「球场」 adalah ________.",
        options = listOf("pekan olahraga", "lapangan bola", "atlet", "pertandingan"),
        correctAnswer = "lapangan bola",
        audioToSpeak = "周末一起去打羽毛球吧。"
    ),
    Exercise(
        id = "u46_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan yuk main bulu tangkis bareng.",
        targetHanzi = "周末 一起 去打 羽毛球 吧",
        targetPinyin = "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba",
        wordChips = listOf("羽毛球:yǔmáoqiú", "去打:qùdǎ", "一起:yìqǐ", "吧:ba", "周末:Zhōumò"),
        correctAnswer = "周末,一起,去打,羽毛球,吧",
        illustrationRes = 0,
        audioToSpeak = "周末一起去打羽毛球吧。"
    ),
    Exercise(
        id = "u46_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sore hari lapangan bola penuh orang berolahraga.",
        targetHanzi = "傍晚 球场 上满是 锻炼 的人",
        targetPinyin = "Bàngwǎn qiúchǎng shàngmǎnshì duànliàn derén",
        wordChips = listOf("傍晚:Bàngwǎn", "锻炼:duànliàn", "球场:qiúchǎng", "上满是:shàngmǎnshì", "的人:derén"),
        correctAnswer = "傍晚,球场,上满是,锻炼,的人",
        audioToSpeak = "傍晚球场上满是锻炼的人。"
    )
)

val bab46Stage2Part2Exercises = listOf(
    Exercise(
        id = "u46_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        targetTranslation = "tenis lapangan",
        correctAnswer = "tenis lapangan",
        audioToSpeak = "网球",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u46_s2_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u46_s2_p2_p1_1", "tenis lapangan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u46_s2_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u46_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羽毛球",
        targetPinyin = "yǔmáoqiú",
        targetTranslation = "bulu tangkis",
        correctAnswer = "bulu tangkis",
        audioToSpeak = "羽毛球",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u46_s2_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u46_s2_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u46_s2_p2_p2_1", "bulu tangkis", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u46_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u46_s2_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u46_s2_p2_q3_pc1_opt2", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u46_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s2_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u46_s2_p2_q3_pc2_opt4", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s2_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u46_s2_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u46_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s2_p2_q3_1", "网球", "wǎngqiú", "tenis lapangan"),
            MatchPairItem("u46_s2_p2_q3_2", "羽毛球", "yǔmáoqiú", "bulu tangkis"),
            MatchPairItem("u46_s2_p2_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s2_p2_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenis lapangan",
        sentenceWithBlank = "网球 (________)",
        targetHanzi = "网球",
        targetPinyin = "wǎngqiú",
        correctAnswer = "wangqiu",
        keyboardKeys = listOf("w", "a", "n", "g", "q", "i", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "网球"
    ),
    Exercise(
        id = "u46_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulu tangkis",
        sentenceWithBlank = "羽毛球 (________)",
        targetHanzi = "羽毛球",
        targetPinyin = "yǔmáoqiú",
        correctAnswer = "yumaoqiu",
        keyboardKeys = listOf("y", "u", "m", "a", "o", "q", "i", "e", "b", "d", "g", "h"),
        audioToSpeak = "羽毛球"
    ),
    Exercise(
        id = "u46_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她每周 三晚上 都去室外 球场和朋友 练习打 网球",
        targetPinyin = "Tāměizhōu sānwǎnshang dōuqùshìwài qiúchǎnghépéngyou liànxídǎ wǎngqiú",
        targetTranslation = "Setiap Rabu malam ia ke lapangan luar berlatih tenis bersama teman.",
        options = listOf(
            "Setiap Rabu malam ia ke lapangan luar berlatih tenis bersama teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap Rabu malam ia ke lapangan luar berlatih tenis bersama teman.",
        audioToSpeak = "她每周三晚上都去室外球场和朋友练习打网球。"
    ),
    Exercise(
        id = "u46_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "羽毛球 在印尼 和中国 都是深受 民众喜爱的 国民运动",
        targetPinyin = "Yǔmáoqiú zàiYìnní héZhōngguó dōushìshēnshòu mínzhòngxǐàide guómínyùndòng",
        targetTranslation = "Bulu tangkis di Indonesia dan Tiongkok sama-sama olahraga rakyat yang sangat digemari.",
        options = listOf(
            "Bulu tangkis di Indonesia dan Tiongkok sama-sama olahraga rakyat yang sangat digemari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bulu tangkis di Indonesia dan Tiongkok sama-sama olahraga rakyat yang sangat digemari.",
        audioToSpeak = "羽毛球在印尼和中国都是深受民众喜爱的国民运动。"
    ),
    Exercise(
        id = "u46_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她每周 三晚上 都去室外 球场和朋友 练习打 网球",
        targetPinyin = "Tāměizhōu sānwǎnshang dōuqùshìwài qiúchǎnghépéngyou liànxídǎ wǎngqiú",
        targetTranslation = "Setiap Rabu malam ia ke lapangan luar berlatih tenis bersama teman.",
        sentenceWithBlank = "Arti dari 「网球」 adalah ________.",
        options = listOf("pekan olahraga", "atlet", "pertandingan", "tenis lapangan"),
        correctAnswer = "tenis lapangan",
        audioToSpeak = "她每周三晚上都去室外球场和朋友练习打网球。"
    ),
    Exercise(
        id = "u46_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap Rabu malam ia ke lapangan luar berlatih tenis bersama teman.",
        targetHanzi = "她每周 三晚上 都去室外 球场和朋友 练习打 网球",
        targetPinyin = "Tāměizhōu sānwǎnshang dōuqùshìwài qiúchǎnghépéngyou liànxídǎ wǎngqiú",
        wordChips = listOf("三晚上:sānwǎnshang", "她每周:Tāměizhōu", "都去室外:dōuqùshìwài", "练习打:liànxídǎ", "网球:wǎngqiú", "球场和朋友:qiúchǎnghépéngyou"),
        correctAnswer = "她每周,三晚上,都去室外,球场和朋友,练习打,网球",
        illustrationRes = 0,
        audioToSpeak = "她每周三晚上都去室外球场和朋友练习打网球。"
    ),
    Exercise(
        id = "u46_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bulu tangkis di Indonesia dan Tiongkok sama-sama olahraga rakyat yang sangat digemari.",
        targetHanzi = "羽毛球 在印尼 和中国 都是深受 民众喜爱的 国民运动",
        targetPinyin = "Yǔmáoqiú zàiYìnní héZhōngguó dōushìshēnshòu mínzhòngxǐàide guómínyùndòng",
        wordChips = listOf("都是深受:dōushìshēnshòu", "民众喜爱的:mínzhòngxǐàide", "和中国:héZhōngguó", "在印尼:zàiYìnní", "国民运动:guómínyùndòng", "羽毛球:Yǔmáoqiú"),
        correctAnswer = "羽毛球,在印尼,和中国,都是深受,民众喜爱的,国民运动",
        audioToSpeak = "羽毛球在印尼和中国都是深受民众喜爱的国民运动。"
    )
)
