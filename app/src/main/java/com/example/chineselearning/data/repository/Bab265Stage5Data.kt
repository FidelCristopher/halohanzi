package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 265 - Stage 5: Alam Terbuka, Liar & Aliran Air
 * Kosakata: 野外 (yěwài), 野 (yě), 水流 (shuǐliú)
 */

val bab265Stage5Part1Exercises = listOf(
    Exercise(
        id = "u265_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天去野外露营呼吸新鲜空气真惬意",
        targetPinyin = "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì",
        targetTranslation = "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.",
        dialogueSpeakerText = "山坡上开满了各种五颜六色的野花",
        dialogueSpeakerPinyin = "Shānpō shàng kāimǎnle gèzhǒng wǔyánliùsède yě huā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新鲜:xīnxiān", "空气:kōngqì", "露营:lùyíng", "呼吸:hūxī", "野外:yěwài", "春天去:Chūntiānqù", "惬意:qièyì", "真:zhēn"),
        correctAnswer = "春天去,野外,露营,呼吸,新鲜,空气,真,惬意",
        audioToSpeak = "春天去野外露营呼吸新鲜空气真惬意。"
    ),
    Exercise(
        id = "u265_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "山坡上开满了各种五颜六色的野花",
        targetPinyin = "Shānpō shàng kāimǎnle gèzhǒng wǔyánliùsède yě huā",
        targetTranslation = "Di lereng bukit bermekaran berbagai bunga liar warna-warni.",
        dialogueSpeakerText = "春天去野外露营呼吸新鲜空气真惬意",
        dialogueSpeakerPinyin = "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("山坡:Shānpō", "开满了:kāimǎnle", "野:yě", "各种:gèzhǒng", "五颜六色的:wǔyánliùsède", "花:huā", "上:shàng"),
        correctAnswer = "山坡,上,开满了,各种,五颜六色的,野,花",
        audioToSpeak = "山坡上开满了各种五颜六色的野花。"
    ),
    Exercise(
        id = "u265_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天去野外露营呼吸新鲜空气真惬意",
        targetPinyin = "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì",
        targetTranslation = "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.",
        sentenceWithBlank = "____ 野外 露营 呼吸 新鲜 空气 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天去:Chūntiānqù", "惬意:qièyì", "新鲜:xīnxiān", "空气:kōngqì"),
        correctAnswer = "春天去,惬意",
        audioToSpeak = "春天去野外露营呼吸新鲜空气真惬意。"
    ),
    Exercise(
        id = "u265_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "山坡上开满了各种五颜六色的野花",
        targetPinyin = "Shānpō shàng kāimǎnle gèzhǒng wǔyánliùsède yě huā",
        targetTranslation = "Di lereng bukit bermekaran berbagai bunga liar warna-warni.",
        sentenceWithBlank = "____ 上 开满了 各种 五颜六色的 野 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("山坡:Shānpō", "花:huā", "开满了:kāimǎnle", "野:yě"),
        correctAnswer = "山坡,花",
        audioToSpeak = "山坡上开满了各种五颜六色的野花。"
    ),
    Exercise(
        id = "u265_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "野外",
        targetPinyin = "yěwài",
        targetTranslation = "alam terbuka / luar ruang",
        correctAnswer = "alam terbuka / luar ruang",
        audioToSpeak = "野外",
        pictureOptions = listOf(
            PictureOption("u265_s5_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u265_s5_p1_p1_1", "alam terbuka / luar ruang", "", R.drawable.art_city_village, true),
            PictureOption("u265_s5_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u265_s5_p1_p1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u265_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "野",
        targetPinyin = "yě",
        targetTranslation = "liar / alam bebas",
        correctAnswer = "liar / alam bebas",
        audioToSpeak = "野",
        pictureOptions = listOf(
            PictureOption("u265_s5_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u265_s5_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u265_s5_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u265_s5_p1_p2_1", "liar / alam bebas", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u265_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s5_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u265_s5_p1_q3_pc1_opt3", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s5_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u265_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u265_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s5_p1_q3_pc2_opt4", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s5_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u265_s5_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u265_s5_p1_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u265_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s5_p1_q3_1", "野外", "yěwài", "alam terbuka / luar ruang"),
            MatchPairItem("u265_s5_p1_q3_2", "野", "yě", "liar / alam bebas"),
            MatchPairItem("u265_s5_p1_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s5_p1_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alam terbuka / luar ruang",
        sentenceWithBlank = "野外 (________)",
        targetHanzi = "野外",
        targetPinyin = "yěwài",
        correctAnswer = "yewai",
        keyboardKeys = listOf("y", "e", "w", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "野外"
    ),
    Exercise(
        id = "u265_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "liar / alam bebas",
        sentenceWithBlank = "野 (________)",
        targetHanzi = "野",
        targetPinyin = "yě",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "野"
    ),
    Exercise(
        id = "u265_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天去 野外 露营 呼吸 新鲜 空气 真 惬意",
        targetPinyin = "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì",
        targetTranslation = "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.",
        options = listOf(
            "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.",
        audioToSpeak = "春天去野外露营呼吸新鲜空气真惬意。"
    ),
    Exercise(
        id = "u265_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山坡 上 开满了 各种 五颜六色的 野 花",
        targetPinyin = "Shānpō shàng kāimǎnle gèzhǒng wǔyánliùsède yě huā",
        targetTranslation = "Di lereng bukit bermekaran berbagai bunga liar warna-warni.",
        options = listOf(
            "Di lereng bukit bermekaran berbagai bunga liar warna-warni.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lereng bukit bermekaran berbagai bunga liar warna-warni.",
        audioToSpeak = "山坡上开满了各种五颜六色的野花。"
    ),
    Exercise(
        id = "u265_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天去 野外 露营 呼吸 新鲜 空气 真 惬意",
        targetPinyin = "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì",
        targetTranslation = "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.",
        sentenceWithBlank = "Musim semi berkemah di ________ menghirup udara segar sungguh nikmat.",
        options = listOf("mewarisi", "belajar dari pengalaman lain", "melestarikan & meneruskan", "alam terbuka"),
        correctAnswer = "alam terbuka",
        audioToSpeak = "春天去野外露营呼吸新鲜空气真惬意。"
    ),
    Exercise(
        id = "u265_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.",
        targetHanzi = "春天去 野外 露营 呼吸 新鲜 空气 真 惬意",
        targetPinyin = "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì",
        wordChips = listOf("新鲜:xīnxiān", "空气:kōngqì", "露营:lùyíng", "呼吸:hūxī", "野外:yěwài", "春天去:Chūntiānqù", "惬意:qièyì", "真:zhēn"),
        correctAnswer = "春天去,野外,露营,呼吸,新鲜,空气,真,惬意",
        illustrationRes = 0,
        audioToSpeak = "春天去野外露营呼吸新鲜空气真惬意。"
    ),
    Exercise(
        id = "u265_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di lereng bukit bermekaran berbagai bunga liar warna-warni.",
        targetHanzi = "山坡 上 开满了 各种 五颜六色的 野 花",
        targetPinyin = "Shānpō shàng kāimǎnle gèzhǒng wǔyánliùsède yě huā",
        wordChips = listOf("山坡:Shānpō", "开满了:kāimǎnle", "野:yě", "各种:gèzhǒng", "五颜六色的:wǔyánliùsède", "花:huā", "上:shàng"),
        correctAnswer = "山坡,上,开满了,各种,五颜六色的,野,花",
        audioToSpeak = "山坡上开满了各种五颜六色的野花。"
    )
)

val bab265Stage5Part2Exercises = listOf(
    Exercise(
        id = "u265_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "野",
        targetPinyin = "yě",
        targetTranslation = "liar / alam bebas",
        correctAnswer = "liar / alam bebas",
        audioToSpeak = "野",
        pictureOptions = listOf(
            PictureOption("u265_s5_p2_p1_1", "liar / alam bebas", "", R.drawable.art_city_village, true),
            PictureOption("u265_s5_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u265_s5_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u265_s5_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u265_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水流",
        targetPinyin = "shuǐliú",
        targetTranslation = "aliran air",
        correctAnswer = "aliran air",
        audioToSpeak = "水流",
        pictureOptions = listOf(
            PictureOption("u265_s5_p2_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u265_s5_p2_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u265_s5_p2_p2_1", "aliran air", "", R.drawable.art_food_water, true),
            PictureOption("u265_s5_p2_p2_3", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u265_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s5_p2_q3_pc1_opt1", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s5_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u265_s5_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u265_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u265_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s5_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u265_s5_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u265_s5_p2_q3_pc2_opt4", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s5_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u265_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s5_p2_q3_1", "野", "yě", "liar / alam bebas"),
            MatchPairItem("u265_s5_p2_q3_2", "水流", "shuǐliú", "aliran air"),
            MatchPairItem("u265_s5_p2_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s5_p2_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "liar / alam bebas",
        sentenceWithBlank = "野 (________)",
        targetHanzi = "野",
        targetPinyin = "yě",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "野"
    ),
    Exercise(
        id = "u265_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aliran air",
        sentenceWithBlank = "水流 (________)",
        targetHanzi = "水流",
        targetPinyin = "shuǐliú",
        correctAnswer = "shuiliu",
        keyboardKeys = listOf("s", "h", "u", "i", "l", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "水流"
    ),
    Exercise(
        id = "u265_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山谷 里 这条 小河 水流 清澈 而 湍急",
        targetPinyin = "Shāngǔ lǐ zhètiáo xiǎohé shuǐliú qīngchè ér tuānjí",
        targetTranslation = "Sungai kecil di lembah ini aliran airnya jernih dan deras.",
        options = listOf(
            "Sungai kecil di lembah ini aliran airnya jernih dan deras.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sungai kecil di lembah ini aliran airnya jernih dan deras.",
        audioToSpeak = "山谷里这条小河水流清澈而湍急。"
    ),
    Exercise(
        id = "u265_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "野外 徒步 时 一定要 穿 防滑的 登山鞋",
        targetPinyin = "Yěwài túbù shí yídìngyào chuān fánghuáde dēngshānxié",
        targetTranslation = "Saat mendaki di alam terbuka, wajib memakai sepatu gunung antiselip.",
        options = listOf(
            "Saat mendaki di alam terbuka, wajib memakai sepatu gunung antiselip.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mendaki di alam terbuka, wajib memakai sepatu gunung antiselip.",
        audioToSpeak = "野外徒步时一定要穿防滑的登山鞋。"
    ),
    Exercise(
        id = "u265_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "山谷 里 这条 小河 水流 清澈 而 湍急",
        targetPinyin = "Shāngǔ lǐ zhètiáo xiǎohé shuǐliú qīngchè ér tuānjí",
        targetTranslation = "Sungai kecil di lembah ini aliran airnya jernih dan deras.",
        sentenceWithBlank = "Arti dari 「野」 adalah ________.",
        options = listOf("liar", "mewarisi", "melestarikan & meneruskan", "belajar dari pengalaman lain"),
        correctAnswer = "liar",
        audioToSpeak = "山谷里这条小河水流清澈而湍急。"
    ),
    Exercise(
        id = "u265_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungai kecil di lembah ini aliran airnya jernih dan deras.",
        targetHanzi = "山谷 里 这条 小河 水流 清澈 而 湍急",
        targetPinyin = "Shāngǔ lǐ zhètiáo xiǎohé shuǐliú qīngchè ér tuānjí",
        wordChips = listOf("而:ér", "湍急:tuānjí", "山谷:Shāngǔ", "这条:zhètiáo", "小河:xiǎohé", "里:lǐ", "水流:shuǐliú", "清澈:qīngchè"),
        correctAnswer = "山谷,里,这条,小河,水流,清澈,而,湍急",
        illustrationRes = 0,
        audioToSpeak = "山谷里这条小河水流清澈而湍急。"
    ),
    Exercise(
        id = "u265_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat mendaki di alam terbuka, wajib memakai sepatu gunung antiselip.",
        targetHanzi = "野外 徒步 时 一定要 穿 防滑的 登山鞋",
        targetPinyin = "Yěwài túbù shí yídìngyào chuān fánghuáde dēngshānxié",
        wordChips = listOf("一定要:yídìngyào", "防滑的:fánghuáde", "穿:chuān", "野外:Yěwài", "时:shí", "徒步:túbù", "登山鞋:dēngshānxié"),
        correctAnswer = "野外,徒步,时,一定要,穿,防滑的,登山鞋",
        audioToSpeak = "野外徒步时一定要穿防滑的登山鞋。"
    )
)
