package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 3: Peduli, Perhatian Hangat & Ramah Tamu
 * Kosakata: 关爱 (guān'ài), 关怀 (guānhuái), 好客 (hàokè)
 */

val bab271Stage3Part1Exercises = listOf(
    Exercise(
        id = "u271_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "社区志愿者经常去关爱独居的老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        dialogueSpeakerText = "这里的居民非常热情好客让人很温暖",
        dialogueSpeakerPinyin = "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "独居:dújū", "社区:Shèqū", "关爱:guān'ài", "的:de", "志愿者:zhìyuànzhě", "老人:lǎorén", "经常:jīngcháng"),
        correctAnswer = "社区,志愿者,经常,去,关爱,独居,的,老人",
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的居民非常热情好客让人很温暖",
        targetPinyin = "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn",
        targetTranslation = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        dialogueSpeakerText = "社区志愿者经常去关爱独居的老人",
        dialogueSpeakerPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("让人:ràngrén", "居民:jūmín", "这里的:Zhèlǐde", "温暖:wēnnuǎn", "好客:hàokè", "很:hěn", "热情:rèqíng", "非常:fēicháng"),
        correctAnswer = "这里的,居民,非常,热情,好客,让人,很,温暖",
        audioToSpeak = "这里的居民非常热情好客让人很温暖。"
    ),
    Exercise(
        id = "u271_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "社区志愿者经常去关爱独居的老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        sentenceWithBlank = "____ 志愿者 经常 去 关爱 独居 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("社区:Shèqū", "老人:lǎorén", "去:qù", "独居:dújū"),
        correctAnswer = "社区,老人",
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的居民非常热情好客让人很温暖",
        targetPinyin = "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn",
        targetTranslation = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        sentenceWithBlank = "____ 居民 非常 热情 好客 让人 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里的:Zhèlǐde", "温暖:wēnnuǎn", "让人:ràngrén", "居民:jūmín"),
        correctAnswer = "这里的,温暖",
        audioToSpeak = "这里的居民非常热情好客让人很温暖。"
    ),
    Exercise(
        id = "u271_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关爱",
        targetPinyin = "guān'ài",
        targetTranslation = "menyayangi / peduli",
        correctAnswer = "menyayangi / peduli",
        audioToSpeak = "关爱",
        pictureOptions = listOf(
            PictureOption("u271_s3_p1_p1_1", "menyayangi / peduli", "", R.drawable.art_rel_couple, true),
            PictureOption("u271_s3_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u271_s3_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u271_s3_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u271_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        targetTranslation = "perhatian hangat",
        correctAnswer = "perhatian hangat",
        audioToSpeak = "关怀",
        pictureOptions = listOf(
            PictureOption("u271_s3_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u271_s3_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u271_s3_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u271_s3_p1_p2_1", "perhatian hangat", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u271_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s3_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u271_s3_p1_q3_pc1_opt4", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s3_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u271_s3_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u271_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s3_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u271_s3_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u271_s3_p1_q3_pc2_opt1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s3_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u271_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s3_p1_q3_1", "关爱", "guān'ài", "menyayangi / peduli"),
            MatchPairItem("u271_s3_p1_q3_2", "关怀", "guānhuái", "perhatian hangat"),
            MatchPairItem("u271_s3_p1_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s3_p1_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyayangi / peduli",
        sentenceWithBlank = "关爱 (________)",
        targetHanzi = "关爱",
        targetPinyin = "guān'ài",
        correctAnswer = "guanai",
        keyboardKeys = listOf("g", "u", "a", "n", "i", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "关爱"
    ),
    Exercise(
        id = "u271_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhatian hangat",
        sentenceWithBlank = "关怀 (________)",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        correctAnswer = "guanhuai",
        keyboardKeys = listOf("g", "u", "a", "n", "h", "i", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "关怀"
    ),
    Exercise(
        id = "u271_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 志愿者 经常 去 关爱 独居 的 老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        options = listOf(
            "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里的 居民 非常 热情 好客 让人 很 温暖",
        targetPinyin = "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn",
        targetTranslation = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        options = listOf(
            "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        audioToSpeak = "这里的居民非常热情好客让人很温暖。"
    ),
    Exercise(
        id = "u271_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "社区 志愿者 经常 去 关爱 独居 的 老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        sentenceWithBlank = "Arti dari 「关爱」 adalah ________.",
        options = listOf("menimbang", "poin utama", "menyayangi", "unsur penting"),
        correctAnswer = "menyayangi",
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Relawan komunitas sering mengunjungi dan peduli pada lansia.",
        targetHanzi = "社区 志愿者 经常 去 关爱 独居 的 老人",
        targetPinyin = "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén",
        wordChips = listOf("去:qù", "独居:dújū", "社区:Shèqū", "关爱:guān'ài", "的:de", "志愿者:zhìyuànzhě", "老人:lǎorén", "经常:jīngcháng"),
        correctAnswer = "社区,志愿者,经常,去,关爱,独居,的,老人",
        illustrationRes = 0,
        audioToSpeak = "社区志愿者经常去关爱独居的老人。"
    ),
    Exercise(
        id = "u271_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Penduduk di sini sangat ramah menyambut tamu sehingga terasa hangat.",
        targetHanzi = "这里的 居民 非常 热情 好客 让人 很 温暖",
        targetPinyin = "Zhèlǐde jūmín fēicháng rèqíng hàokè ràngrén hěn wēnnuǎn",
        wordChips = listOf("让人:ràngrén", "居民:jūmín", "这里的:Zhèlǐde", "温暖:wēnnuǎn", "好客:hàokè", "很:hěn", "热情:rèqíng", "非常:fēicháng"),
        correctAnswer = "这里的,居民,非常,热情,好客,让人,很,温暖",
        audioToSpeak = "这里的居民非常热情好客让人很温暖。"
    )
)

val bab271Stage3Part2Exercises = listOf(
    Exercise(
        id = "u271_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        targetTranslation = "perhatian hangat",
        correctAnswer = "perhatian hangat",
        audioToSpeak = "关怀",
        pictureOptions = listOf(
            PictureOption("u271_s3_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u271_s3_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u271_s3_p2_p1_1", "perhatian hangat", "", R.drawable.art_rel_care, true),
            PictureOption("u271_s3_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u271_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好客",
        targetPinyin = "hàokè",
        targetTranslation = "ramah menyambut tamu",
        correctAnswer = "ramah menyambut tamu",
        audioToSpeak = "好客",
        pictureOptions = listOf(
            PictureOption("u271_s3_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u271_s3_p2_p2_1", "ramah menyambut tamu", "", R.drawable.art_rel_care, true),
            PictureOption("u271_s3_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u271_s3_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u271_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s3_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u271_s3_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u271_s3_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u271_s3_p2_q3_pc1_opt3", "poin utama", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u271_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s3_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u271_s3_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u271_s3_p2_q3_pc2_opt3", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s3_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u271_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s3_p2_q3_1", "关怀", "guānhuái", "perhatian hangat"),
            MatchPairItem("u271_s3_p2_q3_2", "好客", "hàokè", "ramah menyambut tamu"),
            MatchPairItem("u271_s3_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s3_p2_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhatian hangat",
        sentenceWithBlank = "关怀 (________)",
        targetHanzi = "关怀",
        targetPinyin = "guānhuái",
        correctAnswer = "guanhuai",
        keyboardKeys = listOf("g", "u", "a", "n", "h", "i", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "关怀"
    ),
    Exercise(
        id = "u271_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah menyambut tamu",
        sentenceWithBlank = "好客 (________)",
        targetHanzi = "好客",
        targetPinyin = "hàokè",
        correctAnswer = "haoke",
        keyboardKeys = listOf("h", "a", "o", "k", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "好客"
    ),
    Exercise(
        id = "u271_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生病 时 朋友们的 关怀 让我 很快 好了 起来",
        targetPinyin = "Shēngbìng shí péngyoumende guānhuái ràngwǒ hěnkuài hǎole qǐlái",
        targetTranslation = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        options = listOf(
            "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        audioToSpeak = "生病时朋友们的关怀让我很快好了起来。"
    ),
    Exercise(
        id = "u271_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关爱 家人 就从 每天 一句 温暖 问候 开始",
        targetPinyin = "Guān'ài jiārén jiùcóng měitiān yíjù wēnnuǎn wènhòu kāishǐ",
        targetTranslation = "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
        options = listOf(
            "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
        audioToSpeak = "关爱家人就从每天一句温暖问候开始。"
    ),
    Exercise(
        id = "u271_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "生病 时 朋友们的 关怀 让我 很快 好了 起来",
        targetPinyin = "Shēngbìng shí péngyoumende guānhuái ràngwǒ hěnkuài hǎole qǐlái",
        targetTranslation = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        sentenceWithBlank = "Arti dari 「关怀」 adalah ________.",
        options = listOf("poin utama", "perhatian hangat", "menimbang", "unsur penting"),
        correctAnswer = "perhatian hangat",
        audioToSpeak = "生病时朋友们的关怀让我很快好了起来。"
    ),
    Exercise(
        id = "u271_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat sakit, perhatian teman-teman membuat saya cepat pulih.",
        targetHanzi = "生病 时 朋友们的 关怀 让我 很快 好了 起来",
        targetPinyin = "Shēngbìng shí péngyoumende guānhuái ràngwǒ hěnkuài hǎole qǐlái",
        wordChips = listOf("朋友们的:péngyoumende", "时:shí", "起来:qǐlái", "很快:hěnkuài", "让我:ràngwǒ", "好了:hǎole", "生病:Shēngbìng", "关怀:guānhuái"),
        correctAnswer = "生病,时,朋友们的,关怀,让我,很快,好了,起来",
        illustrationRes = 0,
        audioToSpeak = "生病时朋友们的关怀让我很快好了起来。"
    ),
    Exercise(
        id = "u271_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menyayangi keluarga dimulai dari sapaan hangat setiap hari.",
        targetHanzi = "关爱 家人 就从 每天 一句 温暖 问候 开始",
        targetPinyin = "Guān'ài jiārén jiùcóng měitiān yíjù wēnnuǎn wènhòu kāishǐ",
        wordChips = listOf("开始:kāishǐ", "问候:wènhòu", "温暖:wēnnuǎn", "家人:jiārén", "一句:yíjù", "每天:měitiān", "关爱:Guān'ài", "就从:jiùcóng"),
        correctAnswer = "关爱,家人,就从,每天,一句,温暖,问候,开始",
        audioToSpeak = "关爱家人就从每天一句温暖问候开始。"
    )
)
