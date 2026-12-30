package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 234 - Stage 3: Lorong, Jalur & Umum Dipakai
 * Kosakata: 通道 (tōngdào), 途径 (tújìng), 通用 (tōngyòng)
 */

val bab234Stage3Part1Exercises = listOf(
    Exercise(
        id = "u234_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请不要在安全通道里堆放物品",
        targetPinyin = "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn",
        targetTranslation = "Mohon jangan menumpuk barang di jalur evakuasi.",
        dialogueSpeakerText = "阅读是增长知识的重要途径",
        dialogueSpeakerPinyin = "Yuèdú shì zēngzhǎng zhīshi de zhòngyào tújìng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "物品:wùpǐn", "不要:búyào", "里:lǐ", "安全:ānquán", "请:Qǐng", "堆放:duīfàng", "通道:tōngdào"),
        correctAnswer = "请,不要,在,安全,通道,里,堆放,物品",
        audioToSpeak = "请不要在安全通道里堆放物品。"
    ),
    Exercise(
        id = "u234_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "阅读是增长知识的重要途径",
        targetPinyin = "Yuèdú shì zēngzhǎng zhīshi de zhòngyào tújìng",
        targetTranslation = "Membaca adalah jalur penting untuk menambah pengetahuan.",
        dialogueSpeakerText = "请不要在安全通道里堆放物品",
        dialogueSpeakerPinyin = "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("增长:zēngzhǎng", "是:shì", "的:de", "知识:zhīshi", "途径:tújìng", "阅读:Yuèdú", "重要:zhòngyào"),
        correctAnswer = "阅读,是,增长,知识,的,重要,途径",
        audioToSpeak = "阅读是增长知识的重要途径。"
    ),
    Exercise(
        id = "u234_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请不要在安全通道里堆放物品",
        targetPinyin = "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn",
        targetTranslation = "Mohon jangan menumpuk barang di jalur evakuasi.",
        sentenceWithBlank = "____ 不要 在 安全 通道 里 堆放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "物品:wùpǐn", "在:zài", "不要:búyào"),
        correctAnswer = "请,物品",
        audioToSpeak = "请不要在安全通道里堆放物品。"
    ),
    Exercise(
        id = "u234_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "阅读是增长知识的重要途径",
        targetPinyin = "Yuèdú shì zēngzhǎng zhīshi de zhòngyào tújìng",
        targetTranslation = "Membaca adalah jalur penting untuk menambah pengetahuan.",
        sentenceWithBlank = "____ 是 增长 知识 的 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("阅读:Yuèdú", "途径:tújìng", "增长:zēngzhǎng", "是:shì"),
        correctAnswer = "阅读,途径",
        audioToSpeak = "阅读是增长知识的重要途径。"
    ),
    Exercise(
        id = "u234_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通道",
        targetPinyin = "tōngdào",
        targetTranslation = "lorong / jalur",
        correctAnswer = "lorong / jalur",
        audioToSpeak = "通道",
        pictureOptions = listOf(
            PictureOption("u234_s3_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u234_s3_p1_p1_1", "lorong / jalur", "", R.drawable.art_tour_travel, true),
            PictureOption("u234_s3_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u234_s3_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u234_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "途径",
        targetPinyin = "tújìng",
        targetTranslation = "cara / jalur",
        correctAnswer = "cara / jalur",
        audioToSpeak = "途径",
        pictureOptions = listOf(
            PictureOption("u234_s3_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u234_s3_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u234_s3_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u234_s3_p1_p2_1", "cara / jalur", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u234_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s3_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u234_s3_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u234_s3_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u234_s3_p1_q3_pc1_opt2", "menyampaikan", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s3_p1_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u234_s3_p1_q3_pc2_opt3", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s3_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u234_s3_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u234_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s3_p1_q3_1", "通道", "tōngdào", "lorong / jalur"),
            MatchPairItem("u234_s3_p1_q3_2", "途径", "tújìng", "cara / jalur"),
            MatchPairItem("u234_s3_p1_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s3_p1_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lorong / jalur",
        sentenceWithBlank = "通道 (________)",
        targetHanzi = "通道",
        targetPinyin = "tōngdào",
        correctAnswer = "tongdao",
        keyboardKeys = listOf("t", "o", "n", "g", "d", "a", "e", "i", "u", "b", "h", "j"),
        audioToSpeak = "通道"
    ),
    Exercise(
        id = "u234_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara / jalur",
        sentenceWithBlank = "途径 (________)",
        targetHanzi = "途径",
        targetPinyin = "tújìng",
        correctAnswer = "tujing",
        keyboardKeys = listOf("t", "u", "j", "i", "n", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "途径"
    ),
    Exercise(
        id = "u234_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 不要 在 安全 通道 里 堆放 物品",
        targetPinyin = "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn",
        targetTranslation = "Mohon jangan menumpuk barang di jalur evakuasi.",
        options = listOf(
            "Mohon jangan menumpuk barang di jalur evakuasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon jangan menumpuk barang di jalur evakuasi.",
        audioToSpeak = "请不要在安全通道里堆放物品。"
    ),
    Exercise(
        id = "u234_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阅读 是 增长 知识 的 重要 途径",
        targetPinyin = "Yuèdú shì zēngzhǎng zhīshi de zhòngyào tújìng",
        targetTranslation = "Membaca adalah jalur penting untuk menambah pengetahuan.",
        options = listOf(
            "Membaca adalah jalur penting untuk menambah pengetahuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membaca adalah jalur penting untuk menambah pengetahuan.",
        audioToSpeak = "阅读是增长知识的重要途径。"
    ),
    Exercise(
        id = "u234_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 不要 在 安全 通道 里 堆放 物品",
        targetPinyin = "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn",
        targetTranslation = "Mohon jangan menumpuk barang di jalur evakuasi.",
        sentenceWithBlank = "Arti dari 「通道」 adalah ________.",
        options = listOf("mengirimkan", "menyampaikan", "komunikasi", "lorong"),
        correctAnswer = "lorong",
        audioToSpeak = "请不要在安全通道里堆放物品。"
    ),
    Exercise(
        id = "u234_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon jangan menumpuk barang di jalur evakuasi.",
        targetHanzi = "请 不要 在 安全 通道 里 堆放 物品",
        targetPinyin = "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn",
        wordChips = listOf("在:zài", "物品:wùpǐn", "不要:búyào", "里:lǐ", "安全:ānquán", "请:Qǐng", "堆放:duīfàng", "通道:tōngdào"),
        correctAnswer = "请,不要,在,安全,通道,里,堆放,物品",
        illustrationRes = 0,
        audioToSpeak = "请不要在安全通道里堆放物品。"
    ),
    Exercise(
        id = "u234_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Membaca adalah jalur penting untuk menambah pengetahuan.",
        targetHanzi = "阅读 是 增长 知识 的 重要 途径",
        targetPinyin = "Yuèdú shì zēngzhǎng zhīshi de zhòngyào tújìng",
        wordChips = listOf("增长:zēngzhǎng", "是:shì", "的:de", "知识:zhīshi", "途径:tújìng", "阅读:Yuèdú", "重要:zhòngyào"),
        correctAnswer = "阅读,是,增长,知识,的,重要,途径",
        audioToSpeak = "阅读是增长知识的重要途径。"
    )
)

val bab234Stage3Part2Exercises = listOf(
    Exercise(
        id = "u234_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "途径",
        targetPinyin = "tújìng",
        targetTranslation = "cara / jalur",
        correctAnswer = "cara / jalur",
        audioToSpeak = "途径",
        pictureOptions = listOf(
            PictureOption("u234_s3_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u234_s3_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u234_s3_p2_p1_1", "cara / jalur", "", R.drawable.art_work_clipboard, true),
            PictureOption("u234_s3_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u234_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通用",
        targetPinyin = "tōngyòng",
        targetTranslation = "berlaku umum",
        correctAnswer = "berlaku umum",
        audioToSpeak = "通用",
        pictureOptions = listOf(
            PictureOption("u234_s3_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u234_s3_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u234_s3_p2_p2_1", "berlaku umum", "", R.drawable.art_work_clipboard, true),
            PictureOption("u234_s3_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u234_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s3_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u234_s3_p2_q3_pc1_opt4", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s3_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u234_s3_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u234_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s3_p2_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u234_s3_p2_q3_pc2_opt3", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s3_p2_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u234_s3_p2_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u234_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s3_p2_q3_1", "途径", "tújìng", "cara / jalur"),
            MatchPairItem("u234_s3_p2_q3_2", "通用", "tōngyòng", "berlaku umum"),
            MatchPairItem("u234_s3_p2_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s3_p2_q3_4", "传输", "chuánshū", "mengirimkan / transmisi")
        )
    ),
    Exercise(
        id = "u234_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara / jalur",
        sentenceWithBlank = "途径 (________)",
        targetHanzi = "途径",
        targetPinyin = "tújìng",
        correctAnswer = "tujing",
        keyboardKeys = listOf("t", "u", "j", "i", "n", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "途径"
    ),
    Exercise(
        id = "u234_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlaku umum",
        sentenceWithBlank = "通用 (________)",
        targetHanzi = "通用",
        targetPinyin = "tōngyòng",
        correctAnswer = "tongyong",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "a", "e", "i", "u", "b", "d", "h"),
        audioToSpeak = "通用"
    ),
    Exercise(
        id = "u234_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 充电 接口 几乎 全球 通用",
        targetPinyin = "Zhè zhǒng chōngdiàn jiēkǒu jīhū quánqiú tōngyòng",
        targetTranslation = "Port pengisi daya jenis ini hampir berlaku umum di seluruh dunia.",
        options = listOf(
            "Port pengisi daya jenis ini hampir berlaku umum di seluruh dunia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Port pengisi daya jenis ini hampir berlaku umum di seluruh dunia.",
        audioToSpeak = "这种充电接口几乎全球通用。"
    ),
    Exercise(
        id = "u234_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "机场 为 老人 开通 了 绿色 通道",
        targetPinyin = "Jīchǎng wèi lǎorén kāitōng le lǜsè tōngdào",
        targetTranslation = "Bandara membuka jalur prioritas untuk lansia.",
        options = listOf(
            "Bandara membuka jalur prioritas untuk lansia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bandara membuka jalur prioritas untuk lansia.",
        audioToSpeak = "机场为老人开通了绿色通道。"
    ),
    Exercise(
        id = "u234_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 种 充电 接口 几乎 全球 通用",
        targetPinyin = "Zhè zhǒng chōngdiàn jiēkǒu jīhū quánqiú tōngyòng",
        targetTranslation = "Port pengisi daya jenis ini hampir berlaku umum di seluruh dunia.",
        sentenceWithBlank = "Arti dari 「途径」 adalah ________.",
        options = listOf("komunikasi", "menyampaikan", "mengirimkan", "cara"),
        correctAnswer = "cara",
        audioToSpeak = "这种充电接口几乎全球通用。"
    ),
    Exercise(
        id = "u234_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Port pengisi daya jenis ini hampir berlaku umum di seluruh dunia.",
        targetHanzi = "这 种 充电 接口 几乎 全球 通用",
        targetPinyin = "Zhè zhǒng chōngdiàn jiēkǒu jīhū quánqiú tōngyòng",
        wordChips = listOf("几乎:jīhū", "这:Zhè", "充电:chōngdiàn", "全球:quánqiú", "种:zhǒng", "接口:jiēkǒu", "通用:tōngyòng"),
        correctAnswer = "这,种,充电,接口,几乎,全球,通用",
        illustrationRes = 0,
        audioToSpeak = "这种充电接口几乎全球通用。"
    ),
    Exercise(
        id = "u234_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bandara membuka jalur prioritas untuk lansia.",
        targetHanzi = "机场 为 老人 开通 了 绿色 通道",
        targetPinyin = "Jīchǎng wèi lǎorén kāitōng le lǜsè tōngdào",
        wordChips = listOf("了:le", "老人:lǎorén", "机场:Jīchǎng", "通道:tōngdào", "绿色:lǜsè", "开通:kāitōng", "为:wèi"),
        correctAnswer = "机场,为,老人,开通,了,绿色,通道",
        audioToSpeak = "机场为老人开通了绿色通道。"
    )
)
