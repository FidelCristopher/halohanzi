package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 249 - Stage 2: Produk Lokal, Seprofesi & Luar Dalam
 * Kosakata: 国产 (guóchǎn), 同行 (tóngháng), 内外 (nèiwài)
 */

val bab249Stage2Part1Exercises = listOf(
    Exercise(
        id = "u249_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在很多国产电子产品质量非常好",
        targetPinyin = "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo",
        targetTranslation = "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.",
        dialogueSpeakerText = "这次行业峰会让很多同行聚在一起",
        dialogueSpeakerPinyin = "Zhècì hángyè fēnghuì ràng hěnduō tóngháng jùzài yìqǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好:hǎo", "电子:diànzǐ", "现在:Xiànzài", "产品:chǎnpǐn", "质量:zhìliàng", "非常:fēicháng", "国产:guóchǎn", "很多:hěnduō"),
        correctAnswer = "现在,很多,国产,电子,产品,质量,非常,好",
        audioToSpeak = "现在很多国产电子产品质量非常好。"
    ),
    Exercise(
        id = "u249_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次行业峰会让很多同行聚在一起",
        targetPinyin = "Zhècì hángyè fēnghuì ràng hěnduō tóngháng jùzài yìqǐ",
        targetTranslation = "Konferensi industri ini mempertemukan banyak rekan seprofesi.",
        dialogueSpeakerText = "现在很多国产电子产品质量非常好",
        dialogueSpeakerPinyin = "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这次:Zhècì", "很多:hěnduō", "行业:hángyè", "峰会:fēnghuì", "让:ràng", "一起:yìqǐ", "聚在:jùzài", "同行:tóngháng"),
        correctAnswer = "这次,行业,峰会,让,很多,同行,聚在,一起",
        audioToSpeak = "这次行业峰会让很多同行聚在一起。"
    ),
    Exercise(
        id = "u249_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在很多国产电子产品质量非常好",
        targetPinyin = "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo",
        targetTranslation = "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.",
        sentenceWithBlank = "____ 很多 国产 电子 产品 质量 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "好:hǎo", "电子:diànzǐ", "产品:chǎnpǐn"),
        correctAnswer = "现在,好",
        audioToSpeak = "现在很多国产电子产品质量非常好。"
    ),
    Exercise(
        id = "u249_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次行业峰会让很多同行聚在一起",
        targetPinyin = "Zhècì hángyè fēnghuì ràng hěnduō tóngháng jùzài yìqǐ",
        targetTranslation = "Konferensi industri ini mempertemukan banyak rekan seprofesi.",
        sentenceWithBlank = "____ 行业 峰会 让 很多 同行 聚在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "一起:yìqǐ", "很多:hěnduō", "行业:hángyè"),
        correctAnswer = "这次,一起",
        audioToSpeak = "这次行业峰会让很多同行聚在一起。"
    ),
    Exercise(
        id = "u249_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国产",
        targetPinyin = "guóchǎn",
        targetTranslation = "buatan dalam negeri",
        correctAnswer = "buatan dalam negeri",
        audioToSpeak = "国产",
        pictureOptions = listOf(
            PictureOption("u249_s2_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u249_s2_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u249_s2_p1_p1_1", "buatan dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s2_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u249_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同行",
        targetPinyin = "tóngháng",
        targetTranslation = "rekan seprofesi",
        correctAnswer = "rekan seprofesi",
        audioToSpeak = "同行",
        pictureOptions = listOf(
            PictureOption("u249_s2_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u249_s2_p1_p2_1", "rekan seprofesi", "", R.drawable.art_rel_handshake, true),
            PictureOption("u249_s2_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u249_s2_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u249_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s2_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u249_s2_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u249_s2_p1_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u249_s2_p1_q3_pc1_opt2", "diplomasi", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u249_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s2_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u249_s2_p1_q3_pc2_opt4", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s2_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u249_s2_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u249_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s2_p1_q3_1", "国产", "guóchǎn", "buatan dalam negeri"),
            MatchPairItem("u249_s2_p1_q3_2", "同行", "tóngháng", "rekan seprofesi"),
            MatchPairItem("u249_s2_p1_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s2_p1_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buatan dalam negeri",
        sentenceWithBlank = "国产 (________)",
        targetHanzi = "国产",
        targetPinyin = "guóchǎn",
        correctAnswer = "guochan",
        keyboardKeys = listOf("g", "u", "o", "c", "h", "a", "n", "e", "i", "b", "d", "j"),
        audioToSpeak = "国产"
    ),
    Exercise(
        id = "u249_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan seprofesi",
        sentenceWithBlank = "同行 (________)",
        targetHanzi = "同行",
        targetPinyin = "tóngháng",
        correctAnswer = "tonghang",
        keyboardKeys = listOf("t", "o", "n", "g", "h", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "同行"
    ),
    Exercise(
        id = "u249_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 很多 国产 电子 产品 质量 非常 好",
        targetPinyin = "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo",
        targetTranslation = "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.",
        options = listOf(
            "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.",
        audioToSpeak = "现在很多国产电子产品质量非常好。"
    ),
    Exercise(
        id = "u249_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 行业 峰会 让 很多 同行 聚在 一起",
        targetPinyin = "Zhècì hángyè fēnghuì ràng hěnduō tóngháng jùzài yìqǐ",
        targetTranslation = "Konferensi industri ini mempertemukan banyak rekan seprofesi.",
        options = listOf(
            "Konferensi industri ini mempertemukan banyak rekan seprofesi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Konferensi industri ini mempertemukan banyak rekan seprofesi.",
        audioToSpeak = "这次行业峰会让很多同行聚在一起。"
    ),
    Exercise(
        id = "u249_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 很多 国产 电子 产品 质量 非常 好",
        targetPinyin = "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo",
        targetTranslation = "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.",
        sentenceWithBlank = "Arti dari 「国产」 adalah ________.",
        options = listOf("diplomasi", "dalam dan luar negeri", "buatan dalam negeri", "interaksi sosial"),
        correctAnswer = "buatan dalam negeri",
        audioToSpeak = "现在很多国产电子产品质量非常好。"
    ),
    Exercise(
        id = "u249_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.",
        targetHanzi = "现在 很多 国产 电子 产品 质量 非常 好",
        targetPinyin = "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo",
        wordChips = listOf("好:hǎo", "电子:diànzǐ", "现在:Xiànzài", "产品:chǎnpǐn", "质量:zhìliàng", "非常:fēicháng", "国产:guóchǎn", "很多:hěnduō"),
        correctAnswer = "现在,很多,国产,电子,产品,质量,非常,好",
        illustrationRes = 0,
        audioToSpeak = "现在很多国产电子产品质量非常好。"
    ),
    Exercise(
        id = "u249_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Konferensi industri ini mempertemukan banyak rekan seprofesi.",
        targetHanzi = "这次 行业 峰会 让 很多 同行 聚在 一起",
        targetPinyin = "Zhècì hángyè fēnghuì ràng hěnduō tóngháng jùzài yìqǐ",
        wordChips = listOf("这次:Zhècì", "很多:hěnduō", "行业:hángyè", "峰会:fēnghuì", "让:ràng", "一起:yìqǐ", "聚在:jùzài", "同行:tóngháng"),
        correctAnswer = "这次,行业,峰会,让,很多,同行,聚在,一起",
        audioToSpeak = "这次行业峰会让很多同行聚在一起。"
    )
)

val bab249Stage2Part2Exercises = listOf(
    Exercise(
        id = "u249_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同行",
        targetPinyin = "tóngháng",
        targetTranslation = "rekan seprofesi",
        correctAnswer = "rekan seprofesi",
        audioToSpeak = "同行",
        pictureOptions = listOf(
            PictureOption("u249_s2_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u249_s2_p2_p1_1", "rekan seprofesi", "", R.drawable.art_rel_handshake, true),
            PictureOption("u249_s2_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u249_s2_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u249_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内外",
        targetPinyin = "nèiwài",
        targetTranslation = "bagian dalam dan luar",
        correctAnswer = "bagian dalam dan luar",
        audioToSpeak = "内外",
        pictureOptions = listOf(
            PictureOption("u249_s2_p2_p2_1", "bagian dalam dan luar", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s2_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u249_s2_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u249_s2_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u249_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外交",
        targetPinyin = "wàijiāo",
        targetTranslation = "diplomasi",
        correctAnswer = "diplomasi",
        audioToSpeak = "外交",
        pictureOptions = listOf(
            PictureOption("u249_s2_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u249_s2_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u249_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u249_s2_p2_q3_pc1_opt1", "diplomasi", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u249_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海内外",
        targetPinyin = "hǎinèiwài",
        targetTranslation = "dalam dan luar negeri",
        correctAnswer = "dalam dan luar negeri",
        audioToSpeak = "海内外",
        pictureOptions = listOf(
            PictureOption("u249_s2_p2_q3_pc2_opt3", "dalam dan luar negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u249_s2_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u249_s2_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u249_s2_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u249_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u249_s2_p2_q3_1", "同行", "tóngháng", "rekan seprofesi"),
            MatchPairItem("u249_s2_p2_q3_2", "内外", "nèiwài", "bagian dalam dan luar"),
            MatchPairItem("u249_s2_p2_q3_3", "外交", "wàijiāo", "diplomasi"),
            MatchPairItem("u249_s2_p2_q3_4", "海内外", "hǎinèiwài", "dalam dan luar negeri")
        )
    ),
    Exercise(
        id = "u249_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan seprofesi",
        sentenceWithBlank = "同行 (________)",
        targetHanzi = "同行",
        targetPinyin = "tóngháng",
        correctAnswer = "tonghang",
        keyboardKeys = listOf("t", "o", "n", "g", "h", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "同行"
    ),
    Exercise(
        id = "u249_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian dalam dan luar",
        sentenceWithBlank = "内外 (________)",
        targetHanzi = "内外",
        targetPinyin = "nèiwài",
        correctAnswer = "neiwai",
        keyboardKeys = listOf("n", "e", "i", "w", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "内外"
    ),
    Exercise(
        id = "u249_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过年前 全家 把 房子 内外 打扫 得很 干净",
        targetPinyin = "Guòniánqián quánjiā bǎ fángzi nèiwài dǎsǎo dehěn gānjìng",
        targetTranslation = "Sebelum tahun baru, sekeluarga membersihkan rumah luar dalam hingga bersih.",
        options = listOf(
            "Sebelum tahun baru, sekeluarga membersihkan rumah luar dalam hingga bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum tahun baru, sekeluarga membersihkan rumah luar dalam hingga bersih.",
        audioToSpeak = "过年前全家把房子内外打扫得很干净。"
    ),
    Exercise(
        id = "u249_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国产 新能源 汽车 越来越 受到 消费者 青睐",
        targetPinyin = "Guóchǎn xīnnéngyuán qìchē yuèláiyuè shòudào xiāofèizhě qīnglài",
        targetTranslation = "Mobil energi baru buatan dalam negeri makin diminati konsumen.",
        options = listOf(
            "Mobil energi baru buatan dalam negeri makin diminati konsumen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mobil energi baru buatan dalam negeri makin diminati konsumen.",
        audioToSpeak = "国产新能源汽车越来越受到消费者青睐。"
    ),
    Exercise(
        id = "u249_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "过年前 全家 把 房子 内外 打扫 得很 干净",
        targetPinyin = "Guòniánqián quánjiā bǎ fángzi nèiwài dǎsǎo dehěn gānjìng",
        targetTranslation = "Sebelum tahun baru, sekeluarga membersihkan rumah luar dalam hingga bersih.",
        sentenceWithBlank = "Arti dari 「同行」 adalah ________.",
        options = listOf("diplomasi", "rekan seprofesi", "interaksi sosial", "dalam dan luar negeri"),
        correctAnswer = "rekan seprofesi",
        audioToSpeak = "过年前全家把房子内外打扫得很干净。"
    ),
    Exercise(
        id = "u249_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum tahun baru, sekeluarga membersihkan rumah luar dalam hingga bersih.",
        targetHanzi = "过年前 全家 把 房子 内外 打扫 得很 干净",
        targetPinyin = "Guòniánqián quánjiā bǎ fángzi nèiwài dǎsǎo dehěn gānjìng",
        wordChips = listOf("打扫:dǎsǎo", "全家:quánjiā", "干净:gānjìng", "把:bǎ", "得很:dehěn", "内外:nèiwài", "房子:fángzi", "过年前:Guòniánqián"),
        correctAnswer = "过年前,全家,把,房子,内外,打扫,得很,干净",
        illustrationRes = 0,
        audioToSpeak = "过年前全家把房子内外打扫得很干净。"
    ),
    Exercise(
        id = "u249_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mobil energi baru buatan dalam negeri makin diminati konsumen.",
        targetHanzi = "国产 新能源 汽车 越来越 受到 消费者 青睐",
        targetPinyin = "Guóchǎn xīnnéngyuán qìchē yuèláiyuè shòudào xiāofèizhě qīnglài",
        wordChips = listOf("新能源:xīnnéngyuán", "消费者:xiāofèizhě", "越来越:yuèláiyuè", "受到:shòudào", "国产:Guóchǎn", "青睐:qīnglài", "汽车:qìchē"),
        correctAnswer = "国产,新能源,汽车,越来越,受到,消费者,青睐",
        audioToSpeak = "国产新能源汽车越来越受到消费者青睐。"
    )
)
