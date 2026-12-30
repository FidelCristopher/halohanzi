package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 7: Catur Go & Satu Per Satu
 * Kosakata: 围棋 (wéiqí), 一一 (yīyī)
 */

val bab236Stage7Part1Exercises = listOf(
    Exercise(
        id = "u236_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末爸爸经常和邻居下围棋",
        targetPinyin = "Zhōumò bàba jīngcháng hé línjū xià wéiqí",
        targetTranslation = "Akhir pekan Ayah sering bermain catur Go bersama tetangga.",
        dialogueSpeakerText = "老师对同学们的提问一一作了回答",
        dialogueSpeakerPinyin = "Lǎoshī duì tóngxuémende tíwèn yīyī zuòle huídá",
        dialogueBlankIsFirst = true,
        wordChips = listOf("和:hé", "邻居:línjū", "周末:Zhōumò", "经常:jīngcháng", "下:xià", "围棋:wéiqí", "爸爸:bàba"),
        correctAnswer = "周末,爸爸,经常,和,邻居,下,围棋",
        audioToSpeak = "周末爸爸经常和邻居下围棋。"
    ),
    Exercise(
        id = "u236_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师对同学们的提问一一作了回答",
        targetPinyin = "Lǎoshī duì tóngxuémende tíwèn yīyī zuòle huídá",
        targetTranslation = "Guru menjawab pertanyaan para siswa satu per satu.",
        dialogueSpeakerText = "周末爸爸经常和邻居下围棋",
        dialogueSpeakerPinyin = "Zhōumò bàba jīngcháng hé línjū xià wéiqí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("回答:huídá", "老师:Lǎoshī", "对:duì", "作了:zuòle", "同学们的:tóngxuémende", "一一:yīyī", "提问:tíwèn"),
        correctAnswer = "老师,对,同学们的,提问,一一,作了,回答",
        audioToSpeak = "老师对同学们的提问一一作了回答。"
    ),
    Exercise(
        id = "u236_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末爸爸经常和邻居下围棋",
        targetPinyin = "Zhōumò bàba jīngcháng hé línjū xià wéiqí",
        targetTranslation = "Akhir pekan Ayah sering bermain catur Go bersama tetangga.",
        sentenceWithBlank = "____ 爸爸 经常 和 邻居 下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "围棋:wéiqí", "和:hé", "邻居:línjū"),
        correctAnswer = "周末,围棋",
        audioToSpeak = "周末爸爸经常和邻居下围棋。"
    ),
    Exercise(
        id = "u236_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师对同学们的提问一一作了回答",
        targetPinyin = "Lǎoshī duì tóngxuémende tíwèn yīyī zuòle huídá",
        targetTranslation = "Guru menjawab pertanyaan para siswa satu per satu.",
        sentenceWithBlank = "____ 对 同学们的 提问 一一 作了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "回答:huídá", "对:duì", "作了:zuòle"),
        correctAnswer = "老师,回答",
        audioToSpeak = "老师对同学们的提问一一作了回答。"
    ),
    Exercise(
        id = "u236_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围棋",
        targetPinyin = "wéiqí",
        targetTranslation = "permainan catur Go",
        correctAnswer = "permainan catur Go",
        audioToSpeak = "围棋",
        pictureOptions = listOf(
            PictureOption("u236_s7_p1_p1_1", "permainan catur Go", "", R.drawable.art_sport_soccer, true),
            PictureOption("u236_s7_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u236_s7_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s7_p1_p1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u236_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一一",
        targetPinyin = "yīyī",
        targetTranslation = "satu per satu",
        correctAnswer = "satu per satu",
        audioToSpeak = "一一",
        pictureOptions = listOf(
            PictureOption("u236_s7_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u236_s7_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u236_s7_p1_p2_1", "satu per satu", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s7_p1_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u236_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s7_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u236_s7_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u236_s7_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s7_p1_q3_pc1_opt1", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u236_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s7_p1_q3_pc2_opt4", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s7_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u236_s7_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u236_s7_p1_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u236_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s7_p1_q3_1", "围棋", "wéiqí", "permainan catur Go"),
            MatchPairItem("u236_s7_p1_q3_2", "一一", "yīyī", "satu per satu"),
            MatchPairItem("u236_s7_p1_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s7_p1_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permainan catur Go",
        sentenceWithBlank = "围棋 (________)",
        targetHanzi = "围棋",
        targetPinyin = "wéiqí",
        correctAnswer = "weiqi",
        keyboardKeys = listOf("w", "e", "i", "q", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "围棋"
    ),
    Exercise(
        id = "u236_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu per satu",
        sentenceWithBlank = "一一 (________)",
        targetHanzi = "一一",
        targetPinyin = "yīyī",
        correctAnswer = "yiyi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "一一"
    ),
    Exercise(
        id = "u236_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 爸爸 经常 和 邻居 下 围棋",
        targetPinyin = "Zhōumò bàba jīngcháng hé línjū xià wéiqí",
        targetTranslation = "Akhir pekan Ayah sering bermain catur Go bersama tetangga.",
        options = listOf(
            "Akhir pekan Ayah sering bermain catur Go bersama tetangga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan Ayah sering bermain catur Go bersama tetangga.",
        audioToSpeak = "周末爸爸经常和邻居下围棋。"
    ),
    Exercise(
        id = "u236_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 对 同学们的 提问 一一 作了 回答",
        targetPinyin = "Lǎoshī duì tóngxuémende tíwèn yīyī zuòle huídá",
        targetTranslation = "Guru menjawab pertanyaan para siswa satu per satu.",
        options = listOf(
            "Guru menjawab pertanyaan para siswa satu per satu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru menjawab pertanyaan para siswa satu per satu.",
        audioToSpeak = "老师对同学们的提问一一作了回答。"
    ),
    Exercise(
        id = "u236_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 爸爸 经常 和 邻居 下 围棋",
        targetPinyin = "Zhōumò bàba jīngcháng hé línjū xià wéiqí",
        targetTranslation = "Akhir pekan Ayah sering bermain catur Go bersama tetangga.",
        sentenceWithBlank = "Arti dari 「围棋」 adalah ________.",
        options = listOf("menikmati pemandangan", "jumlah sesi", "permainan catur Go", "suasana"),
        correctAnswer = "permainan catur Go",
        audioToSpeak = "周末爸爸经常和邻居下围棋。"
    ),
    Exercise(
        id = "u236_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan Ayah sering bermain catur Go bersama tetangga.",
        targetHanzi = "周末 爸爸 经常 和 邻居 下 围棋",
        targetPinyin = "Zhōumò bàba jīngcháng hé línjū xià wéiqí",
        wordChips = listOf("和:hé", "邻居:línjū", "周末:Zhōumò", "经常:jīngcháng", "下:xià", "围棋:wéiqí", "爸爸:bàba"),
        correctAnswer = "周末,爸爸,经常,和,邻居,下,围棋",
        illustrationRes = 0,
        audioToSpeak = "周末爸爸经常和邻居下围棋。"
    ),
    Exercise(
        id = "u236_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru menjawab pertanyaan para siswa satu per satu.",
        targetHanzi = "老师 对 同学们的 提问 一一 作了 回答",
        targetPinyin = "Lǎoshī duì tóngxuémende tíwèn yīyī zuòle huídá",
        wordChips = listOf("回答:huídá", "老师:Lǎoshī", "对:duì", "作了:zuòle", "同学们的:tóngxuémende", "一一:yīyī", "提问:tíwèn"),
        correctAnswer = "老师,对,同学们的,提问,一一,作了,回答",
        audioToSpeak = "老师对同学们的提问一一作了回答。"
    )
)

val bab236Stage7Part2Exercises = listOf(
    Exercise(
        id = "u236_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围棋",
        targetPinyin = "wéiqí",
        targetTranslation = "permainan catur Go",
        correctAnswer = "permainan catur Go",
        audioToSpeak = "围棋",
        pictureOptions = listOf(
            PictureOption("u236_s7_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u236_s7_p2_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u236_s7_p2_p1_1", "permainan catur Go", "", R.drawable.art_sport_soccer, true),
            PictureOption("u236_s7_p2_p1_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u236_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一一",
        targetPinyin = "yīyī",
        targetTranslation = "satu per satu",
        correctAnswer = "satu per satu",
        audioToSpeak = "一一",
        pictureOptions = listOf(
            PictureOption("u236_s7_p2_p2_1", "satu per satu", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s7_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u236_s7_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u236_s7_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u236_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s7_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u236_s7_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u236_s7_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s7_p2_q3_pc1_opt3", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u236_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s7_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u236_s7_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u236_s7_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u236_s7_p2_q3_pc2_opt3", "suasana / adegan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u236_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s7_p2_q3_1", "围棋", "wéiqí", "permainan catur Go"),
            MatchPairItem("u236_s7_p2_q3_2", "一一", "yīyī", "satu per satu"),
            MatchPairItem("u236_s7_p2_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s7_p2_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permainan catur Go",
        sentenceWithBlank = "围棋 (________)",
        targetHanzi = "围棋",
        targetPinyin = "wéiqí",
        correctAnswer = "weiqi",
        keyboardKeys = listOf("w", "e", "i", "q", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "围棋"
    ),
    Exercise(
        id = "u236_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu per satu",
        sentenceWithBlank = "一一 (________)",
        targetHanzi = "一一",
        targetPinyin = "yīyī",
        correctAnswer = "yiyi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "一一"
    ),
    Exercise(
        id = "u236_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学 下 围棋 可以 锻炼 逻辑 思维",
        targetPinyin = "Xué xià wéiqí kěyǐ duànliàn luójí sīwéi",
        targetTranslation = "Belajar bermain catur Go dapat melatih pola pikir logis.",
        options = listOf(
            "Belajar bermain catur Go dapat melatih pola pikir logis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belajar bermain catur Go dapat melatih pola pikir logis.",
        audioToSpeak = "学下围棋可以锻炼逻辑思维。"
    ),
    Exercise(
        id = "u236_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 前 请 一一 检查 门窗 是否 关好",
        targetPinyin = "Chūmén qián qǐng yīyī jiǎnchá ménchuāng shìfǒu guānhǎo",
        targetTranslation = "Sebelum keluar, periksa pintu dan jendela satu per satu.",
        options = listOf(
            "Sebelum keluar, periksa pintu dan jendela satu per satu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum keluar, periksa pintu dan jendela satu per satu.",
        audioToSpeak = "出门前请一一检查门窗是否关好。"
    ),
    Exercise(
        id = "u236_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学 下 围棋 可以 锻炼 逻辑 思维",
        targetPinyin = "Xué xià wéiqí kěyǐ duànliàn luójí sīwéi",
        targetTranslation = "Belajar bermain catur Go dapat melatih pola pikir logis.",
        sentenceWithBlank = "Arti dari 「围棋」 adalah ________.",
        options = listOf("suasana", "permainan catur Go", "jumlah sesi", "menikmati pemandangan"),
        correctAnswer = "permainan catur Go",
        audioToSpeak = "学下围棋可以锻炼逻辑思维。"
    ),
    Exercise(
        id = "u236_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar bermain catur Go dapat melatih pola pikir logis.",
        targetHanzi = "学 下 围棋 可以 锻炼 逻辑 思维",
        targetPinyin = "Xué xià wéiqí kěyǐ duànliàn luójí sīwéi",
        wordChips = listOf("学:Xué", "逻辑:luójí", "下:xià", "围棋:wéiqí", "可以:kěyǐ", "锻炼:duànliàn", "思维:sīwéi"),
        correctAnswer = "学,下,围棋,可以,锻炼,逻辑,思维",
        illustrationRes = 0,
        audioToSpeak = "学下围棋可以锻炼逻辑思维。"
    ),
    Exercise(
        id = "u236_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum keluar, periksa pintu dan jendela satu per satu.",
        targetHanzi = "出门 前 请 一一 检查 门窗 是否 关好",
        targetPinyin = "Chūmén qián qǐng yīyī jiǎnchá ménchuāng shìfǒu guānhǎo",
        wordChips = listOf("是否:shìfǒu", "一一:yīyī", "请:qǐng", "关好:guānhǎo", "检查:jiǎnchá", "前:qián", "出门:Chūmén", "门窗:ménchuāng"),
        correctAnswer = "出门,前,请,一一,检查,门窗,是否,关好",
        audioToSpeak = "出门前请一一检查门窗是否关好。"
    )
)
