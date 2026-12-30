package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 265 - Stage 1: Mewariskan, Meneruskan & Mengambil Pelajaran
 * Kosakata: 传承 (chuánchéng), 继承 (jìchéng), 借鉴 (jièjiàn)
 */

val bab265Stage1Part1Exercises = listOf(
    Exercise(
        id = "u265_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年轻一代正在用新方式传承传统文化",
        targetPinyin = "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà",
        targetTranslation = "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.",
        dialogueSpeakerText = "我们可以借鉴别人的成功经验少走弯路",
        dialogueSpeakerPinyin = "Wǒmenkěyǐ jièjiàn biérén de chénggōng jīngyàn shǎozǒu wānlù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("用新:yòngxīn", "方式:fāngshì", "年轻:Niánqīng", "正在:zhèngzài", "传统:chuántǒng", "一代:yídài", "文化:wénhuà", "传承:chuánchéng"),
        correctAnswer = "年轻,一代,正在,用新,方式,传承,传统,文化",
        audioToSpeak = "年轻一代正在用新方式传承传统文化。"
    ),
    Exercise(
        id = "u265_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们可以借鉴别人的成功经验少走弯路",
        targetPinyin = "Wǒmenkěyǐ jièjiàn biérén de chénggōng jīngyàn shǎozǒu wānlù",
        targetTranslation = "Kita dapat mengambil pelajaran dari pengalaman sukses orang lain.",
        dialogueSpeakerText = "年轻一代正在用新方式传承传统文化",
        dialogueSpeakerPinyin = "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("成功:chénggōng", "弯路:wānlù", "我们可以:Wǒmenkěyǐ", "别人:biérén", "借鉴:jièjiàn", "的:de", "少走:shǎozǒu", "经验:jīngyàn"),
        correctAnswer = "我们可以,借鉴,别人,的,成功,经验,少走,弯路",
        audioToSpeak = "我们可以借鉴别人的成功经验少走弯路。"
    ),
    Exercise(
        id = "u265_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年轻一代正在用新方式传承传统文化",
        targetPinyin = "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà",
        targetTranslation = "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.",
        sentenceWithBlank = "____ 一代 正在 用新 方式 传承 传统 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年轻:Niánqīng", "文化:wénhuà", "用新:yòngxīn", "方式:fāngshì"),
        correctAnswer = "年轻,文化",
        audioToSpeak = "年轻一代正在用新方式传承传统文化。"
    ),
    Exercise(
        id = "u265_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们可以借鉴别人的成功经验少走弯路",
        targetPinyin = "Wǒmenkěyǐ jièjiàn biérén de chénggōng jīngyàn shǎozǒu wānlù",
        targetTranslation = "Kita dapat mengambil pelajaran dari pengalaman sukses orang lain.",
        sentenceWithBlank = "____ 借鉴 别人 的 成功 经验 少走 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们可以:Wǒmenkěyǐ", "弯路:wānlù", "成功:chénggōng", "别人:biérén"),
        correctAnswer = "我们可以,弯路",
        audioToSpeak = "我们可以借鉴别人的成功经验少走弯路。"
    ),
    Exercise(
        id = "u265_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s1_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u265_s1_p1_p1_1", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s1_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u265_s1_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u265_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s1_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u265_s1_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u265_s1_p1_p2_1", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s1_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u265_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借鉴",
        targetPinyin = "jièjiàn",
        targetTranslation = "belajar dari pengalaman lain",
        correctAnswer = "belajar dari pengalaman lain",
        audioToSpeak = "借鉴",
        pictureOptions = listOf(
            PictureOption("u265_s1_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u265_s1_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u265_s1_p1_q3_pc1_opt1", "belajar dari pengalaman lain", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s1_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u265_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多元",
        targetPinyin = "duōyuán",
        targetTranslation = "beragam / multikultural",
        correctAnswer = "beragam / multikultural",
        audioToSpeak = "多元",
        pictureOptions = listOf(
            PictureOption("u265_s1_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u265_s1_p1_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u265_s1_p1_q3_pc2_opt2", "beragam / multikultural", "", R.drawable.art_yuan_currency, true),
            PictureOption("u265_s1_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u265_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s1_p1_q3_1", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s1_p1_q3_2", "继承", "jìchéng", "mewarisi"),
            MatchPairItem("u265_s1_p1_q3_3", "借鉴", "jièjiàn", "belajar dari pengalaman lain"),
            MatchPairItem("u265_s1_p1_q3_4", "多元", "duōyuán", "beragam / multikultural")
        )
    ),
    Exercise(
        id = "u265_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melestarikan & meneruskan",
        sentenceWithBlank = "传承 (________)",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        correctAnswer = "chuancheng",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "e", "g", "i", "o", "b", "d", "j"),
        audioToSpeak = "传承"
    ),
    Exercise(
        id = "u265_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewarisi",
        sentenceWithBlank = "继承 (________)",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        correctAnswer = "jicheng",
        keyboardKeys = listOf("j", "i", "c", "h", "e", "n", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "继承"
    ),
    Exercise(
        id = "u265_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻 一代 正在 用新 方式 传承 传统 文化",
        targetPinyin = "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà",
        targetTranslation = "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.",
        options = listOf(
            "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.",
        audioToSpeak = "年轻一代正在用新方式传承传统文化。"
    ),
    Exercise(
        id = "u265_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们可以 借鉴 别人 的 成功 经验 少走 弯路",
        targetPinyin = "Wǒmenkěyǐ jièjiàn biérén de chénggōng jīngyàn shǎozǒu wānlù",
        targetTranslation = "Kita dapat mengambil pelajaran dari pengalaman sukses orang lain.",
        options = listOf(
            "Kita dapat mengambil pelajaran dari pengalaman sukses orang lain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita dapat mengambil pelajaran dari pengalaman sukses orang lain.",
        audioToSpeak = "我们可以借鉴别人的成功经验少走弯路。"
    ),
    Exercise(
        id = "u265_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "年轻 一代 正在 用新 方式 传承 传统 文化",
        targetPinyin = "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà",
        targetTranslation = "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.",
        sentenceWithBlank = "Arti dari 「传承」 adalah ________.",
        options = listOf("mewarisi", "belajar dari pengalaman lain", "melestarikan & meneruskan", "beragam"),
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "年轻一代正在用新方式传承传统文化。"
    ),
    Exercise(
        id = "u265_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.",
        targetHanzi = "年轻 一代 正在 用新 方式 传承 传统 文化",
        targetPinyin = "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà",
        wordChips = listOf("用新:yòngxīn", "方式:fāngshì", "年轻:Niánqīng", "正在:zhèngzài", "传统:chuántǒng", "一代:yídài", "文化:wénhuà", "传承:chuánchéng"),
        correctAnswer = "年轻,一代,正在,用新,方式,传承,传统,文化",
        illustrationRes = 0,
        audioToSpeak = "年轻一代正在用新方式传承传统文化。"
    ),
    Exercise(
        id = "u265_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kita dapat mengambil pelajaran dari pengalaman sukses orang lain.",
        targetHanzi = "我们可以 借鉴 别人 的 成功 经验 少走 弯路",
        targetPinyin = "Wǒmenkěyǐ jièjiàn biérén de chénggōng jīngyàn shǎozǒu wānlù",
        wordChips = listOf("成功:chénggōng", "弯路:wānlù", "我们可以:Wǒmenkěyǐ", "别人:biérén", "借鉴:jièjiàn", "的:de", "少走:shǎozǒu", "经验:jīngyàn"),
        correctAnswer = "我们可以,借鉴,别人,的,成功,经验,少走,弯路",
        audioToSpeak = "我们可以借鉴别人的成功经验少走弯路。"
    )
)

val bab265Stage1Part2Exercises = listOf(
    Exercise(
        id = "u265_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s1_p2_p1_1", "mewarisi", "", R.drawable.art_tour_travel, true),
            PictureOption("u265_s1_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u265_s1_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u265_s1_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u265_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "借鉴",
        targetPinyin = "jièjiàn",
        targetTranslation = "belajar dari pengalaman lain",
        correctAnswer = "belajar dari pengalaman lain",
        audioToSpeak = "借鉴",
        pictureOptions = listOf(
            PictureOption("u265_s1_p2_p2_1", "belajar dari pengalaman lain", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s1_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u265_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u265_s1_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u265_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s1_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u265_s1_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u265_s1_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u265_s1_p2_q3_pc1_opt3", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u265_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多元",
        targetPinyin = "duōyuán",
        targetTranslation = "beragam / multikultural",
        correctAnswer = "beragam / multikultural",
        audioToSpeak = "多元",
        pictureOptions = listOf(
            PictureOption("u265_s1_p2_q3_pc2_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u265_s1_p2_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u265_s1_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u265_s1_p2_q3_pc2_opt3", "beragam / multikultural", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u265_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s1_p2_q3_1", "继承", "jìchéng", "mewarisi"),
            MatchPairItem("u265_s1_p2_q3_2", "借鉴", "jièjiàn", "belajar dari pengalaman lain"),
            MatchPairItem("u265_s1_p2_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s1_p2_q3_4", "多元", "duōyuán", "beragam / multikultural")
        )
    ),
    Exercise(
        id = "u265_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewarisi",
        sentenceWithBlank = "继承 (________)",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        correctAnswer = "jicheng",
        keyboardKeys = listOf("j", "i", "c", "h", "e", "n", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "继承"
    ),
    Exercise(
        id = "u265_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belajar dari pengalaman lain",
        sentenceWithBlank = "借鉴 (________)",
        targetHanzi = "借鉴",
        targetPinyin = "jièjiàn",
        correctAnswer = "jiejian",
        keyboardKeys = listOf("j", "i", "e", "a", "n", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "借鉴"
    ),
    Exercise(
        id = "u265_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "儿子 继承 了 父亲 经营 多年的 老茶馆",
        targetPinyin = "Érzi jìchéng le fùqīn jīngyíng duōniánde lǎocháguǎn",
        targetTranslation = "Anak laki-laki mewarisi kedai teh tua yang dikelola ayahnya bertahun-tahun.",
        options = listOf(
            "Anak laki-laki mewarisi kedai teh tua yang dikelola ayahnya bertahun-tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak laki-laki mewarisi kedai teh tua yang dikelola ayahnya bertahun-tahun.",
        audioToSpeak = "儿子继承了父亲经营多年的老茶馆。"
    ),
    Exercise(
        id = "u265_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 手工 技艺 已经 传承 了 两百 多年",
        targetPinyin = "Zhèxiàng shǒugōng jìyì yǐjīng chuánchéng le liǎngbǎi duōnián",
        targetTranslation = "Kerajinan tangan ini sudah diwariskan lebih dari dua ratus tahun.",
        options = listOf(
            "Kerajinan tangan ini sudah diwariskan lebih dari dua ratus tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kerajinan tangan ini sudah diwariskan lebih dari dua ratus tahun.",
        audioToSpeak = "这项手工技艺已经传承了两百多年。"
    ),
    Exercise(
        id = "u265_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "儿子 继承 了 父亲 经营 多年的 老茶馆",
        targetPinyin = "Érzi jìchéng le fùqīn jīngyíng duōniánde lǎocháguǎn",
        targetTranslation = "Anak laki-laki mewarisi kedai teh tua yang dikelola ayahnya bertahun-tahun.",
        sentenceWithBlank = "Anak laki-laki ________ kedai teh tua yang dikelola ayahnya bertahun-tahun.",
        options = listOf("beragam", "mewarisi", "belajar dari pengalaman lain", "melestarikan & meneruskan"),
        correctAnswer = "mewarisi",
        audioToSpeak = "儿子继承了父亲经营多年的老茶馆。"
    ),
    Exercise(
        id = "u265_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak laki-laki mewarisi kedai teh tua yang dikelola ayahnya bertahun-tahun.",
        targetHanzi = "儿子 继承 了 父亲 经营 多年的 老茶馆",
        targetPinyin = "Érzi jìchéng le fùqīn jīngyíng duōniánde lǎocháguǎn",
        wordChips = listOf("了:le", "继承:jìchéng", "经营:jīngyíng", "儿子:Érzi", "老茶馆:lǎocháguǎn", "父亲:fùqīn", "多年的:duōniánde"),
        correctAnswer = "儿子,继承,了,父亲,经营,多年的,老茶馆",
        illustrationRes = 0,
        audioToSpeak = "儿子继承了父亲经营多年的老茶馆。"
    ),
    Exercise(
        id = "u265_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kerajinan tangan ini sudah diwariskan lebih dari dua ratus tahun.",
        targetHanzi = "这项 手工 技艺 已经 传承 了 两百 多年",
        targetPinyin = "Zhèxiàng shǒugōng jìyì yǐjīng chuánchéng le liǎngbǎi duōnián",
        wordChips = listOf("多年:duōnián", "了:le", "技艺:jìyì", "已经:yǐjīng", "两百:liǎngbǎi", "这项:Zhèxiàng", "传承:chuánchéng", "手工:shǒugōng"),
        correctAnswer = "这项,手工,技艺,已经,传承,了,两百,多年",
        audioToSpeak = "这项手工技艺已经传承了两百多年。"
    )
)
