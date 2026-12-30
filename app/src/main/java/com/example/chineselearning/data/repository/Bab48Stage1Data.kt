package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 1: Hewan, Kebun Binatang & Panda Raksasa
 * Kosakata: 动物 (dòngwù), 动物园 (dòngwùyuán), 大熊猫 (dàxióngmāo)
 */

val bab48Stage1Part1Exercises = listOf(
    Exercise(
        id = "u48_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末带孩子去动物园",
        targetPinyin = "Zhōumò dài háizi qù dòngwùyuán",
        targetTranslation = "Akhir pekan ajak anak pergi ke kebun binatang.",
        dialogueSpeakerText = "大熊猫爱吃新鲜竹子",
        dialogueSpeakerPinyin = "Dàxióngmāo ài chī xīnxiān zhúzi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("周末:Zhōumò", "去:qù", "动物园:dòngwùyuán", "带:dài", "孩子:háizi"),
        correctAnswer = "周末,带,孩子,去,动物园",
        audioToSpeak = "周末带孩子去动物园。"
    ),
    Exercise(
        id = "u48_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大熊猫爱吃新鲜竹子",
        targetPinyin = "Dàxióngmāo ài chī xīnxiān zhúzi",
        targetTranslation = "Panda raksasa suka makan bambu segar.",
        dialogueSpeakerText = "周末带孩子去动物园",
        dialogueSpeakerPinyin = "Zhōumò dài háizi qù dòngwùyuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新鲜:xīnxiān", "爱:ài", "吃:chī", "大熊猫:Dàxióngmāo", "竹子:zhúzi"),
        correctAnswer = "大熊猫,爱,吃,新鲜,竹子",
        audioToSpeak = "大熊猫爱吃新鲜竹子。"
    ),
    Exercise(
        id = "u48_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末带孩子去动物园",
        targetPinyin = "Zhōumò dài háizi qù dòngwùyuán",
        targetTranslation = "Akhir pekan ajak anak pergi ke kebun binatang.",
        sentenceWithBlank = "____ 带 孩子 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "动物园:dòngwùyuán", "去:qù", "带:dài"),
        correctAnswer = "周末,动物园",
        audioToSpeak = "周末带孩子去动物园。"
    ),
    Exercise(
        id = "u48_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大熊猫爱吃新鲜竹子",
        targetPinyin = "Dàxióngmāo ài chī xīnxiān zhúzi",
        targetTranslation = "Panda raksasa suka makan bambu segar.",
        sentenceWithBlank = "____ 爱 吃 新鲜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大熊猫:Dàxióngmāo", "竹子:zhúzi", "新鲜:xīnxiān", "爱:ài"),
        correctAnswer = "大熊猫,竹子",
        audioToSpeak = "大熊猫爱吃新鲜竹子。"
    ),
    Exercise(
        id = "u48_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_p1_1", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s1_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u48_s1_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u48_s1_p1_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u48_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u48_s1_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u48_s1_p1_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u48_s1_p1_p2_1", "kebun binatang", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u48_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大熊猫",
        targetPinyin = "dàxióngmāo",
        targetTranslation = "panda raksasa",
        correctAnswer = "panda raksasa",
        audioToSpeak = "大熊猫",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u48_s1_p1_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u48_s1_p1_q3_pc1_opt3", "panda raksasa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s1_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u48_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        targetTranslation = "memelihara",
        correctAnswer = "memelihara",
        audioToSpeak = "养",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u48_s1_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u48_s1_p1_q3_pc2_opt2", "memelihara", "", R.drawable.art_two_friends, true),
            PictureOption("u48_s1_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u48_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p1_q3_1", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s1_p1_q3_2", "动物园", "dòngwùyuán", "kebun binatang"),
            MatchPairItem("u48_s1_p1_q3_3", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s1_p1_q3_4", "养", "yǎng", "memelihara")
        )
    ),
    Exercise(
        id = "u48_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hewan / satwa",
        sentenceWithBlank = "动物 (________)",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        correctAnswer = "dongwu",
        keyboardKeys = listOf("d", "o", "n", "g", "w", "u", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "动物"
    ),
    Exercise(
        id = "u48_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebun binatang",
        sentenceWithBlank = "动物园 (________)",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        correctAnswer = "dongwuyuan",
        keyboardKeys = listOf("d", "o", "n", "g", "w", "u", "y", "a", "e", "i", "b", "h"),
        audioToSpeak = "动物园"
    ),
    Exercise(
        id = "u48_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 带 孩子 去 动物园",
        targetPinyin = "Zhōumò dài háizi qù dòngwùyuán",
        targetTranslation = "Akhir pekan ajak anak pergi ke kebun binatang.",
        options = listOf(
            "Akhir pekan ajak anak pergi ke kebun binatang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan ajak anak pergi ke kebun binatang.",
        audioToSpeak = "周末带孩子去动物园。"
    ),
    Exercise(
        id = "u48_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大熊猫 爱 吃 新鲜 竹子",
        targetPinyin = "Dàxióngmāo ài chī xīnxiān zhúzi",
        targetTranslation = "Panda raksasa suka makan bambu segar.",
        options = listOf(
            "Panda raksasa suka makan bambu segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Panda raksasa suka makan bambu segar.",
        audioToSpeak = "大熊猫爱吃新鲜竹子。"
    ),
    Exercise(
        id = "u48_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 带 孩子 去 动物园",
        targetPinyin = "Zhōumò dài háizi qù dòngwùyuán",
        targetTranslation = "Akhir pekan ajak anak pergi ke kebun binatang.",
        sentenceWithBlank = "Arti dari 「动物」 adalah ________.",
        options = listOf("memelihara", "panda raksasa", "hewan", "kebun binatang"),
        correctAnswer = "hewan",
        audioToSpeak = "周末带孩子去动物园。"
    ),
    Exercise(
        id = "u48_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ajak anak pergi ke kebun binatang.",
        targetHanzi = "周末 带 孩子 去 动物园",
        targetPinyin = "Zhōumò dài háizi qù dòngwùyuán",
        wordChips = listOf("周末:Zhōumò", "去:qù", "动物园:dòngwùyuán", "带:dài", "孩子:háizi"),
        correctAnswer = "周末,带,孩子,去,动物园",
        illustrationRes = 0,
        audioToSpeak = "周末带孩子去动物园。"
    ),
    Exercise(
        id = "u48_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Panda raksasa suka makan bambu segar.",
        targetHanzi = "大熊猫 爱 吃 新鲜 竹子",
        targetPinyin = "Dàxióngmāo ài chī xīnxiān zhúzi",
        wordChips = listOf("新鲜:xīnxiān", "爱:ài", "吃:chī", "大熊猫:Dàxióngmāo", "竹子:zhúzi"),
        correctAnswer = "大熊猫,爱,吃,新鲜,竹子",
        audioToSpeak = "大熊猫爱吃新鲜竹子。"
    )
)

val bab48Stage1Part2Exercises = listOf(
    Exercise(
        id = "u48_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_p1_1", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s1_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u48_s1_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u48_s1_p2_p1_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u48_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大熊猫",
        targetPinyin = "dàxióngmāo",
        targetTranslation = "panda raksasa",
        correctAnswer = "panda raksasa",
        audioToSpeak = "大熊猫",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u48_s1_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u48_s1_p2_p2_1", "panda raksasa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s1_p2_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u48_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u48_s1_p2_q3_pc1_opt4", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s1_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u48_s1_p2_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u48_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        targetTranslation = "memelihara",
        correctAnswer = "memelihara",
        audioToSpeak = "养",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u48_s1_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u48_s1_p2_q3_pc2_opt2", "memelihara", "", R.drawable.art_two_friends, true),
            PictureOption("u48_s1_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u48_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p2_q3_1", "动物园", "dòngwùyuán", "kebun binatang"),
            MatchPairItem("u48_s1_p2_q3_2", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s1_p2_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s1_p2_q3_4", "养", "yǎng", "memelihara")
        )
    ),
    Exercise(
        id = "u48_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebun binatang",
        sentenceWithBlank = "动物园 (________)",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        correctAnswer = "dongwuyuan",
        keyboardKeys = listOf("d", "o", "n", "g", "w", "u", "y", "a", "e", "i", "b", "h"),
        audioToSpeak = "动物园"
    ),
    Exercise(
        id = "u48_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panda raksasa",
        sentenceWithBlank = "大熊猫 (________)",
        targetHanzi = "大熊猫",
        targetPinyin = "dàxióngmāo",
        correctAnswer = "daxiongmao",
        keyboardKeys = listOf("d", "a", "x", "i", "o", "n", "g", "m", "e", "u", "b", "h"),
        audioToSpeak = "大熊猫"
    ),
    Exercise(
        id = "u48_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们应该 爱护野生 动物共同 保护地球 生态 平衡",
        targetPinyin = "Wǒmenyīnggāi àihùyěshēng dòngwùgòngtóng bǎohùdìqiú shēngtài pínghéng",
        targetTranslation = "Kita seharusnya menyayangi satwa liar dan bersama menjaga keseimbangan alam.",
        options = listOf(
            "Kita seharusnya menyayangi satwa liar dan bersama menjaga keseimbangan alam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita seharusnya menyayangi satwa liar dan bersama menjaga keseimbangan alam.",
        audioToSpeak = "我们应该爱护野生动物共同保护地球生态平衡。"
    ),
    Exercise(
        id = "u48_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在成都 动物园看到 憨态可掬 的大熊猫 游客们都 纷纷拍照",
        targetPinyin = "ZàiChéngdū dòngwùyuánkàndào hāntàikějū dedàxióngmāo yóukèmendōu fēnfēnpāizhào",
        targetTranslation = "Di kebun binatang Chengdu melihat panda raksasa yang menggemaskan semua wisatawan berfoto.",
        options = listOf(
            "Di kebun binatang Chengdu melihat panda raksasa yang menggemaskan semua wisatawan berfoto.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kebun binatang Chengdu melihat panda raksasa yang menggemaskan semua wisatawan berfoto.",
        audioToSpeak = "在成都动物园看到憨态可掬的大熊猫游客们都纷纷拍照。"
    ),
    Exercise(
        id = "u48_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们应该 爱护野生 动物共同 保护地球 生态 平衡",
        targetPinyin = "Wǒmenyīnggāi àihùyěshēng dòngwùgòngtóng bǎohùdìqiú shēngtài pínghéng",
        targetTranslation = "Kita seharusnya menyayangi satwa liar dan bersama menjaga keseimbangan alam.",
        sentenceWithBlank = "Arti dari 「动物园」 adalah ________.",
        options = listOf("panda raksasa", "memelihara", "kebun binatang", "hewan"),
        correctAnswer = "kebun binatang",
        audioToSpeak = "我们应该爱护野生动物共同保护地球生态平衡。"
    ),
    Exercise(
        id = "u48_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita seharusnya menyayangi satwa liar dan bersama menjaga keseimbangan alam.",
        targetHanzi = "我们应该 爱护野生 动物共同 保护地球 生态 平衡",
        targetPinyin = "Wǒmenyīnggāi àihùyěshēng dòngwùgòngtóng bǎohùdìqiú shēngtài pínghéng",
        wordChips = listOf("生态:shēngtài", "动物共同:dòngwùgòngtóng", "我们应该:Wǒmenyīnggāi", "爱护野生:àihùyěshēng", "保护地球:bǎohùdìqiú", "平衡:pínghéng"),
        correctAnswer = "我们应该,爱护野生,动物共同,保护地球,生态,平衡",
        illustrationRes = 0,
        audioToSpeak = "我们应该爱护野生动物共同保护地球生态平衡。"
    ),
    Exercise(
        id = "u48_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di kebun binatang Chengdu melihat panda raksasa yang menggemaskan semua wisatawan berfoto.",
        targetHanzi = "在成都 动物园看到 憨态可掬 的大熊猫 游客们都 纷纷拍照",
        targetPinyin = "ZàiChéngdū dòngwùyuánkàndào hāntàikějū dedàxióngmāo yóukèmendōu fēnfēnpāizhào",
        wordChips = listOf("在成都:ZàiChéngdū", "动物园看到:dòngwùyuánkàndào", "的大熊猫:dedàxióngmāo", "纷纷拍照:fēnfēnpāizhào", "憨态可掬:hāntàikějū", "游客们都:yóukèmendōu"),
        correctAnswer = "在成都,动物园看到,憨态可掬,的大熊猫,游客们都,纷纷拍照",
        audioToSpeak = "在成都动物园看到憨态可掬的大熊猫游客们都纷纷拍照。"
    )
)
