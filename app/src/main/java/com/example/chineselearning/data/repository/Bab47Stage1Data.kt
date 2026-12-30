package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 47 - Stage 1: Musik, Pesta Gala & Acara Pertunjukan
 * Kosakata: 音乐 (yīnyuè), 晚会 (wǎnhuì), 节目 (jiémù)
 */

val bab47Stage1Part1Exercises = listOf(
    Exercise(
        id = "u47_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听轻音乐能放松心情",
        targetPinyin = "Tīngqīng yīnyuè néng fàngsōng xīnqíng",
        targetTranslation = "Mendengarkan musik lembut bisa merilekskan pikiran.",
        dialogueSpeakerText = "今晚的迎新晚会节目真丰富",
        dialogueSpeakerPinyin = "Jīnwǎnde yíngxīn wǎnhuì jiémùzhēn fēngfù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("能:néng", "心情:xīnqíng", "放松:fàngsōng", "音乐:yīnyuè", "听轻:Tīngqīng"),
        correctAnswer = "听轻,音乐,能,放松,心情",
        audioToSpeak = "听轻音乐能放松心情。"
    ),
    Exercise(
        id = "u47_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚的迎新晚会节目真丰富",
        targetPinyin = "Jīnwǎnde yíngxīn wǎnhuì jiémùzhēn fēngfù",
        targetTranslation = "Acara pertunjukan pesta penyambutan malam ini sangat beragam.",
        dialogueSpeakerText = "听轻音乐能放松心情",
        dialogueSpeakerPinyin = "Tīngqīng yīnyuè néng fàngsōng xīnqíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("丰富:fēngfù", "迎新:yíngxīn", "晚会:wǎnhuì", "节目真:jiémùzhēn", "今晚的:Jīnwǎnde"),
        correctAnswer = "今晚的,迎新,晚会,节目真,丰富",
        audioToSpeak = "今晚的迎新晚会节目真丰富。"
    ),
    Exercise(
        id = "u47_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听轻音乐能放松心情",
        targetPinyin = "Tīngqīng yīnyuè néng fàngsōng xīnqíng",
        targetTranslation = "Mendengarkan musik lembut bisa merilekskan pikiran.",
        sentenceWithBlank = "____ 音乐 能 放松 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听轻:Tīngqīng", "心情:xīnqíng", "能:néng", "放松:fàngsōng"),
        correctAnswer = "听轻,心情",
        audioToSpeak = "听轻音乐能放松心情。"
    ),
    Exercise(
        id = "u47_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚的迎新晚会节目真丰富",
        targetPinyin = "Jīnwǎnde yíngxīn wǎnhuì jiémùzhēn fēngfù",
        targetTranslation = "Acara pertunjukan pesta penyambutan malam ini sangat beragam.",
        sentenceWithBlank = "____ 迎新 晚会 节目真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚的:Jīnwǎnde", "丰富:fēngfù", "迎新:yíngxīn", "晚会:wǎnhuì"),
        correctAnswer = "今晚的,丰富",
        audioToSpeak = "今晚的迎新晚会节目真丰富。"
    ),
    Exercise(
        id = "u47_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u47_s1_p1_p1_1", "musik / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s1_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u47_s1_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u47_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_p2_1", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s1_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u47_s1_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u47_s1_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u47_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节目",
        targetPinyin = "jiémù",
        targetTranslation = "acara pertunjukan",
        correctAnswer = "acara pertunjukan",
        audioToSpeak = "节目",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_q3_pc1_opt3", "acara pertunjukan", "", R.drawable.art_art_actor, true),
            PictureOption("u47_s1_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u47_s1_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u47_s1_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u47_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        targetTranslation = "menampilkan / pentas",
        correctAnswer = "menampilkan / pentas",
        audioToSpeak = "表演",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u47_s1_p1_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u47_s1_p1_q3_pc2_opt3", "menampilkan / pentas", "", R.drawable.art_art_actor, true),
            PictureOption("u47_s1_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u47_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p1_q3_1", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s1_p1_q3_2", "晚会", "wǎnhuì", "pesta gala malam"),
            MatchPairItem("u47_s1_p1_q3_3", "节目", "jiémù", "acara pertunjukan"),
            MatchPairItem("u47_s1_p1_q3_4", "表演", "biǎoyǎn", "menampilkan / pentas")
        )
    ),
    Exercise(
        id = "u47_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musik / melodi",
        sentenceWithBlank = "音乐 (________)",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        correctAnswer = "yinyue",
        keyboardKeys = listOf("y", "i", "n", "u", "e", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "音乐"
    ),
    Exercise(
        id = "u47_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesta gala malam",
        sentenceWithBlank = "晚会 (________)",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        correctAnswer = "wanhui",
        keyboardKeys = listOf("w", "a", "n", "h", "u", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "晚会"
    ),
    Exercise(
        id = "u47_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听轻 音乐 能 放松 心情",
        targetPinyin = "Tīngqīng yīnyuè néng fàngsōng xīnqíng",
        targetTranslation = "Mendengarkan musik lembut bisa merilekskan pikiran.",
        options = listOf(
            "Mendengarkan musik lembut bisa merilekskan pikiran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengarkan musik lembut bisa merilekskan pikiran.",
        audioToSpeak = "听轻音乐能放松心情。"
    ),
    Exercise(
        id = "u47_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚的 迎新 晚会 节目真 丰富",
        targetPinyin = "Jīnwǎnde yíngxīn wǎnhuì jiémùzhēn fēngfù",
        targetTranslation = "Acara pertunjukan pesta penyambutan malam ini sangat beragam.",
        options = listOf(
            "Acara pertunjukan pesta penyambutan malam ini sangat beragam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Acara pertunjukan pesta penyambutan malam ini sangat beragam.",
        audioToSpeak = "今晚的迎新晚会节目真丰富。"
    ),
    Exercise(
        id = "u47_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听轻 音乐 能 放松 心情",
        targetPinyin = "Tīngqīng yīnyuè néng fàngsōng xīnqíng",
        targetTranslation = "Mendengarkan musik lembut bisa merilekskan pikiran.",
        sentenceWithBlank = "Mendengarkan ________ lembut bisa merilekskan pikiran.",
        options = listOf("menampilkan", "musik", "pesta gala malam", "acara pertunjukan"),
        correctAnswer = "musik",
        audioToSpeak = "听轻音乐能放松心情。"
    ),
    Exercise(
        id = "u47_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengarkan musik lembut bisa merilekskan pikiran.",
        targetHanzi = "听轻 音乐 能 放松 心情",
        targetPinyin = "Tīngqīng yīnyuè néng fàngsōng xīnqíng",
        wordChips = listOf("能:néng", "心情:xīnqíng", "放松:fàngsōng", "音乐:yīnyuè", "听轻:Tīngqīng"),
        correctAnswer = "听轻,音乐,能,放松,心情",
        illustrationRes = 0,
        audioToSpeak = "听轻音乐能放松心情。"
    ),
    Exercise(
        id = "u47_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Acara pertunjukan pesta penyambutan malam ini sangat beragam.",
        targetHanzi = "今晚的 迎新 晚会 节目真 丰富",
        targetPinyin = "Jīnwǎnde yíngxīn wǎnhuì jiémùzhēn fēngfù",
        wordChips = listOf("丰富:fēngfù", "迎新:yíngxīn", "晚会:wǎnhuì", "节目真:jiémùzhēn", "今晚的:Jīnwǎnde"),
        correctAnswer = "今晚的,迎新,晚会,节目真,丰富",
        audioToSpeak = "今晚的迎新晚会节目真丰富。"
    )
)

val bab47Stage1Part2Exercises = listOf(
    Exercise(
        id = "u47_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_p1_1", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s1_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u47_s1_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u47_s1_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u47_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节目",
        targetPinyin = "jiémù",
        targetTranslation = "acara pertunjukan",
        correctAnswer = "acara pertunjukan",
        audioToSpeak = "节目",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u47_s1_p2_p2_1", "acara pertunjukan", "", R.drawable.art_art_actor, true),
            PictureOption("u47_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u47_s1_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u47_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u47_s1_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u47_s1_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u47_s1_p2_q3_pc1_opt3", "musik / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u47_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        targetTranslation = "menampilkan / pentas",
        correctAnswer = "menampilkan / pentas",
        audioToSpeak = "表演",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u47_s1_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u47_s1_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u47_s1_p2_q3_pc2_opt1", "menampilkan / pentas", "", R.drawable.art_art_actor, true)
        )
    ),
    Exercise(
        id = "u47_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p2_q3_1", "晚会", "wǎnhuì", "pesta gala malam"),
            MatchPairItem("u47_s1_p2_q3_2", "节目", "jiémù", "acara pertunjukan"),
            MatchPairItem("u47_s1_p2_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s1_p2_q3_4", "表演", "biǎoyǎn", "menampilkan / pentas")
        )
    ),
    Exercise(
        id = "u47_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesta gala malam",
        sentenceWithBlank = "晚会 (________)",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        correctAnswer = "wanhui",
        keyboardKeys = listOf("w", "a", "n", "h", "u", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "晚会"
    ),
    Exercise(
        id = "u47_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "acara pertunjukan",
        sentenceWithBlank = "节目 (________)",
        targetHanzi = "节目",
        targetPinyin = "jiémù",
        correctAnswer = "jiemu",
        keyboardKeys = listOf("j", "i", "e", "m", "u", "a", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "节目"
    ),
    Exercise(
        id = "u47_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了准备 元旦晚会 同学们排练了 舞蹈和 合唱等 精彩节目",
        targetPinyin = "Wèilezhǔnbèi Yuándànwǎnhuì tóngxuémenpáiliànle wǔdǎohé héchàngděng jīngcǎijiémù",
        targetTranslation = "Untuk pesta malam Tahun Baru, siswa berlatih tari dan paduan suara yang memukau.",
        options = listOf(
            "Untuk pesta malam Tahun Baru, siswa berlatih tari dan paduan suara yang memukau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Untuk pesta malam Tahun Baru, siswa berlatih tari dan paduan suara yang memukau.",
        audioToSpeak = "为了准备元旦晚会同学们排练了舞蹈和合唱等精彩节目。"
    ),
    Exercise(
        id = "u47_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做饭时放 一首轻快的 音乐整个 厨房都 充满了 快乐气氛",
        targetPinyin = "Zuòfànshífàng yìshǒuqīngkuàide yīnyuèzhěnggè chúfángdōu chōngmǎnle kuàilèqìfēn",
        targetTranslation = "Memutar musik ceria saat memasak membuat seluruh dapur penuh suasana gembira.",
        options = listOf(
            "Memutar musik ceria saat memasak membuat seluruh dapur penuh suasana gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Memutar musik ceria saat memasak membuat seluruh dapur penuh suasana gembira.",
        audioToSpeak = "做饭时放一首轻快的音乐整个厨房都充满了快乐气氛。"
    ),
    Exercise(
        id = "u47_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "为了准备 元旦晚会 同学们排练了 舞蹈和 合唱等 精彩节目",
        targetPinyin = "Wèilezhǔnbèi Yuándànwǎnhuì tóngxuémenpáiliànle wǔdǎohé héchàngděng jīngcǎijiémù",
        targetTranslation = "Untuk pesta malam Tahun Baru, siswa berlatih tari dan paduan suara yang memukau.",
        sentenceWithBlank = "Arti dari 「晚会」 adalah ________.",
        options = listOf("pesta gala malam", "menampilkan", "musik", "acara pertunjukan"),
        correctAnswer = "pesta gala malam",
        audioToSpeak = "为了准备元旦晚会同学们排练了舞蹈和合唱等精彩节目。"
    ),
    Exercise(
        id = "u47_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk pesta malam Tahun Baru, siswa berlatih tari dan paduan suara yang memukau.",
        targetHanzi = "为了准备 元旦晚会 同学们排练了 舞蹈和 合唱等 精彩节目",
        targetPinyin = "Wèilezhǔnbèi Yuándànwǎnhuì tóngxuémenpáiliànle wǔdǎohé héchàngděng jīngcǎijiémù",
        wordChips = listOf("同学们排练了:tóngxuémenpáiliànle", "为了准备:Wèilezhǔnbèi", "舞蹈和:wǔdǎohé", "合唱等:héchàngděng", "元旦晚会:Yuándànwǎnhuì", "精彩节目:jīngcǎijiémù"),
        correctAnswer = "为了准备,元旦晚会,同学们排练了,舞蹈和,合唱等,精彩节目",
        illustrationRes = 0,
        audioToSpeak = "为了准备元旦晚会同学们排练了舞蹈和合唱等精彩节目。"
    ),
    Exercise(
        id = "u47_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Memutar musik ceria saat memasak membuat seluruh dapur penuh suasana gembira.",
        targetHanzi = "做饭时放 一首轻快的 音乐整个 厨房都 充满了 快乐气氛",
        targetPinyin = "Zuòfànshífàng yìshǒuqīngkuàide yīnyuèzhěnggè chúfángdōu chōngmǎnle kuàilèqìfēn",
        wordChips = listOf("快乐气氛:kuàilèqìfēn", "做饭时放:Zuòfànshífàng", "厨房都:chúfángdōu", "充满了:chōngmǎnle", "音乐整个:yīnyuèzhěnggè", "一首轻快的:yìshǒuqīngkuàide"),
        correctAnswer = "做饭时放,一首轻快的,音乐整个,厨房都,充满了,快乐气氛",
        audioToSpeak = "做饭时放一首轻快的音乐整个厨房都充满了快乐气氛。"
    )
)
