package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 17 - Stage 4: Anak Kecil & Masa Kecil
 * Kosakata: 小孩儿 (xiǎoháiér), 小时候 (xiǎoshíhou)
 */

val bab17Stage4Part1Exercises = listOf(
    Exercise(
        id = "u17_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小孩儿爱吃冰淇淋",
        targetPinyin = "Xiǎoháiér ài chī bīngqílín",
        targetTranslation = "Anak kecil suka makan es krim.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("冰淇淋:bīngqílín", "爱:ài", "吃:chī", "小孩儿:Xiǎoháiér"),
        correctAnswer = "小孩儿,爱,吃,冰淇淋",
        audioToSpeak = "小孩儿爱吃冰淇淋。"
    ),
    Exercise(
        id = "u17_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小时候我住乡下",
        targetPinyin = "Xiǎoshíhou wǒ zhù xiāngxià",
        targetTranslation = "Waktu kecil saya tinggal di desa.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("乡下:xiāngxià", "我:wǒ", "住:zhù", "小时候:Xiǎoshíhou"),
        correctAnswer = "小时候,我,住,乡下",
        audioToSpeak = "小时候我住乡下。"
    ),
    Exercise(
        id = "u17_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小孩儿爱吃冰淇淋",
        targetPinyin = "Xiǎoháiér ài chī bīngqílín",
        targetTranslation = "Anak kecil suka makan es krim.",
        sentenceWithBlank = "____ 爱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小孩儿:Xiǎoháiér", "冰淇淋:bīngqílín", "爱:ài", "吃:chī"),
        correctAnswer = "小孩儿,冰淇淋",
        audioToSpeak = "小孩儿爱吃冰淇淋。"
    ),
    Exercise(
        id = "u17_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小时候我住乡下",
        targetPinyin = "Xiǎoshíhou wǒ zhù xiāngxià",
        targetTranslation = "Waktu kecil saya tinggal di desa.",
        sentenceWithBlank = "____ 我 住 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小时候:Xiǎoshíhou", "乡下:xiāngxià", "我:wǒ", "住:zhù"),
        correctAnswer = "小时候,乡下",
        audioToSpeak = "小时候我住乡下。"
    ),
    Exercise(
        id = "u17_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小孩儿",
        targetPinyin = "xiǎoháiér",
        targetTranslation = "anak kecil",
        correctAnswer = "anak kecil",
        audioToSpeak = "小孩儿",
        pictureOptions = listOf(
            PictureOption("u17_s4_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u17_s4_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u17_s4_p1_p1_1", "anak kecil", "", R.drawable.art_child_boy, true),
            PictureOption("u17_s4_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u17_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小时候",
        targetPinyin = "xiǎoshíhou",
        targetTranslation = "waktu kecil",
        correctAnswer = "waktu kecil",
        audioToSpeak = "小时候",
        pictureOptions = listOf(
            PictureOption("u17_s4_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u17_s4_p1_p2_1", "waktu kecil", "", R.drawable.art_time_clock, true),
            PictureOption("u17_s4_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u17_s4_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u17_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s4_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u17_s4_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u17_s4_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u17_s4_p1_q3_pc1_opt3", "kakek", "", R.drawable.art_fam_grandfather, true)
        )
    ),
    Exercise(
        id = "u17_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s4_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u17_s4_p1_q3_pc2_opt1", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s4_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u17_s4_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u17_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s4_p1_q3_1", "小孩儿", "xiǎoháiér", "anak kecil"),
            MatchPairItem("u17_s4_p1_q3_2", "小时候", "xiǎoshíhou", "waktu kecil"),
            MatchPairItem("u17_s4_p1_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s4_p1_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak kecil",
        sentenceWithBlank = "小孩儿 (________)",
        targetHanzi = "小孩儿",
        targetPinyin = "xiǎoháiér",
        correctAnswer = "xiaohaier",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "e", "r", "u", "b", "d", "g", "j"),
        audioToSpeak = "小孩儿"
    ),
    Exercise(
        id = "u17_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu kecil",
        sentenceWithBlank = "小时候 (________)",
        targetHanzi = "小时候",
        targetPinyin = "xiǎoshíhou",
        correctAnswer = "xiaoshihou",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "u", "e", "b", "d", "g", "j"),
        audioToSpeak = "小时候"
    ),
    Exercise(
        id = "u17_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小孩儿 爱 吃 冰淇淋",
        targetPinyin = "Xiǎoháiér ài chī bīngqílín",
        targetTranslation = "Anak kecil suka makan es krim.",
        options = listOf(
            "Anak kecil suka makan es krim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak kecil suka makan es krim.",
        audioToSpeak = "小孩儿爱吃冰淇淋。"
    ),
    Exercise(
        id = "u17_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小时候 我 住 乡下",
        targetPinyin = "Xiǎoshíhou wǒ zhù xiāngxià",
        targetTranslation = "Waktu kecil saya tinggal di desa.",
        options = listOf(
            "Waktu kecil saya tinggal di desa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu kecil saya tinggal di desa.",
        audioToSpeak = "小时候我住乡下。"
    ),
    Exercise(
        id = "u17_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小孩儿 爱 吃 冰淇淋",
        targetPinyin = "Xiǎoháiér ài chī bīngqílín",
        targetTranslation = "Anak kecil suka makan es krim.",
        sentenceWithBlank = "________ suka makan es krim.",
        options = listOf("suami", "kakek", "anak kecil", "nenek"),
        correctAnswer = "anak kecil",
        audioToSpeak = "小孩儿爱吃冰淇淋。"
    ),
    Exercise(
        id = "u17_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kecil suka makan es krim.",
        targetHanzi = "小孩儿 爱 吃 冰淇淋",
        targetPinyin = "Xiǎoháiér ài chī bīngqílín",
        wordChips = listOf("冰淇淋:bīngqílín", "爱:ài", "吃:chī", "小孩儿:Xiǎoháiér"),
        correctAnswer = "小孩儿,爱,吃,冰淇淋",
        illustrationRes = 0,
        audioToSpeak = "小孩儿爱吃冰淇淋。"
    ),
    Exercise(
        id = "u17_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Waktu kecil saya tinggal di desa.",
        targetHanzi = "小时候 我 住 乡下",
        targetPinyin = "Xiǎoshíhou wǒ zhù xiāngxià",
        wordChips = listOf("乡下:xiāngxià", "我:wǒ", "住:zhù", "小时候:Xiǎoshíhou"),
        correctAnswer = "小时候,我,住,乡下",
        audioToSpeak = "小时候我住乡下。"
    )
)

val bab17Stage4Part2Exercises = listOf(
    Exercise(
        id = "u17_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小孩儿",
        targetPinyin = "xiǎoháiér",
        targetTranslation = "anak kecil",
        correctAnswer = "anak kecil",
        audioToSpeak = "小孩儿",
        pictureOptions = listOf(
            PictureOption("u17_s4_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u17_s4_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u17_s4_p2_p1_1", "anak kecil", "", R.drawable.art_child_boy, true),
            PictureOption("u17_s4_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u17_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小时候",
        targetPinyin = "xiǎoshíhou",
        targetTranslation = "waktu kecil",
        correctAnswer = "waktu kecil",
        audioToSpeak = "小时候",
        pictureOptions = listOf(
            PictureOption("u17_s4_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u17_s4_p2_p2_1", "waktu kecil", "", R.drawable.art_time_clock, true),
            PictureOption("u17_s4_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u17_s4_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u17_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s4_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u17_s4_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u17_s4_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u17_s4_p2_q3_pc1_opt2", "kakek", "", R.drawable.art_fam_grandfather, true)
        )
    ),
    Exercise(
        id = "u17_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s4_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u17_s4_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u17_s4_p2_q3_pc2_opt4", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s4_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u17_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s4_p2_q3_1", "小孩儿", "xiǎoháiér", "anak kecil"),
            MatchPairItem("u17_s4_p2_q3_2", "小时候", "xiǎoshíhou", "waktu kecil"),
            MatchPairItem("u17_s4_p2_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s4_p2_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak kecil",
        sentenceWithBlank = "小孩儿 (________)",
        targetHanzi = "小孩儿",
        targetPinyin = "xiǎoháiér",
        correctAnswer = "xiaohaier",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "e", "r", "u", "b", "d", "g", "j"),
        audioToSpeak = "小孩儿"
    ),
    Exercise(
        id = "u17_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu kecil",
        sentenceWithBlank = "小时候 (________)",
        targetHanzi = "小时候",
        targetPinyin = "xiǎoshíhou",
        correctAnswer = "xiaoshihou",
        keyboardKeys = listOf("x", "i", "a", "o", "s", "h", "u", "e", "b", "d", "g", "j"),
        audioToSpeak = "小时候"
    ),
    Exercise(
        id = "u17_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园里 有 很多 小孩儿 在玩 游戏",
        targetPinyin = "Gōngyuánlǐ yǒu hěnduō xiǎoháiér zàiwán yóuxì",
        targetTranslation = "Di taman ada banyak anak kecil sedang bermain.",
        options = listOf(
            "Di taman ada banyak anak kecil sedang bermain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di taman ada banyak anak kecil sedang bermain.",
        audioToSpeak = "公园里有很多小孩儿在玩游戏。"
    ),
    Exercise(
        id = "u17_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小时候 爷爷 经常 给我 讲 故事",
        targetPinyin = "Xiǎoshíhou yéye jīngcháng gěiwǒ jiǎng gùshi",
        targetTranslation = "Waktu kecil kakek sering bercerita kepada saya.",
        options = listOf(
            "Waktu kecil kakek sering bercerita kepada saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu kecil kakek sering bercerita kepada saya.",
        audioToSpeak = "小时候爷爷经常给我讲故事。"
    ),
    Exercise(
        id = "u17_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公园里 有 很多 小孩儿 在玩 游戏",
        targetPinyin = "Gōngyuánlǐ yǒu hěnduō xiǎoháiér zàiwán yóuxì",
        targetTranslation = "Di taman ada banyak anak kecil sedang bermain.",
        sentenceWithBlank = "Di taman ada banyak ________ sedang bermain.",
        options = listOf("suami", "anak kecil", "nenek", "kakek"),
        correctAnswer = "anak kecil",
        audioToSpeak = "公园里有很多小孩儿在玩游戏。"
    ),
    Exercise(
        id = "u17_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di taman ada banyak anak kecil sedang bermain.",
        targetHanzi = "公园里 有 很多 小孩儿 在玩 游戏",
        targetPinyin = "Gōngyuánlǐ yǒu hěnduō xiǎoháiér zàiwán yóuxì",
        wordChips = listOf("在玩:zàiwán", "公园里:Gōngyuánlǐ", "有:yǒu", "游戏:yóuxì", "小孩儿:xiǎoháiér", "很多:hěnduō"),
        correctAnswer = "公园里,有,很多,小孩儿,在玩,游戏",
        illustrationRes = 0,
        audioToSpeak = "公园里有很多小孩儿在玩游戏。"
    ),
    Exercise(
        id = "u17_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Waktu kecil kakek sering bercerita kepada saya.",
        targetHanzi = "小时候 爷爷 经常 给我 讲 故事",
        targetPinyin = "Xiǎoshíhou yéye jīngcháng gěiwǒ jiǎng gùshi",
        wordChips = listOf("故事:gùshi", "讲:jiǎng", "给我:gěiwǒ", "小时候:Xiǎoshíhou", "经常:jīngcháng", "爷爷:yéye"),
        correctAnswer = "小时候,爷爷,经常,给我,讲,故事",
        audioToSpeak = "小时候爷爷经常给我讲故事。"
    )
)
