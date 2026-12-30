package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 245 - Stage 1: Gudang, Menyimpan & Penyimpanan Data
 * Kosakata: 仓库 (cāngkù), 储存 (chǔcún), 存储 (cúnchǔ)
 */

val bab245Stage1Part1Exercises = listOf(
    Exercise(
        id = "u245_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这批货物昨晚已经全部运进仓库",
        targetPinyin = "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù",
        targetTranslation = "Barang-barang ini semalam sudah semuanya masuk ke gudang.",
        dialogueSpeakerText = "红酒最好储存在阴凉干燥的地方",
        dialogueSpeakerPinyin = "Hóngjiǔ zuìhǎo chǔcún zài yīnliáng gānzào de dìfang",
        dialogueBlankIsFirst = true,
        wordChips = listOf("昨晚:zuówǎn", "仓库:cāngkù", "全部:quánbù", "运进:yùnjìn", "货物:huòwù", "已经:yǐjīng", "这批:Zhèpī"),
        correctAnswer = "这批,货物,昨晚,已经,全部,运进,仓库",
        audioToSpeak = "这批货物昨晚已经全部运进仓库。"
    ),
    Exercise(
        id = "u245_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "红酒最好储存在阴凉干燥的地方",
        targetPinyin = "Hóngjiǔ zuìhǎo chǔcún zài yīnliáng gānzào de dìfang",
        targetTranslation = "Anggur merah paling baik disimpan di tempat yang sejuk dan kering.",
        dialogueSpeakerText = "这批货物昨晚已经全部运进仓库",
        dialogueSpeakerPinyin = "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("阴凉:yīnliáng", "地方:dìfang", "干燥:gānzào", "红酒:Hóngjiǔ", "最好:zuìhǎo", "在:zài", "的:de", "储存:chǔcún"),
        correctAnswer = "红酒,最好,储存,在,阴凉,干燥,的,地方",
        audioToSpeak = "红酒最好储存在阴凉干燥的地方。"
    ),
    Exercise(
        id = "u245_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这批货物昨晚已经全部运进仓库",
        targetPinyin = "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù",
        targetTranslation = "Barang-barang ini semalam sudah semuanya masuk ke gudang.",
        sentenceWithBlank = "____ 货物 昨晚 已经 全部 运进 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这批:Zhèpī", "仓库:cāngkù", "昨晚:zuówǎn", "全部:quánbù"),
        correctAnswer = "这批,仓库",
        audioToSpeak = "这批货物昨晚已经全部运进仓库。"
    ),
    Exercise(
        id = "u245_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "红酒最好储存在阴凉干燥的地方",
        targetPinyin = "Hóngjiǔ zuìhǎo chǔcún zài yīnliáng gānzào de dìfang",
        targetTranslation = "Anggur merah paling baik disimpan di tempat yang sejuk dan kering.",
        sentenceWithBlank = "____ 最好 储存 在 阴凉 干燥 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("红酒:Hóngjiǔ", "地方:dìfang", "阴凉:yīnliáng", "干燥:gānzào"),
        correctAnswer = "红酒,地方",
        audioToSpeak = "红酒最好储存在阴凉干燥的地方。"
    ),
    Exercise(
        id = "u245_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s1_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u245_s1_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u245_s1_p1_p1_1", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s1_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u245_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s1_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u245_s1_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u245_s1_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u245_s1_p1_p2_1", "menyimpan persediaan", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u245_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存储",
        targetPinyin = "cúnchǔ",
        targetTranslation = "menyimpan data",
        correctAnswer = "menyimpan data",
        audioToSpeak = "存储",
        pictureOptions = listOf(
            PictureOption("u245_s1_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u245_s1_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u245_s1_p1_q3_pc1_opt4", "menyimpan data", "", R.drawable.art_digi_internet, true),
            PictureOption("u245_s1_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u245_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "供应",
        targetPinyin = "gōngyìng",
        targetTranslation = "memasok / persediaan",
        correctAnswer = "memasok / persediaan",
        audioToSpeak = "供应",
        pictureOptions = listOf(
            PictureOption("u245_s1_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u245_s1_p1_q3_pc2_opt4", "memasok / persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s1_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u245_s1_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u245_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s1_p1_q3_1", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s1_p1_q3_2", "储存", "chǔcún", "menyimpan persediaan"),
            MatchPairItem("u245_s1_p1_q3_3", "存储", "cúnchǔ", "menyimpan data"),
            MatchPairItem("u245_s1_p1_q3_4", "供应", "gōngyìng", "memasok / persediaan")
        )
    ),
    Exercise(
        id = "u245_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gudang",
        sentenceWithBlank = "仓库 (________)",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        correctAnswer = "cangku",
        keyboardKeys = listOf("c", "a", "n", "g", "k", "u", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "仓库"
    ),
    Exercise(
        id = "u245_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan persediaan",
        sentenceWithBlank = "储存 (________)",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        correctAnswer = "chucun",
        keyboardKeys = listOf("c", "h", "u", "n", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "储存"
    ),
    Exercise(
        id = "u245_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这批 货物 昨晚 已经 全部 运进 仓库",
        targetPinyin = "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù",
        targetTranslation = "Barang-barang ini semalam sudah semuanya masuk ke gudang.",
        options = listOf(
            "Barang-barang ini semalam sudah semuanya masuk ke gudang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barang-barang ini semalam sudah semuanya masuk ke gudang.",
        audioToSpeak = "这批货物昨晚已经全部运进仓库。"
    ),
    Exercise(
        id = "u245_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "红酒 最好 储存 在 阴凉 干燥 的 地方",
        targetPinyin = "Hóngjiǔ zuìhǎo chǔcún zài yīnliáng gānzào de dìfang",
        targetTranslation = "Anggur merah paling baik disimpan di tempat yang sejuk dan kering.",
        options = listOf(
            "Anggur merah paling baik disimpan di tempat yang sejuk dan kering.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anggur merah paling baik disimpan di tempat yang sejuk dan kering.",
        audioToSpeak = "红酒最好储存在阴凉干燥的地方。"
    ),
    Exercise(
        id = "u245_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这批 货物 昨晚 已经 全部 运进 仓库",
        targetPinyin = "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù",
        targetTranslation = "Barang-barang ini semalam sudah semuanya masuk ke gudang.",
        sentenceWithBlank = "Barang-barang ini semalam sudah semuanya masuk ke ________.",
        options = listOf("gudang", "menyimpan persediaan", "memasok", "menyimpan data"),
        correctAnswer = "gudang",
        audioToSpeak = "这批货物昨晚已经全部运进仓库。"
    ),
    Exercise(
        id = "u245_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barang-barang ini semalam sudah semuanya masuk ke gudang.",
        targetHanzi = "这批 货物 昨晚 已经 全部 运进 仓库",
        targetPinyin = "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù",
        wordChips = listOf("昨晚:zuówǎn", "仓库:cāngkù", "全部:quánbù", "运进:yùnjìn", "货物:huòwù", "已经:yǐjīng", "这批:Zhèpī"),
        correctAnswer = "这批,货物,昨晚,已经,全部,运进,仓库",
        illustrationRes = 0,
        audioToSpeak = "这批货物昨晚已经全部运进仓库。"
    ),
    Exercise(
        id = "u245_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anggur merah paling baik disimpan di tempat yang sejuk dan kering.",
        targetHanzi = "红酒 最好 储存 在 阴凉 干燥 的 地方",
        targetPinyin = "Hóngjiǔ zuìhǎo chǔcún zài yīnliáng gānzào de dìfang",
        wordChips = listOf("阴凉:yīnliáng", "地方:dìfang", "干燥:gānzào", "红酒:Hóngjiǔ", "最好:zuìhǎo", "在:zài", "的:de", "储存:chǔcún"),
        correctAnswer = "红酒,最好,储存,在,阴凉,干燥,的,地方",
        audioToSpeak = "红酒最好储存在阴凉干燥的地方。"
    )
)

val bab245Stage1Part2Exercises = listOf(
    Exercise(
        id = "u245_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s1_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u245_s1_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u245_s1_p2_p1_1", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s1_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u245_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存储",
        targetPinyin = "cúnchǔ",
        targetTranslation = "menyimpan data",
        correctAnswer = "menyimpan data",
        audioToSpeak = "存储",
        pictureOptions = listOf(
            PictureOption("u245_s1_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u245_s1_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u245_s1_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u245_s1_p2_p2_1", "menyimpan data", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u245_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s1_p2_q3_pc1_opt3", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s1_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u245_s1_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u245_s1_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u245_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "供应",
        targetPinyin = "gōngyìng",
        targetTranslation = "memasok / persediaan",
        correctAnswer = "memasok / persediaan",
        audioToSpeak = "供应",
        pictureOptions = listOf(
            PictureOption("u245_s1_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u245_s1_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u245_s1_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u245_s1_p2_q3_pc2_opt2", "memasok / persediaan", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u245_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s1_p2_q3_1", "储存", "chǔcún", "menyimpan persediaan"),
            MatchPairItem("u245_s1_p2_q3_2", "存储", "cúnchǔ", "menyimpan data"),
            MatchPairItem("u245_s1_p2_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s1_p2_q3_4", "供应", "gōngyìng", "memasok / persediaan")
        )
    ),
    Exercise(
        id = "u245_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan persediaan",
        sentenceWithBlank = "储存 (________)",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        correctAnswer = "chucun",
        keyboardKeys = listOf("c", "h", "u", "n", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "储存"
    ),
    Exercise(
        id = "u245_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan data",
        sentenceWithBlank = "存储 (________)",
        targetHanzi = "存储",
        targetPinyin = "cúnchǔ",
        correctAnswer = "cunchu",
        keyboardKeys = listOf("c", "u", "n", "h", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "存储"
    ),
    Exercise(
        id = "u245_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "云盘 可以 方便 地 存储 照片 和 文档",
        targetPinyin = "Yúnpán kěyǐ fāngbiàn de cúnchǔ zhàopiàn hé wéndàng",
        targetTranslation = "Penyimpanan awan memudahkan menyimpan foto dan dokumen.",
        options = listOf(
            "Penyimpanan awan memudahkan menyimpan foto dan dokumen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penyimpanan awan memudahkan menyimpan foto dan dokumen.",
        audioToSpeak = "云盘可以方便地存储照片和文档。"
    ),
    Exercise(
        id = "u245_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 存储 空间 快 满了 得 清理 一下",
        targetPinyin = "Shǒujī cúnchǔ kōngjiān kuài mǎnle děi qīnglǐ yíxià",
        targetTranslation = "Ruang penyimpanan ponsel hampir penuh, perlu dibersihkan sebentar.",
        options = listOf(
            "Ruang penyimpanan ponsel hampir penuh, perlu dibersihkan sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ruang penyimpanan ponsel hampir penuh, perlu dibersihkan sebentar.",
        audioToSpeak = "手机存储空间快满了得清理一下。"
    ),
    Exercise(
        id = "u245_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "云盘 可以 方便 地 存储 照片 和 文档",
        targetPinyin = "Yúnpán kěyǐ fāngbiàn de cúnchǔ zhàopiàn hé wéndàng",
        targetTranslation = "Penyimpanan awan memudahkan menyimpan foto dan dokumen.",
        sentenceWithBlank = "Arti dari 「储存」 adalah ________.",
        options = listOf("gudang", "menyimpan persediaan", "memasok", "menyimpan data"),
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "云盘可以方便地存储照片和文档。"
    ),
    Exercise(
        id = "u245_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyimpanan awan memudahkan menyimpan foto dan dokumen.",
        targetHanzi = "云盘 可以 方便 地 存储 照片 和 文档",
        targetPinyin = "Yúnpán kěyǐ fāngbiàn de cúnchǔ zhàopiàn hé wéndàng",
        wordChips = listOf("和:hé", "地:de", "云盘:Yúnpán", "存储:cúnchǔ", "文档:wéndàng", "方便:fāngbiàn", "照片:zhàopiàn", "可以:kěyǐ"),
        correctAnswer = "云盘,可以,方便,地,存储,照片,和,文档",
        illustrationRes = 0,
        audioToSpeak = "云盘可以方便地存储照片和文档。"
    ),
    Exercise(
        id = "u245_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ruang penyimpanan ponsel hampir penuh, perlu dibersihkan sebentar.",
        targetHanzi = "手机 存储 空间 快 满了 得 清理 一下",
        targetPinyin = "Shǒujī cúnchǔ kōngjiān kuài mǎnle děi qīnglǐ yíxià",
        wordChips = listOf("清理:qīnglǐ", "满了:mǎnle", "得:děi", "空间:kōngjiān", "手机:Shǒujī", "快:kuài", "存储:cúnchǔ", "一下:yíxià"),
        correctAnswer = "手机,存储,空间,快,满了,得,清理,一下",
        audioToSpeak = "手机存储空间快满了得清理一下。"
    )
)
