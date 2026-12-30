package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 274 - Stage 6: Melihat, Berdiri & Merekam Video
 * Kosakata: 瞧 (qiáo), 立 (lì), 摄像 (shèxiàng)
 */

val bab274Stage6Part1Exercises = listOf(
    Exercise(
        id = "u274_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快瞧窗外天空中出现了一道漂亮的彩虹",
        targetPinyin = "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng",
        targetTranslation = "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!",
        dialogueSpeakerText = "公园湖边立着一块提醒注意安全的牌子",
        dialogueSpeakerPinyin = "Gōngyuán húbiān lìzhe yíkuài tíxǐng zhùyì'ānquán de páizi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("快:Kuài", "天空中:tiānkōngzhōng", "窗外:chuāngwài", "彩虹:cǎihóng", "出现了:chūxiànle", "漂亮的:piàoliangde", "瞧:qiáo", "一道:yídào"),
        correctAnswer = "快,瞧,窗外,天空中,出现了,一道,漂亮的,彩虹",
        audioToSpeak = "快瞧窗外天空中出现了一道漂亮的彩虹。"
    ),
    Exercise(
        id = "u274_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公园湖边立着一块提醒注意安全的牌子",
        targetPinyin = "Gōngyuán húbiān lìzhe yíkuài tíxǐng zhùyì'ānquán de páizi",
        targetTranslation = "Di tepi danau taman berdiri papan pengingat keselamatan.",
        dialogueSpeakerText = "快瞧窗外天空中出现了一道漂亮的彩虹",
        dialogueSpeakerPinyin = "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提醒:tíxǐng", "一块:yíkuài", "的:de", "湖边:húbiān", "注意安全:zhùyì'ānquán", "立着:lìzhe", "牌子:páizi", "公园:Gōngyuán"),
        correctAnswer = "公园,湖边,立着,一块,提醒,注意安全,的,牌子",
        audioToSpeak = "公园湖边立着一块提醒注意安全的牌子。"
    ),
    Exercise(
        id = "u274_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快瞧窗外天空中出现了一道漂亮的彩虹",
        targetPinyin = "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng",
        targetTranslation = "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!",
        sentenceWithBlank = "____ 瞧 窗外 天空中 出现了 一道 漂亮的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "彩虹:cǎihóng", "天空中:tiānkōngzhōng", "窗外:chuāngwài"),
        correctAnswer = "快,彩虹",
        audioToSpeak = "快瞧窗外天空中出现了一道漂亮的彩虹。"
    ),
    Exercise(
        id = "u274_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公园湖边立着一块提醒注意安全的牌子",
        targetPinyin = "Gōngyuán húbiān lìzhe yíkuài tíxǐng zhùyì'ānquán de páizi",
        targetTranslation = "Di tepi danau taman berdiri papan pengingat keselamatan.",
        sentenceWithBlank = "____ 湖边 立着 一块 提醒 注意安全 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公园:Gōngyuán", "牌子:páizi", "提醒:tíxǐng", "一块:yíkuài"),
        correctAnswer = "公园,牌子",
        audioToSpeak = "公园湖边立着一块提醒注意安全的牌子。"
    ),
    Exercise(
        id = "u274_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瞧",
        targetPinyin = "qiáo",
        targetTranslation = "lihatlah / menengok",
        correctAnswer = "lihatlah / menengok",
        audioToSpeak = "瞧",
        pictureOptions = listOf(
            PictureOption("u274_s6_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u274_s6_p1_p1_1", "lihatlah / menengok", "", R.drawable.art_two_friends, true),
            PictureOption("u274_s6_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u274_s6_p1_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u274_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立",
        targetPinyin = "lì",
        targetTranslation = "berdiri / memasang",
        correctAnswer = "berdiri / memasang",
        audioToSpeak = "立",
        pictureOptions = listOf(
            PictureOption("u274_s6_p1_p2_1", "berdiri / memasang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s6_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u274_s6_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u274_s6_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u274_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s6_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u274_s6_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u274_s6_p1_q3_pc1_opt3", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s6_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u274_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s6_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u274_s6_p1_q3_pc2_opt3", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s6_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u274_s6_p1_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u274_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s6_p1_q3_1", "瞧", "qiáo", "lihatlah / menengok"),
            MatchPairItem("u274_s6_p1_q3_2", "立", "lì", "berdiri / memasang"),
            MatchPairItem("u274_s6_p1_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s6_p1_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lihatlah / menengok",
        sentenceWithBlank = "瞧 (________)",
        targetHanzi = "瞧",
        targetPinyin = "qiáo",
        correctAnswer = "qiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "瞧"
    ),
    Exercise(
        id = "u274_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdiri / memasang",
        sentenceWithBlank = "立 (________)",
        targetHanzi = "立",
        targetPinyin = "lì",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "立"
    ),
    Exercise(
        id = "u274_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 瞧 窗外 天空中 出现了 一道 漂亮的 彩虹",
        targetPinyin = "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng",
        targetTranslation = "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!",
        options = listOf(
            "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!",
        audioToSpeak = "快瞧窗外天空中出现了一道漂亮的彩虹。"
    ),
    Exercise(
        id = "u274_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 湖边 立着 一块 提醒 注意安全 的 牌子",
        targetPinyin = "Gōngyuán húbiān lìzhe yíkuài tíxǐng zhùyì'ānquán de páizi",
        targetTranslation = "Di tepi danau taman berdiri papan pengingat keselamatan.",
        options = listOf(
            "Di tepi danau taman berdiri papan pengingat keselamatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di tepi danau taman berdiri papan pengingat keselamatan.",
        audioToSpeak = "公园湖边立着一块提醒注意安全的牌子。"
    ),
    Exercise(
        id = "u274_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "快 瞧 窗外 天空中 出现了 一道 漂亮的 彩虹",
        targetPinyin = "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng",
        targetTranslation = "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!",
        sentenceWithBlank = "Arti dari 「瞧」 adalah ________.",
        options = listOf("sebagaimana diketahui umum", "segala aspek", "sangat krusial", "lihatlah"),
        correctAnswer = "lihatlah",
        audioToSpeak = "快瞧窗外天空中出现了一道漂亮的彩虹。"
    ),
    Exercise(
        id = "u274_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!",
        targetHanzi = "快 瞧 窗外 天空中 出现了 一道 漂亮的 彩虹",
        targetPinyin = "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng",
        wordChips = listOf("快:Kuài", "天空中:tiānkōngzhōng", "窗外:chuāngwài", "彩虹:cǎihóng", "出现了:chūxiànle", "漂亮的:piàoliangde", "瞧:qiáo", "一道:yídào"),
        correctAnswer = "快,瞧,窗外,天空中,出现了,一道,漂亮的,彩虹",
        illustrationRes = 0,
        audioToSpeak = "快瞧窗外天空中出现了一道漂亮的彩虹。"
    ),
    Exercise(
        id = "u274_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di tepi danau taman berdiri papan pengingat keselamatan.",
        targetHanzi = "公园 湖边 立着 一块 提醒 注意安全 的 牌子",
        targetPinyin = "Gōngyuán húbiān lìzhe yíkuài tíxǐng zhùyì'ānquán de páizi",
        wordChips = listOf("提醒:tíxǐng", "一块:yíkuài", "的:de", "湖边:húbiān", "注意安全:zhùyì'ānquán", "立着:lìzhe", "牌子:páizi", "公园:Gōngyuán"),
        correctAnswer = "公园,湖边,立着,一块,提醒,注意安全,的,牌子",
        audioToSpeak = "公园湖边立着一块提醒注意安全的牌子。"
    )
)

val bab274Stage6Part2Exercises = listOf(
    Exercise(
        id = "u274_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立",
        targetPinyin = "lì",
        targetTranslation = "berdiri / memasang",
        correctAnswer = "berdiri / memasang",
        audioToSpeak = "立",
        pictureOptions = listOf(
            PictureOption("u274_s6_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u274_s6_p2_p1_1", "berdiri / memasang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u274_s6_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u274_s6_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u274_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄像",
        targetPinyin = "shèxiàng",
        targetTranslation = "merekam video",
        correctAnswer = "merekam video",
        audioToSpeak = "摄像",
        pictureOptions = listOf(
            PictureOption("u274_s6_p2_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u274_s6_p2_p2_1", "merekam video", "", R.drawable.art_digi_camera, true),
            PictureOption("u274_s6_p2_p2_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u274_s6_p2_p2_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u274_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s6_p2_q3_pc1_opt4", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s6_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u274_s6_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u274_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u274_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s6_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u274_s6_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u274_s6_p2_q3_pc2_opt4", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s6_p2_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u274_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s6_p2_q3_1", "立", "lì", "berdiri / memasang"),
            MatchPairItem("u274_s6_p2_q3_2", "摄像", "shèxiàng", "merekam video"),
            MatchPairItem("u274_s6_p2_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s6_p2_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdiri / memasang",
        sentenceWithBlank = "立 (________)",
        targetHanzi = "立",
        targetPinyin = "lì",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "立"
    ),
    Exercise(
        id = "u274_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekam video",
        sentenceWithBlank = "摄像 (________)",
        targetHanzi = "摄像",
        targetPinyin = "shèxiàng",
        correctAnswer = "shexiang",
        keyboardKeys = listOf("s", "h", "e", "x", "i", "a", "n", "g", "o", "u", "b", "d"),
        audioToSpeak = "摄像"
    ),
    Exercise(
        id = "u274_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 拿着 相机帮 孩子 摄像 记录 毕业 典礼",
        targetPinyin = "Bàba názhe xiàngjībāng háizi shèxiàng jìlù bìyè diǎnlǐ",
        targetTranslation = "Ayah memegang kamera merekam video acara kelulusan anaknya.",
        options = listOf(
            "Ayah memegang kamera merekam video acara kelulusan anaknya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah memegang kamera merekam video acara kelulusan anaknya.",
        audioToSpeak = "爸爸拿着相机帮孩子摄像记录毕业典礼。"
    ),
    Exercise(
        id = "u274_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 过来 瞧瞧 我新 买的 这盆 多肉 植物",
        targetPinyin = "Kuài guòlái qiáoqiao wǒxīn mǎide zhèpén duōròu zhíwù",
        targetTranslation = "Ayo sini lihat tanaman sukulen yang baru saya beli.",
        options = listOf(
            "Ayo sini lihat tanaman sukulen yang baru saya beli.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayo sini lihat tanaman sukulen yang baru saya beli.",
        audioToSpeak = "快过来瞧瞧我新买的这盆多肉植物。"
    ),
    Exercise(
        id = "u274_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爸爸 拿着 相机帮 孩子 摄像 记录 毕业 典礼",
        targetPinyin = "Bàba názhe xiàngjībāng háizi shèxiàng jìlù bìyè diǎnlǐ",
        targetTranslation = "Ayah memegang kamera merekam video acara kelulusan anaknya.",
        sentenceWithBlank = "Arti dari 「立」 adalah ________.",
        options = listOf("sebagaimana diketahui umum", "segala aspek", "berdiri", "sangat krusial"),
        correctAnswer = "berdiri",
        audioToSpeak = "爸爸拿着相机帮孩子摄像记录毕业典礼。"
    ),
    Exercise(
        id = "u274_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah memegang kamera merekam video acara kelulusan anaknya.",
        targetHanzi = "爸爸 拿着 相机帮 孩子 摄像 记录 毕业 典礼",
        targetPinyin = "Bàba názhe xiàngjībāng háizi shèxiàng jìlù bìyè diǎnlǐ",
        wordChips = listOf("拿着:názhe", "爸爸:Bàba", "相机帮:xiàngjībāng", "孩子:háizi", "毕业:bìyè", "典礼:diǎnlǐ", "记录:jìlù", "摄像:shèxiàng"),
        correctAnswer = "爸爸,拿着,相机帮,孩子,摄像,记录,毕业,典礼",
        illustrationRes = 0,
        audioToSpeak = "爸爸拿着相机帮孩子摄像记录毕业典礼。"
    ),
    Exercise(
        id = "u274_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayo sini lihat tanaman sukulen yang baru saya beli.",
        targetHanzi = "快 过来 瞧瞧 我新 买的 这盆 多肉 植物",
        targetPinyin = "Kuài guòlái qiáoqiao wǒxīn mǎide zhèpén duōròu zhíwù",
        wordChips = listOf("我新:wǒxīn", "买的:mǎide", "过来:guòlái", "多肉:duōròu", "植物:zhíwù", "这盆:zhèpén", "快:Kuài", "瞧瞧:qiáoqiao"),
        correctAnswer = "快,过来,瞧瞧,我新,买的,这盆,多肉,植物",
        audioToSpeak = "快过来瞧瞧我新买的这盆多肉植物。"
    )
)
